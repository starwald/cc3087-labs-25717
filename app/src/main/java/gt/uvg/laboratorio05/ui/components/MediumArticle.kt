package gt.uvg.laboratorio05.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gt.uvg.laboratorio05.model.Article
import gt.uvg.laboratorio05.ui.theme.Gray

@Composable
fun MediumArticle(
    article: Article
) {
    Row() {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                //Article name
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color.Red),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = article.name.firstOrNull()?.toString() ?: "",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
                Text(
                    text = article.name,
                    color = Gray
                )
            }
            Text(
                text = article.title,
                fontSize = 24.sp
            )
            Text(
                text = article.resume,
                textAlign = TextAlign.Justify
            )
            Text(
                text = "${article.readTime} min de lectura · ${article.date}"
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MediumArticlePreview() {
    val name = "Ana Robles"
    val title = "Por qué su primera app se siente lenta"
    val resume = "Tres desiciones de arranque que nadie revisa hasta que ya es tarde"
    val readTime = 5
    val date = "12 dic"
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(horizontal = 16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .height(56.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color.Black),
                    contentAlignment = Alignment.Center // IA utilizada para centrar el contenido
                ) {
                    Text(
                        text = "M",
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }
                Text(
                    text = "Lecturas"
                )
                Row(
                    modifier = Modifier.width(170.dp)
                ) { }
                Text(
                    text = "Escribir"
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color.Red)
                ) { }
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Para ti"
                )
                Text(
                    text = "Siguiendo"
                )
                Text(
                    text = "Destacados"
                )
            }
            Box(
                modifier = Modifier.size(1.dp)
            ) { }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // IA utilizada para arreglar el orden de los elementos
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        //Article name
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(Color.Red)
                        ) { }
                        Text(
                            text = name,
                            color = Gray
                        )
                    }
                    Text(
                        text = title,
                        fontSize = 24.sp
                    )
                    Text(
                        text = resume,
                        textAlign = TextAlign.Justify
                    )
                    Row() {
                        Text(
                            text = "$readTime min de lectura · $date"
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.Red)
                ) { }
            }
            Box(
                modifier = Modifier.size(1.dp)
            ) { }
        }
    }
}