package com.example.composebasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composebasics.data.local.TaskDatabase
import com.example.composebasics.data.repository.RoomTaskRepositoryImpl
import com.example.composebasics.ui.home.HomeScreen
import com.example.composebasics.ui.home.HomeViewModelFactory
import com.example.composebasics.ui.theme.ComposeBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = TaskDatabase.getDatabase(this)
        val repository = RoomTaskRepositoryImpl(database.taskDao())
        val factory = HomeViewModelFactory(repository)

        setContent {
            ComposeBasicsTheme {
                HomeScreen(viewModelFactory = factory)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}
/*@Composable
fun HomeScreen(){
    var count by remember { mutableStateOf(0)}
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "Clicked $count times ",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {count++}) {
            Text(text = "click click")
        }
    }

}*/

@Composable
fun SimpleList(){
    var count by remember { mutableStateOf(0)}
    val items = List(count){"Item $it"}

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "Clicked $count times",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {count++}) {
            Text(text = "Add to list")
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn{
            items(items){item ->
                Text(text = item)
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeBasicsTheme {
       SimpleList()

        //Greeting("Android")
    }
}