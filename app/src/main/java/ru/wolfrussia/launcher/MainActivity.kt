package ru.wolfrussia.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val SERVER_ADDRESS = "5.182.4.101:4445"
private val Night = Color(0xFF080B12)
private val Panel = Color(0xFF151B27)
private val Red = Color(0xFFE53945)
private val Muted = Color(0xFF9AA6B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WolfHome() }
    }
}

@Composable
private fun WolfHome() {
    var notice by remember {
        mutableStateOf("Игровой клиент готовится к интеграции. Файлы GTA:SA 2.10 пока не добавлены.")
    }
    Surface(Modifier.fillMaxSize(), color = Night) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF25202A), Night, Color(0xFF090D16))))
                .padding(horizontal = 22.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            Text("🐺", fontSize = 72.sp)
            Text("WOLF RUSSIA", color = Color.White, fontSize = 29.sp,
                fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            Text("CRMP ROLE PLAY", color = Red, fontSize = 12.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
            Spacer(Modifier.height(28.dp))
            InfoPanel(title = "ИГРОВОЙ СЕРВЕР") {
                Text(SERVER_ADDRESS, color = Color.White, fontSize = 20.sp,
                    fontWeight = FontWeight.Bold)
                Text("SA-MP 0.3.7 • CRMP", color = Muted, fontSize = 12.sp)
                Text("Статус сервера не проверен", color = Color(0xFFFFC46B), fontSize = 12.sp)
            }
            Spacer(Modifier.height(14.dp))
            InfoPanel(title = "СОСТОЯНИЕ КЛИЕНТА") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("●", color = Red, fontSize = 13.sp)
                    Spacer(Modifier.width(8.dp))
                    Text("Требуется интеграция", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Text("Основа Android-клиента выбрана. Для сборки нужны оригинальные игровые файлы GTA:SA 2.10.",
                    color = Muted, fontSize = 13.sp)
            }
            Spacer(Modifier.height(14.dp))
            InfoPanel(title = "НОВОСТИ") {
                Text("Добро пожаловать в WOLF RUSSIA!",
                    color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text("Здесь появятся новости и обновления проекта.",
                    color = Muted, fontSize = 13.sp)
            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = {
                    notice = "PLAY станет доступна после встраивания и проверки игрового клиента."
                },
                modifier = Modifier.fillMaxWidth().height(62.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Red)
            ) {
                Text("PLAY", fontSize = 22.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
            }
            Text(notice, color = Muted, fontSize = 11.sp,
                modifier = Modifier.padding(top = 12.dp))
            Text("WOLF RUSSIA • BUILD 1.1", color = Color(0xFF657083),
                fontSize = 10.sp, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
        }
    }
}

@Composable
private fun InfoPanel(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, color = Red, fontSize = 11.sp, fontWeight = FontWeight.Black,
                letterSpacing = 1.5.sp)
            content()
        }
    }
}
