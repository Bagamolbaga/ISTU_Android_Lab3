package com.example.lab_3

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.lab_3.adapter.RecipeAdapter
import com.example.lab_3.data.Recipe
import com.example.lab_3.data.RecipeRepository
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        prefs = getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        val isDarkTheme = prefs.getBoolean("dark_theme", false)
        setTheme(if (isDarkTheme) R.style.Theme_Lab_3_Dark else R.style.Theme_Lab_3_Light)

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        val recyclerView: RecyclerView = findViewById(R.id.recipesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = RecipeAdapter(RecipeRepository.recipes) { recipe ->
            showRecipeDetailDialog(recipe)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_theme -> {
                toggleTheme()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun toggleTheme() {
        val isDarkTheme = prefs.getBoolean("dark_theme", false)
        prefs.edit().putBoolean("dark_theme", !isDarkTheme).apply()
        recreate()
    }

    private fun showRecipeDetailDialog(recipe: Recipe) {
        val dialogView = LayoutInflater.from(this)
            .inflate(R.layout.dialog_recipe_detail, null)

        val dialogImage: ImageView = dialogView.findViewById(R.id.dialogRecipeImage)
        val dialogDayNumber: TextView = dialogView.findViewById(R.id.dialogDayNumber)
        val dialogTitle: TextView = dialogView.findViewById(R.id.dialogRecipeTitle)
        val dialogDescription: TextView = dialogView.findViewById(R.id.dialogRecipeDescription)

        dialogDayNumber.text = "День ${recipe.day}"
        dialogTitle.text = recipe.title
        dialogDescription.text = recipe.description
        
        Glide.with(this)
            .load(recipe.imageUrl)
            .centerCrop()
            .placeholder(R.drawable.ic_restaurant)
            .into(dialogImage)

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Закрыть") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}