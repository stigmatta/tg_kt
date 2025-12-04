package site.odintsov.telegram

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import site.odintsov.telegram.ui.theme.TelegramTheme


class MainActivity : ComponentActivity() {

    data class ChatItem(
        val avatar: Int?,
        val name: String,
        val lastMessage: String,
        val time: String,
        val unread: Int,
        val isSent: Boolean,
        val isRead: Boolean
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TelegramTheme {
                val sampleChats = listOf(
                    ChatItem(R.drawable.avatar1, "Друг", "Йду до тебе", "14:20", 2, true, false),
                    ChatItem(R.drawable.avatar3, "Мама ❤️", "Добре синку", "Вчора", 0, true, true),
                    ChatItem(R.drawable.avatar2, "Робота", "Відправив звіт", "10:15", 1, false, false),
                    ChatItem(R.drawable.avatar1, "Друг", "Йду до тебе", "14:20", 2, true, false),
                    ChatItem(R.drawable.avatar3, "Мама ❤️", "Добре синку", "Вчора", 0, true, true),
                    ChatItem(R.drawable.avatar2, "Робота", "Відправив звіт", "10:15", 1, false, false),
                    ChatItem(R.drawable.avatar1, "Друг", "Йду до тебе", "14:20", 2, true, false),
                    ChatItem(R.drawable.avatar3, "Мама ❤️", "Добре синку", "Вчора", 0, true, true),
                    ChatItem(R.drawable.avatar2, "Робота", "Відправив звіт", "10:15", 1, false, false),
                    ChatItem(R.drawable.avatar1, "Друг", "Йду до тебе", "14:20", 2, true, false),
                    ChatItem(R.drawable.avatar3, "Мама ❤️", "Добре синку", "Вчора", 0, true, true),
                    ChatItem(R.drawable.avatar2, "Робота", "Відправив звіт", "10:15", 1, false, false),
                )

                Surface(modifier = Modifier.fillMaxSize()) {
                    ChatList(chats = sampleChats)
                }
            }
        }
    }
}

@Composable
fun ChatList(chats: List<MainActivity.ChatItem>) {
    LazyColumn(modifier = Modifier.padding(top = 60.dp)) {
        items(chats) { chat ->
            ChatRow(chat)
        }
    }
}

@Composable
fun AvatarImage(
    avatarRes: Int?,
    name: String,
    modifier: Modifier = Modifier
) {
    if (avatarRes != null && avatarRes != 0) {
        AsyncImage(
            model = avatarRes,
            contentDescription = "Avatar",
            modifier = modifier.clip(CircleShape).size(70.dp),
            contentScale = ContentScale.Crop
        )
    } else {
        val initials = name
            .split(" ")
            .mapNotNull { it.firstOrNull()?.uppercase() }
            .take(2)
            .joinToString("")

        Box(
            modifier = modifier
                .clip(CircleShape)
                .background(Color(0xFFBBBBBB)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}


@Composable
fun ChatRow(chat: MainActivity.ChatItem) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        AvatarImage(
            avatarRes = chat.avatar,
            name = chat.name
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = chat.name,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(text = chat.time, color = Color.Gray)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = chat.lastMessage,
                    color = Color.Gray,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    when {
                        chat.isSent && chat.isRead -> "✓✓"
                        chat.isSent -> "✓"
                        else -> ""
                    },
                    color = Color.Blue
                )
            }
        }

        if (chat.unread > 0) {
            Box(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .background(Color(0xFF1E88E5), CircleShape)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(text = chat.unread.toString(), color = Color.White)
            }
        }
    }
}

