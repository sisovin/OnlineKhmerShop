package com.peanech.onlinekhmershop.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.peanech.onlinekhmershop.ui.presentation.auth.SigninScreen
import com.peanech.onlinekhmershop.ui.presentation.auth.SignupScreen
import com.peanech.onlinekhmershop.ui.presentation.cart.CartScreen
import com.peanech.onlinekhmershop.ui.presentation.detail.ProductDetailScreen
import com.peanech.onlinekhmershop.ui.presentation.home.HomeScreen
import com.peanech.onlinekhmershop.ui.presentation.welcome.WelcomeScreen

import com.peanech.onlinekhmershop.ui.presentation.profile.ProfileScreen
import com.peanech.onlinekhmershop.ui.presentation.wishlist.WishlistScreen
import com.peanech.onlinekhmershop.ui.presentation.notification.NotificationsScreen
import com.peanech.onlinekhmershop.ui.presentation.list.AllCategoriesScreen
import com.peanech.onlinekhmershop.ui.presentation.list.AllProductsScreen

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Signin : Screen("signin")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object ProductDetail : Screen("product_detail")
    object Cart : Screen("cart")
    object Profile : Screen("profile")
    object Wishlist : Screen("wishlist")
    object Notifications : Screen("notifications")
    object AllCategories : Screen("all_categories")
    object AllFeatured : Screen("all_featured")
    object AllRecommendations : Screen("all_recommendations")
}

@Composable
fun Navigation(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Welcome.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStartedClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onSignInClick = {
                    navController.navigate(Screen.Signin.route)
                }
            )
        }
        composable(Screen.Signin.route) {
            SigninScreen(
                onNavigateToSignup = {
                    navController.navigate(Screen.Signup.route)
                },
                onSigninSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.Signup.route) {
            SignupScreen(
                onNavigateToSignin = {
                    navController.popBackStack() // Or navigate to Signin
                },
                onSignupSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onProductClick = {
                    navController.navigate(Screen.ProductDetail.route)
                },
                onProfileClick = {
                    navController.navigate(Screen.Profile.route)
                },
                onWishlistClick = {
                    navController.navigate(Screen.Wishlist.route)
                },
                onNotificationClick = {
                    navController.navigate(Screen.Notifications.route)
                },
                onCartClick = {
                    navController.navigate(Screen.Cart.route)
                },
                onMyDoorClick = {
                    // Already on Home, maybe scroll to top or do nothing
                    // For now, we can just ensure we are at Home
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onSeeAllCategoriesClick = {
                    navController.navigate(Screen.AllCategories.route)
                },
                onSeeAllFeaturedClick = {
                    navController.navigate(Screen.AllFeatured.route)
                },
                onSeeAllRecommendationsClick = {
                    navController.navigate(Screen.AllRecommendations.route)
                }
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onLogoutClick = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Wishlist.route) {
            WishlistScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onProductClick = { product ->
                    // Navigate to product detail if needed, or handle click
                    // For now, maybe just show a toast or do nothing
                }
            )
        }
        composable(Screen.Notifications.route) {
            NotificationsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.AllCategories.route) {
            AllCategoriesScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.AllFeatured.route) {
            AllProductsScreen(
                title = "Featured Products",
                onBackClick = {
                    navController.popBackStack()
                },
                onProductClick = {
                    navController.navigate(Screen.ProductDetail.route)
                }
            )
        }
        composable(Screen.AllRecommendations.route) {
            AllProductsScreen(
                title = "Recommendations",
                onBackClick = {
                    navController.popBackStack()
                },
                onProductClick = {
                    navController.navigate(Screen.ProductDetail.route)
                }
            )
        }
        composable(Screen.ProductDetail.route) {
            ProductDetailScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onCartClick = {
                    navController.navigate(Screen.Cart.route)
                }
            )
        }
        composable(Screen.Cart.route) {
            CartScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        // Add more composable routes as needed
    }
}
