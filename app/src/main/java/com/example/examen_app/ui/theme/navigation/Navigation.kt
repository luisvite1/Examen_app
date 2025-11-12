package com.example.examen_app.ui.theme.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.examen_app.ui.theme.pages.LoginScreen
import com.example.examen_app.ui.theme.pages.SignupScreen




const val ROUTE_LOGIN = "login"
const val ROUTE_SIGNUP = "signup"

@Composable
fun Navigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = ROUTE_LOGIN
    ) {

        composable(ROUTE_LOGIN) {
            LoginScreen(
                onLoginSuccess = {

                },
                onGoToSignup = {
                    navController.navigate(ROUTE_SIGNUP)
                }
            )
        }


        composable(ROUTE_SIGNUP) {
            SignupScreen(
                onSignupSuccess = {

                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
