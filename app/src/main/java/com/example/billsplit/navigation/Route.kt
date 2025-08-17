package com.example.billsplit.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data class Camera(val mode:String = "BILL",val billId:Long? = null)

@Serializable
data class BillDetail(val billId:Long)

@Serializable
data class FaceRecognize(val billId: Long)

@Serializable
data class SplitCalculation(val billId: Long)

@Serializable
data object SplitSummary