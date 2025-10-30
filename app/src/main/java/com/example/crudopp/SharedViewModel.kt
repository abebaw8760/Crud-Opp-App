// In: com/example/crudopp/SharedViewModel.kt
package com.example.crudopp

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.ktx.toObject
import com.google.firebase.ktx.Firebase

class SharedViewModel : ViewModel() {

    // State to hold the list of all users for the ProfileListScreen
    private val _userList = mutableStateOf<List<UserData>>(emptyList())
    val userList: State<List<UserData>> = _userList

    // --- CRUD Operations ---

    // Save or Update data in Firestore
    fun saveData(userData: UserData, context: Context) {
        val db = Firebase.firestore
        // A check to ensure userID is not empty
        if (userData.userID.isBlank()) {
            Toast.makeText(context, "UserID cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }
        db.collection("users").document(userData.userID)
            .set(userData)
            .addOnSuccessListener {
                Toast.makeText(context, "Data saved successfully", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Error saving data: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // Retrieve a single user's data from Firestore
    fun retrieveData(
        userID: String,
        context: Context,
        data: (UserData) -> Unit
    ) {
        val db = Firebase.firestore
        db.collection("users").document(userID)
            .get()
            .addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    val user = document.toObject<UserData>()
                    if (user != null) {
                        data(user)
                    } else {
                        Toast.makeText(context, "Failed to parse user data", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(context, "No such document with ID: $userID", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Error retrieving data: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // Delete a user's data from Firestore
    fun deleteData(userID: String, context: Context, navController: NavController) {
        val db = Firebase.firestore
        db.collection("users").document(userID)
            .delete()
            .addOnSuccessListener {
                Toast.makeText(context, "Data deleted successfully", Toast.LENGTH_SHORT).show()
                navController.popBackStack() // Go back after successful deletion
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Error deleting data: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // --- Fetch All Operation ---

    // Fetch all documents from the "users" collection
    fun fetchAllData() {
        val db = Firebase.firestore
        db.collection("users")
            .get()
            .addOnSuccessListener { result ->
                val list = mutableListOf<UserData>()
                for (document in result) {
                    val user = document.toObject<UserData>()
                    list.add(user)
                }
                _userList.value = list // Update the state with the fetched list
            }
            .addOnFailureListener { exception ->
                _userList.value = emptyList() // Clear list on error
            }
    }
}