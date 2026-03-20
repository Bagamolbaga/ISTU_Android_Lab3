package com.example.lab_3.data

data class Recipe(
    val day: Int,
    val title: String,
    val description: String,
    val imageUrl: String
)

object RecipeRepository {
    val recipes = listOf(
        Recipe(1, "Борщ украинский", "Классический красный борщ со свеклой и говядиной. Наваристый бульон, нежная капуста и ароматные специи.", "https://s1.eda.ru/StaticContent/Photos/Upscaled/120131085552/171206075835/p_O.jpg"),
        Recipe(2, "Паста Карбонара", "Итальянская паста с беконом, яйцами и пармезаном. Быстро, просто и невероятно вкусно.", "https://art-lunch.ru/wp-content/uploads/2013/11/Pasta_carbonara_01.jpg"),
        Recipe(3, "Оливье", "Традиционный новогодний салат с колбасой, овощами и горошком. Любимое блюдо всех поколений.", "https://images.gastronom.ru/sI2Z_hS9qg62A_PIvSNDCqpsBvIKqOpRSYTVehfE9KA/pr:recipe-cover-image/g:ce/rs:auto:0:0:0/L2Ntcy9hbGwtaW1hZ2VzL2QxOTg4MmNjLTU1YjAtNDQ5ZS05Nzc3LTkzNDUzNGYxMzZkMi5qcGc.webp"),
        Recipe(4, "Курица терияки", "Сочная курица в сладко-солёном соусе терияки с кунжутом. Азиатская кухня у вас дома.", "https://cdnn21.img.ria.ru/images/07e9/02/0b/1998618646_5:0:1456:816_1920x1080_80_0_0_91f18a8738553d540a03b04f6b95d702.jpg"),
        Recipe(5, "Греческий салат", "Свежие овощи, фета, оливки и орегано. Лёгкий и полезный средиземноморский салат.", "https://art-lunch.ru/content/uploads/2018/07/Greek_salad.jpg"),
        Recipe(6, "Плов узбекский", "Ароматный рис с бараниной, морковью и специями. Настоящее восточное лакомство.", "https://avatars.mds.yandex.net/get-vertis-journal/4469561/475f42c0-a496-4326-b0e2-88dd5ce88a50.jpeg/1600x1600"),
        Recipe(7, "Блины с икрой", "Тонкие ажурные блинчики с красной икрой. Идеальная закуска для праздника.", "https://open-k.ru/wp-content/uploads/2016/12/blini_s_krasnoy_ikroy.jpg"),
        Recipe(8, "Лазанья болоньезе", "Слоёная паста с мясным фаршем, томатами и бешамелем. Итальянская классика.", "https://vkusvill.ru/upload/resize/640267/lazanya-boloneze_588x409x90_c.webp"),
        Recipe(9, "Сельдь под шубой", "Слоёный салат с селёдкой, свеклой и майонезом. Вкус детства.", "https://fissman.ru/upload/dev2fun.imagecompress/webp/iblock/6c4/r04g0lmvi838cf0f3hapd5u76m8jbjil/seledka_pod_shuboj.webp"),
        Recipe(10, "Ризотто с грибами", "Кремовый итальянский рис с белыми грибами и пармезаном. Нежное блюдо для гурманов.", "https://posuda-bohemia.ru/wa-data/public/photos/36/06/636/636.970.jpg"),
        Recipe(11, "Харчо", "Грузинский суп с говядиной, рисом и грецкими орехами. Пряный и наваристый.", "https://vkusnoff.com/img/recepty/370/big.webp"),
        Recipe(12, "Цезарь с курицей", "Хрустящий салат с курицей, пармезаном и сухариками. Популярный ресторанный салат.", "https://images.gastronom.ru/LoVJjeEYXJQ3vR2Yn8WtlivB0eZ78Rtu417zEnX1mZs/pr:recipe-cover-image/g:ce/rs:auto:0:0:0/L2Ntcy9hbGwtaW1hZ2VzL2IxMzU5MzRkLWI1OTAtNDQ4Zi05MjA3LWQ5YzEzM2M2ODZlNy5qcGc.webp"),
        Recipe(13, "Бефстроганов", "Нежная говядина в сметанном соусе. Классика русской кухни.", "https://images.gastronom.ru/asuNm5yBMHPLk1UdINCZSBW9EJ9v2KEjDLDXtAR29VM/pr:recipe-step-image/g:ce/rs:auto:0:0:0/L2Ntcy9hbGwtaW1hZ2VzLzIzNDkwMDg5LTAzMjQtNDdjMy04MWQ1LTVjMzM3OTE3ZjI0Ny5wbmc.webp"),
        Recipe(14, "Минестроне", "Итальянский овощной суп с фасолью и пастой. Лёгкий и полезный обед.", "https://images.gastronom.ru/fd2bK388T75Vn-hENthU5mNe-7vn32d3H9xReyaDLFs/pr:recipe-cover-image/g:ce/rs:auto:0:0:0/L2Ntcy9hbGwtaW1hZ2VzLzcwN2ZhZTRhLWJmMmMtNDk3Mi1iODNmLWM2NDcyYjFhNTVjMi5qcGc.webp"),
        Recipe(15, "Пельмени домашние", "Традиционные русские пельмени с мясом. Душевное блюдо для всей семьи.", "https://images.gastronom.ru/vCS5cZKKC-g5xPVK2mETjj-fuFYL2VZwlkUI_pLiIAQ/pr:recipe-cover-image/g:ce/rs:auto:0:0:0/L2Ntcy9hbGwtaW1hZ2VzLzI4NDA1OTE2LTM4ZDMtNDYwMC1hMjYyLTc1NzFkNjc3MDdlZi5qcGc.webp"),
        Recipe(16, "Гуляш венгерский", "Сочное тушёное мясо с паприкой и овощами. Венгерская классика.", "https://avatars.mds.yandex.net/get-vertis-journal/4466156/05eab980-b59d-420c-a851-6e297a403aa0.jpeg/1600x1600"),
        Recipe(17, "Капрезе", "Итальянская закуска с моцареллой, томатами и базиликом. Просто и изысканно.", "https://www.photorecept.ru/wp-content/uploads/2021/09/zakusochnyj-shashlychok-kapreze.jpg"),
        Recipe(18, "Солянка сборная", "Насыщенный суп с мясом, солёными огурцами и оливками. Идеально для холодного дня.", "https://e3.edimdoma.ru/data/recipes/0015/4036/154036-ed4_big_wide.jpg?1759125541"),
        Recipe(19, "Рататуй", "Французское рагу из баклажанов, кабачков и томатов. Яркое летнее блюдо.", "https://zira.uz/wp-content/uploads/2022/05/klassicheskiy-ratatuy.jpg"),
        Recipe(20, "Котлеты по-киевски", "Куриные котлеты с маслом и зеленью. Хрустящая корочка и сочная начинка.", "https://fort.crimea.com/catering/uploads/fotos/1496cca5-b500-11e9-9c75-54a05051519a_1.jpg"),
        Recipe(21, "Паэлья", "Испанский рис с морепродуктами, шафраном и овощами. Праздничное блюдо.", "https://cdn.кухня.рф/preview/705c25de-9988-4637-a27d-9fe959ac254a.webp"),
        Recipe(22, "Окрошка", "Холодный суп на квасе с овощами и колбасой. Освежающее летнее блюдо.", "https://images.gastronom.ru/Yl1_jOIZ1mpDrsbqhiuy-OI_cYuj-zTqzpRq5WfF0JM/pr:recipe-cover-image/g:ce/rs:auto:0:0:0/L2Ntcy9hbGwtaW1hZ2VzLzY5ODA1ODMwLTdmNTEtNDAzOS1hNTk3LWZmYzllMGIzNTA1ZS5qcGc.webp"),
        Recipe(23, "Тирамису", "Итальянский десерт с маскарпоне, кофе и какао. Нежный и воздушный.", "https://italy4.me/wp-content/uploads/2016/12/tiramisu_cr.jpg"),
        Recipe(24, "Шашлык из свинины", "Сочное маринованное мясо на гриле. Идеально для пикника.", "https://img.iamcook.ru/old/upl/recipes/cat/u-47c93742377319edf488aeb699759971.jpg"),
        Recipe(25, "Баклажаны пармиджано", "Запечённые баклажаны с томатами и моцареллой. Сицилийская классика.", "https://chefaleksey.com/wp-content/uploads/2020/04/baklazhany.jpg"),
        Recipe(26, "Уха", "Традиционный рыбный суп с картофелем и зеленью. Душевное блюдо.", "https://avatars.mds.yandex.net/get-vertis-journal/4466156/08bb6842-5007-412a-a2e7-a411651ca47d.jpeg/1600x1600"),
        Recipe(27, "Курник", "Русский пирог с курицей, рисом и грибами. Праздничная выпечка.", "https://zira.uz/wp-content/uploads/2019/10/kurinyi---pirog-s-kartofelem-6.jpg"),
        Recipe(28, "Гаспачо", "Испанский холодный суп из томатов и овощей. Освежающее летнее блюдо.", "https://arborio.ru/wordpress/wp-content/uploads/2008/08/gazpacho-2.jpg"),
        Recipe(29, "Жаркое по-домашнему", "Мясо с картофелем и овощами в горшочке. Уютное семейное блюдо.", "https://i.obozrevatel.com/food/recipemain/2019/1/8/1176.jpg?size=636x424"),
        Recipe(30, "Наполеон", "Торт из слоёного теста с заварным кремом. Классический десерт.", "https://foodmood.ru/upload/iblock/c25/c25878fe05eecdc5abedce7178ec74aa.png")
    )
}
