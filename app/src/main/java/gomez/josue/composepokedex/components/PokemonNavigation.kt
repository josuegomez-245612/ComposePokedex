package gomez.josue.composepokedex.components

import android.graphics.BitmapFactory
import android.util.TypedValue
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PokemonNavigation(
    position: String,
    @DrawableRes image: Int,
    name: String,
    number: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val res = context.resources

    val isVector = remember(image) {
        if (image == 0) return@remember false
        val value = TypedValue()
        res.getValue(image, value, true)
        value.string?.endsWith(".xml") == true
    }

    val painter: Painter? = if (isVector) {
        painterResource(id = image)
    } else {
        remember(image) {
            try {
                if (image != 0) {
                    val bitmap = BitmapFactory.decodeResource(res, image)
                    bitmap?.let { BitmapPainter(it.asImageBitmap()) }
                } else null
            } catch (e: Exception) {
                null
            }
        }
    }

    Row(
        modifier = modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (position.lowercase() == "left") {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Previous",
                modifier = Modifier.size(24.dp)
            )
            if (painter != null) {
                Image(
                    painter = painter,
                    contentDescription = name,
                    modifier = Modifier.size(40.dp).padding(horizontal = 4.dp)
                )
            }
            Column {
                Text(
                    text = name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "#${number.toString().padStart(3, '0')}",
                    fontSize = 12.sp
                )
            }
        } else if (position.lowercase() == "right") {
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "#${number.toString().padStart(3, '0')}",
                    fontSize = 12.sp
                )
            }
            if (painter != null) {
                Image(
                    painter = painter,
                    contentDescription = name,
                    modifier = Modifier.size(40.dp).padding(horizontal = 4.dp)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Next",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
