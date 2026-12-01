package zw.co.blissfulevents.gigs.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Blissful Studio palette, taken from the Blissful Studio logo (purple and gold).
// Contrast checked: Purple on white 14.4:1, Gold on Purple 7.8:1, AmberText on white 6.8:1.
// Amber #D07000 is only 3.5:1 on white, so it is used for large accents, never for body text.
val Purple = Color(0xFF4A0060)
val Plum = Color(0xFF34013B)
val Violet = Color(0xFF7A1FA2)
val Gold = Color(0xFFF2B51C)
val Amber = Color(0xFFD07000)
val AmberText = Color(0xFF8A4B00)
val Ink = Color(0xFF1D1A20)
val Paper = Color(0xFFFBF8FC)
val Success = Color(0xFF2E7D32)
val Danger = Color(0xFFB3261E)

private val Light = lightColorScheme(
    primary = Purple, onPrimary = Color.White,
    primaryContainer = Color(0xFFF3E3F8), onPrimaryContainer = Plum,
    secondary = AmberText, onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE7B0), onSecondaryContainer = Color(0xFF3A2600),
    tertiary = Violet, onTertiary = Color.White,
    background = Paper, onBackground = Ink,
    surface = Color.White, onSurface = Ink,
    surfaceVariant = Color(0xFFF2EBF5), onSurfaceVariant = Color(0xFF4E4754),
    outline = Color(0xFF7F7686),
    error = Danger, onError = Color.White,
)

private val Dark = darkColorScheme(
    primary = Color(0xFFE3B6F5), onPrimary = Plum,
    primaryContainer = Violet, onPrimaryContainer = Color(0xFFF7E7FD),
    secondary = Gold, onSecondary = Plum,
    secondaryContainer = Color(0xFF5C4100), onSecondaryContainer = Color(0xFFFFDEA0),
    tertiary = Color(0xFFD9A8EE), onTertiary = Plum,
    background = Color(0xFF1A0B1F), onBackground = Color(0xFFEDE1F0),
    surface = Color(0xFF231329), onSurface = Color(0xFFEDE1F0),
    surfaceVariant = Color(0xFF33223A), onSurfaceVariant = Color(0xFFD3C4DA),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
)

private val Type = Typography().let { t ->
    t.copy(
        headlineMedium = t.headlineMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.5).sp),
        titleLarge = t.titleLarge.copy(fontWeight = FontWeight.SemiBold),
        titleMedium = t.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
        bodyMedium = TextStyle(fontSize = 15.sp, lineHeight = 22.sp),
        labelLarge = t.labelLarge.copy(fontWeight = FontWeight.SemiBold),
    )
}

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
)

@Composable
fun BlissfulTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Dark else Light, typography = Type, shapes = AppShapes, content = content)
}
