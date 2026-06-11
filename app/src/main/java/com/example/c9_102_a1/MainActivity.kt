package com.example.c9_102_a1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        UserProfileScreen()
        }
    }
}

@Composable
fun UserProfileScreen() {
    var name by remember { mutableStateOf("Wendell Richards") }
    val birthday: String = "Sept 16 1985"
    val age = 40
    val address by remember { mutableStateOf( "5010 Foot Wedge")}
    var username by remember { mutableStateOf("w.richards")}
    var like by remember {mutableIntStateOf(0)}
    var isVerified: Boolean = false

    val friends by remember { mutableStateOf(mutableStateListOf("Mike", "Jay", "Felicia", "Myles", "Jada"))}

    Surface() {
        ProfileContent(
            name,
            age,
            birthday,
            address,
            username,
            isVerified,
            likesCount = like ,
            onLike = { like++ },
            onChangeUsername = {username = "@newUser123"}
        )

    }
}



@Composable
fun ProfileContent(
    name: String,
    age: Int,
    birthday: String,
    address: String,
    username: String,
    isVerified: Boolean,
    likesCount: Int,
    onLike: () -> Int,
    onChangeUsername: () -> Unit,
    ) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "User Profile",
            modifier = Modifier.padding(30.dp))
        Text(text = "Name: $name",
            modifier = Modifier.padding(5.dp))
        Text(text = "Age: $age",
            modifier = Modifier.padding(30.dp))
        Text(text = "Birthday: $birthday",
            modifier = Modifier.padding(5.dp))
        Text(text = "Address: $address",
            modifier = Modifier.padding(30.dp))
        Text(text = "Verified: $isVerified",
            modifier = Modifier.padding(5.dp))
        Text(text = "Likes: $likesCount",
            modifier = Modifier.padding(30.dp))

    }

}

//@Preview(showBackground = true)

