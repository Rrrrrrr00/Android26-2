@file:OptIn(ExperimentalMaterial3Api::class)

package ru.urfu.droidpractice1.content

import android.content.Intent
import androidx.compose.foundation.Image
import coil.compose.rememberAsyncImagePainter
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.urfu.droidpractice1.R
import ru.urfu.droidpractice1.ui.theme.DroidPractice1Theme

@Composable
fun MainActivityScreen(
    onNavigateToSecond: () -> Unit = {},
    isSecondArticleRead: Boolean = false
    ) {

    var likes by rememberSaveable { mutableIntStateOf(0) }
    val context = LocalContext.current

    DroidPractice1Theme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(id = R.string.article_title)
                        )
                    }
                )
            }) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {

                Text(
                    text = "🍪 Шоколадное печенье",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF8B4513)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Хрустящее снаружи, мягкое внутри",
                    fontSize = 16.sp,
                    color = Color(0xFFA0522D)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = "https://foodiesfeed.com/ru/free-food-photo/chocolate-chip-cookies-with-orange-marmalade",
                            placeholder = painterResource(id = R.drawable.choco),
                            error = painterResource(id = R.drawable.choco)
                        ),
                        contentDescription = "Шоколадное печенье",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFDF5E6)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Text(
                            text = "📝 Ингредиенты:",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF8B4513)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(text = "• 100 г сливочного масла")
                        Text(text = "• 80 г сахара")
                        Text(text = "• 1 яйцо")
                        Text(text = "• 150 г муки")
                        Text(text = "• 50 г тёмного шоколада")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "👩‍🍳 Приготовление:",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF8B4513)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "1. Взбейте масло с сахаром\n" +
                            "2. Добавьте яйцо, перемешайте\n" +
                            "3. Всыпьте муку и кусочки шоколада\n" +
                            "4. Выпекайте 12 минут при 180°C",
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = { likes++ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF8B4513)
                        )
                    ) {
                        Text("👍 $likes")
                    }

                    Button(
                        onClick = {
                            val shareIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT,
                                    "Рецепт шоколадного печенья 🍪\n\n" +
                                            "Ингредиенты: масло, сахар, яйцо, мука, шоколад\n" +
                                            "Выпекать 12 минут при 180°C")
                                type = "text/plain"
                            }
                            context.startActivity(
                                Intent.createChooser(shareIntent, "Поделиться рецептом")
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFCD853F)
                        )
                    ) {
                        Text("📤")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onNavigateToSecond,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSecondArticleRead) {
                            Color(0xFFA9A9A9)
                        } else {
                            Color(0xFF8B4513)
                        }
                    )
                ) {
                    Text(
                        text = "👉 Рецепт овсяного печенья",
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainActivityScreen()
}