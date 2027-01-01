package ru.wolfrussia.launcher

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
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

private const val SERVER_IP = "5.182.4.101"
private const val SERVER_PORT = 4445
private const val SERVER_ADDRESS = "$SERVER_IP:$SERVER_PORT"

private val Night = Color(0xFF080D18)
private val Panel = Color(0xFF111C30)
private val Blue = Color(0xFF258BFF)
private val Red = Color(0xFFE43D55)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WolfHome(
                onPlay = {
                    try {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("samp://$SERVER_ADDRESS")
                            )
                        )
                        "Открываем совместимый SA-MP клиент…"
                    } catch (_: ActivityNotFoundException) {
                        "Не найден клиент, поддерживающий ссылку samp://. Установи совместимый Android SA-MP клиент."
                    } catch (_: Exception) {
                        "Не удалось открыть SA-MP клиент."
                    }
                }
            )
        }
    }
}

@Composable
private fun WolfHome(onPlay: () -> String) {
    var notice by remember {
        mutableStateOf("Адрес сервера настроен. Для игры нужен совместимый SA-MP клиент.")
    }
    Surface(Modifier.fillMaxSize(), color = Night) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF142746), Night)))
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(30.dp))
            Text("🐺", fontSize = 66.sp)
            Text("WOLF RUSSIA", color = Color.White, fontSize = 30.sp,
                fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            Text("ROLE PLAY • ANDROID", color = Blue, fontSize = 12.sp, letterSpacing = 3.sp)
            Spacer(Modifier.height(30.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("ИГРОВОЙ СЕРВЕР", color = Color.LightGray, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("●", color = Blue, fontSize = 18.sp)
                        Spacer(Modifier.width(8.dp))
                        Text("Адрес настроен", color = Color.White, fontSize = 19.sp,
                            fontWeight = FontWeight.Bold)
                    }
                    Text(SERVER_ADDRESS, color = Color(0xFF9EADC4),
                        modifier = Modifier.padding(top = 8.dp))
                    Text("Онлайн пока не проверяется", color = Color(0xFF9EADC4),
                        modifier = Modifier.padding(top = 4.dp), fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(18.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("НОВОСТИ ПРОЕКТА", color = Blue, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Добро пожаловать в WOLF RUSSIA!",
                        color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text("Здесь будут новости и обновления сервера.",
                        color = Color(0xFF9EADC4), modifier = Modifier.padding(top = 5.dp))
                }
            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = {
                    notice = onPlay()
                },
                modifier = Modifier.fillMaxWidth().height(62.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Blue)
            ) {
                Text("PLAY", fontSize = 22.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
            }
            Text(notice, color = Color(0xFFB7C4D8), fontSize = 11.sp,
                modifier = Modifier.padding(top = 12.dp))
            Text("WOLF RUSSIA • VERSION 1.0.1", color = Color(0xFF64748B),
                fontSize = 10.sp, modifier = Modifier.padding(top = 18.dp, bottom = 8.dp))
        }
    }
}
