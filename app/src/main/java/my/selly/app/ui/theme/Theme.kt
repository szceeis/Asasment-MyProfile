package my.selly.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = DarkSageOnPrimary,
    primaryContainer = DarkSagePrimaryContainer,
    onPrimaryContainer = DarkSageOnPrimaryContainer,
    secondary = DarkSageSecondary,
    onSecondary = DarkSageOnSecondary,
    secondaryContainer = DarkSageSecondaryContainer,
    onSecondaryContainer = DarkSageOnSecondaryContainer,
    tertiary = DarkEarthTertiary,
    onTertiary = DarkEarthOnTertiary,
    tertiaryContainer = DarkEarthTertiaryContainer,
    onTertiaryContainer = DarkEarthOnTertiaryContainer,
    background = DarkPineBackground,
    onBackground = DarkPineOnBackground,
    surface = DarkPineSurface,
    onSurface = DarkPineOnSurface,
    surfaceVariant = DarkPineSurfaceVariant,
    onSurfaceVariant = DarkPineOnSurfaceVariant,
    surfaceContainerLow = DarkPineSurfaceContainerLow,
    surfaceContainer = DarkPineSurfaceContainer,
    outline = DarkPineOutline,
    outlineVariant = DarkPineOutlineVariant,
    error = DarkSoftError,
    onError = DarkSoftOnError,
    errorContainer = DarkSoftErrorContainer,
    onErrorContainer = DarkSoftOnErrorContainer
)

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = SageOnPrimary,
    primaryContainer = SagePrimaryContainer,
    onPrimaryContainer = SageOnPrimaryContainer,
    secondary = SageSecondary,
    onSecondary = SageOnSecondary,
    secondaryContainer = SageSecondaryContainer,
    onSecondaryContainer = SageOnSecondaryContainer,
    tertiary = EarthTertiary,
    onTertiary = EarthOnTertiary,
    tertiaryContainer = EarthTertiaryContainer,
    onTertiaryContainer = EarthOnTertiaryContainer,
    background = MintBackground,
    onBackground = MintOnBackground,
    surface = MintSurface,
    onSurface = MintOnSurface,
    surfaceVariant = MintSurfaceVariant,
    onSurfaceVariant = MintOnSurfaceVariant,
    surfaceContainerLowest = MintSurfaceContainerLowest,
    surfaceContainerLow = MintSurfaceContainerLow,
    surfaceContainer = MintSurfaceContainer,
    outline = MintOutline,
    outlineVariant = MintOutlineVariant,
    error = SoftError,
    onError = SoftOnError,
    errorContainer = SoftErrorContainer,
    onErrorContainer = SoftOnErrorContainer
)

@Composable
fun SellyAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
