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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gt.uvg.laboratorio05.data.articles
import gt.uvg.laboratorio05.model.Article
import gt.uvg.laboratorio05.ui.theme.Gray

@Composable
fun MediumArticle(
    article: Article,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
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
                        .background(Color.Red),
                    contentAlignment = Alignment.Center
                ) { }
                Text(
                    text = article.author,
                    color = Gray,
                    fontSize = 12.sp
                )
            }
            Text(
                text = article.title,
                fontSize = 18.sp,
            )
            Text(
                text = article.excerpt,
                textAlign = TextAlign.Justify,
                fontSize = 14.sp
            )
            Row() {
                Text(
                    text = "${article.readingMinutes} min de lectura · ${article.date}",
                    fontSize = 12.sp
                )
            }
        }
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color.Red)
        ) { }
    }
}



@Preview(showBackground = true)
@Composable
fun MediumArticlePreview() {
    MediumArticle(
        article = articles[0],
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}

