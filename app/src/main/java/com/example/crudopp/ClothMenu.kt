package com.example.crudopp

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// ===================================================================
// MISSING PIECE 1: The 'Screens' object for navigation routes.
// This was missing from the previous code and would cause an error.
// ===================================================================



// --- Data classes moved outside for better organization ---
data class ProductCategory(val name: String, @DrawableRes val imageRes: Int)
data class NewestClothItemData(val name: String, @DrawableRes val imageRes: Int)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainClothHome(
    navController: NavController
) {
    // --- Sample data for the top horizontal scroller ---
    val newestClothes = remember {
        listOf(
            NewestClothItemData("New Hoodie", R.drawable.jackets),
            NewestClothItemData("Summer Shirt", R.drawable.shirt_1),
            NewestClothItemData("Cool T-Shirt", R.drawable.t_shirt),
            NewestClothItemData("Denim Jeans", R.drawable.trouser3),
            NewestClothItemData("Sports Cap", R.drawable.cap),
        )
    }

    // --- Data for the product categories grid ---
    val categories = remember {
        listOf(
            ProductCategory("T-Shirts", R.drawable.t_shirt),
            ProductCategory("Trousers", R.drawable.trouser3),
            ProductCategory("Shirts", R.drawable.shirt_1),
            ProductCategory("Jackets", R.drawable.jackets),
            ProductCategory("Caps", R.drawable.cap),
            ProductCategory("Shorts", R.drawable.short1),
            ProductCategory("Socks", R.drawable.socks1),
            ProductCategory("Glasses", R.drawable.glass),
            ProductCategory("Neckties", R.drawable.necktie1),
            ProductCategory("Watches", R.drawable.watch),
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Green Shop")
                },
                navigationIcon = {
                    IconButton(onClick = { /* Handle Menu Click */ }) {
                        Icon(imageVector = Icons.Filled.Menu, contentDescription = "Menu", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = Color.Green,
                    titleContentColor = Color.Black
                )
            )
        },

        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.Green)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.navigate(route = Screens.MainScreen.route) }) {
                    Icon(imageVector = Icons.Filled.Home, contentDescription = "Home", tint = Color.Black)
                }
                IconButton(onClick = { navController.navigate(route = Screens.AddDataScreen.route) }) {
                    Icon(imageVector = Icons.Filled.AddCircle, contentDescription = "Add Item", tint = Color.Black)
                }
                IconButton(onClick = { /* Navigate to Profile Screen */ }) {
                    Icon(imageVector = Icons.Filled.Person, contentDescription = "Profile", tint = Color.Black)
                }
                IconButton(onClick = { /* Navigate to Messages Screen */ }) {
                    Icon(imageVector = Icons.Filled.MailOutline, contentDescription = "Messages", tint = Color.Black)
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.White)

        ) {
            Text(
                text = "Newest Additions",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            LazyRow(
                modifier = Modifier.height(100.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(newestClothes) { cloth ->
                    NewestClothItem(item = cloth)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Categories",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(categories) { category ->
                    ProductCategoryCard(category = category)
                }
            }
        }
    }
}


@Composable
fun NewestClothItem(item: NewestClothItemData) {
    Card(
        modifier = Modifier.size(width = 190.dp, height = 140.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // ===================================================================
            // MISSING PIECE 2: Your actual images.
            // Replace the placeholder Icon with your real Image.
            // ===================================================================
            Image(
                painter = painterResource(id = item.imageRes), // <-- USE THIS LINE
                contentDescription = item.name,
                modifier = Modifier
                    .height(130.dp)
                    .fillMaxWidth()
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop
            )
            Text(
                text = item.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }
    }
}


@Composable
fun ProductCategoryCard(category: ProductCategory) {
    Card(
        modifier = Modifier.height(150.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // ===================================================================
            // MISSING PIECE 2: Your actual images.
            // Replace the placeholder Icon with your real Image.
            // ===================================================================
            Image(
                painter = painterResource(id = category.imageRes), // <-- USE THIS LINE
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Adding a dark overlay for better text readability
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )

            Text(
                text = category.name,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainClothPreview() {
    MainClothHome(navController = rememberNavController())
}