package com.example.gamer.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamer.R

@Composable
fun StoreFragment(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            StoreGameCard(
                gameImage = R.drawable.red,
                gameName = "Red Dead Redemption 2",
                platform = "PS4 Games",
                price = "70.0 $"
            )

            Spacer(Modifier.height(16.dp))

            StoreGameCard(
                gameImage = R.drawable.grand,
                gameName = "Grand Theft Auto 5",
                platform = "PS4 Games",
                price = "30.0 $"
            )

            Spacer(Modifier.height(16.dp))

            StoreGameCard(
                gameImage = R.drawable.thezelda,
                gameName = "The Legend of Zelda",
                platform = "Nintendo Switch",
                price = "90.0 $"
            )

            Spacer(Modifier.height(16.dp))

            StoreGameCard(
                gameImage = R.drawable.godofwar,
                gameName = "God of War Ragnarok",
                platform = "PS4 Games",
                price = "60.0 $"
            )

            Spacer(Modifier.height(100.dp))
        }

        FloatingActionButton(
            onClick = { /* TODO */ },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = Color(0xFFE91E63)
        ) {
            Icon(
                Icons.Filled.Add,
                contentDescription = "Add",
                tint = Color.White
            )
        }
    }
}

@Composable
fun StoreGameCard(
    gameImage: Int,
    gameName: String,
    platform: String,
    price: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Image du jeu - Taille fixée à 80x80 dp
            Card(
                modifier = Modifier.size(80.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Image(
                    painter = painterResource(id = gameImage),
                    contentDescription = gameName,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(Modifier.width(12.dp))

            // Informations du jeu
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    gameName,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE91E63)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    platform,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    price,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Icône panier
            IconButton(
                onClick = { /* TODO */ }
            ) {
                Icon(
                    Icons.Filled.ShoppingCart,
                    contentDescription = "Add to cart",
                    tint = Color(0xFFE91E63)
                )
            }
        }
    }
}