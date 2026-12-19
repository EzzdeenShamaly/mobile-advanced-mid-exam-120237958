package com.ezzdeen.exam

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Colors taken from the Figma design
val Green = Color(0xFF007F6A)
val TextDark = Color(0xFF222222)
val TextGray = Color(0xFF8A8A8A)
val FieldBorder = Color(0xFFE0E0E0)

// Routes of the three screens
object Routes {
    const val WELCOME = "welcome"   // Screen 1
    const val CART = "cart"         // Screen 2 (Card screen)
    const val CONTACT = "contact"   // Screen 3
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                App()
            }
        }
    }
}

// Navigation Compose: NavHost + NavController
@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) { WelcomeScreen(navController) }
        composable(Routes.CART) { CartScreen(navController) }
        composable(Routes.CONTACT) { ContactScreen(navController) }
    }
}

// Back button: return to the Welcome screen (Screen 1)
fun NavHostController.backToWelcome() {
    if (!popBackStack(Routes.WELCOME, inclusive = false)) navigate(Routes.WELCOME)
}

// ---------------------------------------------------------------------------
// Question 1 - Screen 1: Welcome screen
// ---------------------------------------------------------------------------
@Composable
fun WelcomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 32.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.img_basket),
            contentDescription = "Basket",
            modifier = Modifier.size(170.dp)
        )
        Spacer(Modifier.height(32.dp))
        Text(
            text = "Find food you love",
            color = Green,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Box(
            Modifier
                .width(16.dp)
                .height(2.dp)
                .background(Green)
        )
        Spacer(Modifier.height(24.dp))
        Text(
            text = "Discover the best menus from over\n100 cuisins and restaurants.",
            color = TextGray,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp
        )
        Spacer(Modifier.weight(1.3f))
        Button(
            onClick = { navController.navigate(Routes.CART) },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green)
        ) {
            Text("Go to Use", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(16.dp))
        OutlinedButton(
            onClick = { navController.navigate(Routes.CONTACT) },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp),
            border = BorderStroke(1.dp, FieldBorder),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = Green
            )
        ) {
            Text("Contact", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(16.dp))
    }
}

// ---------------------------------------------------------------------------
// Question 2 - Screen 2: Card screen (list with LazyColumn)
// ---------------------------------------------------------------------------
data class CartItem(
    val name: String,
    val quantity: Int,
    val weight: String,
    val price: String,
    val image: Int
)

val cartItems = listOf(
    CartItem("Michelin Corn", 2, "5Kg", "29.5 SR", R.drawable.img_salmon),
    CartItem("Michelin Corn", 2, "5Kg", "29.5 SR", R.drawable.img_broccoli),
    CartItem("Michelin Corn", 2, "14Kg", "29.5 SR", R.drawable.img_corn),
    CartItem("Michelin Corn", 2, "5Kg", "29.5 SR", R.drawable.img_salmon),
    CartItem("Michelin Corn", 2, "5Kg", "29.5 SR", R.drawable.img_broccoli),
    CartItem("Michelin Corn", 2, "14Kg", "29.5 SR", R.drawable.img_corn),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavHostController) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cart", fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.backToWelcome() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Text(
                        "${cartItems.size} items",
                        fontSize = 13.sp,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Green,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    Toast.makeText(context, "Check Out", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Green)
            ) {
                Text("Check Out (29.5 SR)", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        },
        containerColor = Color.White
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(cartItems) { item ->
                CartListItem(item)
                HorizontalDivider(color = FieldBorder)
            }
        }
    }
}

// Separate Composable for one list item
@Composable
fun CartListItem(item: CartItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.image),
            contentDescription = item.name,
            modifier = Modifier.size(width = 70.dp, height = 55.dp)
        )
        Spacer(Modifier.width(20.dp))
        Column {
            Text(item.name, color = TextDark, fontSize = 16.sp)
            Spacer(Modifier.height(2.dp))
            Row {
                Text("${item.quantity}x ", color = Green, fontSize = 13.sp)
                Text("items   |   ${item.weight}", color = TextGray, fontSize = 13.sp)
            }
            Spacer(Modifier.height(4.dp))
            Text(item.price, color = Green, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    }
}

// ---------------------------------------------------------------------------
// Question 2 - Screen 3: Contact screen (TopAppBar + Card + OutlinedTextField)
// ---------------------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(navController: NavHostController) {
    val context = LocalContext.current
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Contact",
                        fontSize = 20.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.backToWelcome() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = { Spacer(Modifier.width(48.dp)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Green,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF7F7F7)
    ) { innerPadding ->
        Card(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Contact Info", color = Green, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(16.dp))

                FieldLabel("Full Name")
                ContactField(fullName, { fullName = it }, "Full Name")
                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column(Modifier.weight(1f)) {
                        FieldLabel("Phone")
                        ContactField(phone, { phone = it }, "966 XXXX XXXX", KeyboardType.Phone)
                    }
                    Column(Modifier.weight(1f)) {
                        FieldLabel("Email")
                        ContactField(email, { email = it }, "Email", KeyboardType.Email)
                    }
                }
                Spacer(Modifier.height(12.dp))

                FieldLabel("Address Details")
                ContactField(
                    value = address,
                    onValueChange = { address = it },
                    placeholder = "like Dubai, emara street,...",
                    singleLine = false,
                    modifier = Modifier.height(130.dp)
                )
                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {
                        val message = if (fullName.isBlank() || phone.isBlank() || email.isBlank()) {
                            "Please fill in your name, phone and email"
                        } else {
                            "Thank you $fullName, your message was sent"
                        }
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green)
                ) {
                    Text("Send", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun FieldLabel(text: String) {
    Text(text, color = TextDark, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp))
}

@Composable
fun ContactField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color(0xFFBDBDBD), fontSize = 13.sp) },
        singleLine = singleLine,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(6.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = FieldBorder,
            focusedBorderColor = Green,
            cursorColor = Green
        ),
        modifier = modifier.fillMaxWidth()
    )
}
