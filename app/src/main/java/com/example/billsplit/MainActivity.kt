package com.example.billsplit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.billsplit.navigation.BillDetail
import com.example.billsplit.navigation.Camera
import com.example.billsplit.navigation.FaceRecognize
import com.example.billsplit.navigation.Home
import com.example.billsplit.navigation.SplitCalculation
import com.example.billsplit.navigation.SplitSummary
import com.example.billsplit.ui.screens.calculation.SplitCalculationScreen
import com.example.billsplit.ui.screens.camera.CameraScreen
import com.example.billsplit.ui.screens.detail.BillDetailsScreen
import com.example.billsplit.ui.screens.home.HomeScreen
import com.example.billsplit.ui.screens.recognize.FaceRecognizingScreen
import com.example.billsplit.ui.screens.summary.SplitSummaryScreen
import com.example.billsplit.ui.theme.BillSplitTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BillSplitTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Home
                ) {

                    composable<Home> {
                        HomeScreen(
                            onNavigateToCameraScreen = {
                                //TODO - Create ENUM for cameraMode
                                navController.navigate(Camera("BILL", null))
                            })
                    }

                    composable<Camera> { backStackEntry ->
                        val camera: Camera = backStackEntry.toRoute()
                        CameraScreen(
                            camera = camera,
                            onNavigateToBillDetail = {
                                //TODO - Add parameter billID for onNavigateToBillDetail
                                navController.navigate(BillDetail(-1))
                            },
                            onNavigateToFaceRecognize = {
                                //TODO - Add parameter billID for onNavigateToFaceRecognize
                                navController.navigate(FaceRecognize(-1))
                            })
                    }

                    composable<BillDetail> { backStackEntry ->
                        val billDetail: BillDetail = backStackEntry.toRoute()
                        val billId = billDetail.billId
                        BillDetailsScreen(
                            billID = billId,
                            onNavigateToCamera = {
                                //TODO - Add parameter billID for onNavigateToCamera
                                //TODO - Create ENUM for cameraMode
                                navController.navigate(Camera("GROUP_PHOTO", -1))
                            })
                    }

                    composable<FaceRecognize> { backStackEntry ->
                        val faceRecognize: FaceRecognize = backStackEntry.toRoute()
                        val billId = faceRecognize.billId
                        FaceRecognizingScreen(
                            billID = billId,
                            onNavigateToSplitCalculation = {
                                //TODO - Add parameter billID for onNavigateToSplitCalculation
                                navController.navigate(SplitCalculation(-1))
                            })
                    }

                    composable<SplitCalculation> { backStackEntry ->
                        val splitCalculation: SplitCalculation = backStackEntry.toRoute()
                        val billId = splitCalculation.billId
                        SplitCalculationScreen(
                            billID = billId,
                            onNavigateToSplitSummary = {
                                navController.navigate(SplitSummary)
                            })
                    }

                    composable<SplitSummary> {
                        SplitSummaryScreen()
                    }
                }
            }
        }
    }
}

