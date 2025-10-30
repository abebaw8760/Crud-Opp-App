// In: com/example/crudopp/Screens.kt
package com.example.crudopp

sealed class Screens(val route: String) {
    object MainScreen : Screens("main_screen")
    object AddDataScreen : Screens("add_data_screen")
    object GetDataScreen : Screens("get_data_screen")
    object ProfileListScreen : Screens("profile_list_screen")
    object ManinClothScreen : Screens("cloth_menu")


}