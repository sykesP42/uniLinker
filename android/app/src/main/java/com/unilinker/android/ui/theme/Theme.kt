package com.unilinker.android.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.unilinker.android.R

/**
 * UniLinker Industrial Theme — the SINGLE design-language source.
 *
 * - 暖灰基调 + 铜金色功能色
 * - JetBrains Mono 数字/读数（真等宽 + tnum 内建，OFL 许可，随 APK 打包）
 * - 圆角三级 4/8/12；间距四级 4/8/12/16
 * - 无装饰元素；状态色仅用于告警
 *
 * Everything user-facing reads from HERE (tokens or MaterialTheme) — no
 * per-file inline sp/radius/alpha decisions.
 */

// ═══════════════════════════════════════════════════════════════
// COLOR SYSTEM: Industrial Warm Gray + Copper
// ═══════════════════════════════════════════════════════════════

// Primary: Copper (温暖工业感)
val Copper = Color(0xFFC49A6C)
val OnCopper = Color(0xFF1A1A1A)

// Background layers: Warm gray gradient
val BackgroundDeep = Color(0xFF121210)      // 主背景
val BackgroundSurface = Color(0xFF1C1C18)   // 卡片背景
val BackgroundVariant = Color(0xFF262620)   // 分区背景

// Text: Warm gray scale
val TextPrimary = Color(0xFFE8E6E0)         // 主文字
val TextSecondary = Color(0xFFB8B6B0)       // 次文字
val TextTertiary = Color(0xFF7A7872)        // 辅助文字

// Borders
val BorderStrong = Color(0xFF3A3A34)        // 强边框
val BorderWeak = Color(0xFF2A2A26)          // 弱边框

// Status colors (only for alerts)
val StatusError = Color(0xFFE85D4C)         // 暖红 - 错误
val StatusWarning = Color(0xFFD4A84B)       // 琥珀金 - 等待
val StatusSuccess = Color(0xFF7BA05B)       // 苔藓绿 - 成功

/** The shared alpha vocabulary — replaces ten ad-hoc copy(alpha=…) values. */
object SurfaceAlpha {
    const val PANEL = 0.96f         // 面板底
    const val CARD = 0.92f          // 卡片底
    const val HUD = 0.67f           // HUD 悬浮底
    const val DIM = 0.40f           // 悬浮球闲置变暗
    const val CHIP_SELECTED_BG = 0.15f
}

val IndustrialColorScheme = darkColorScheme(
    // Primary
    primary = Copper,
    onPrimary = OnCopper,
    primaryContainer = Copper.copy(alpha = SurfaceAlpha.CHIP_SELECTED_BG),
    onPrimaryContainer = TextPrimary,

    // Secondary
    secondary = TextSecondary,
    onSecondary = BackgroundDeep,
    secondaryContainer = BackgroundVariant,
    onSecondaryContainer = TextSecondary,

    // Background layers
    background = BackgroundDeep,
    onBackground = TextPrimary,
    surface = BackgroundSurface,
    onSurface = TextSecondary,
    surfaceVariant = BackgroundVariant,
    onSurfaceVariant = TextTertiary,

    // Outlines
    outline = BorderStrong,
    outlineVariant = BorderWeak,

    // Error
    error = StatusError,
    onError = TextPrimary,
    errorContainer = StatusError.copy(alpha = 0.15f),
    onErrorContainer = StatusError,

    // Inverse
    inverseSurface = TextPrimary,
    inverseOnSurface = BackgroundDeep,
    inversePrimary = Copper
)

// ═══════════════════════════════════════════════════════════════
// TYPOGRAPHY: JetBrains Mono (real, bundled) for readouts
// ═══════════════════════════════════════════════════════════════

/** JetBrains Mono (OFL). Readouts/HUD numbers/diagnostics — real tabular
 *  monospace, tnum baked in. UI prose stays on the platform sans. */
val JetBrainsMono = FontFamily(
    Font(R.font.jetbrains_mono_regular, FontWeight.Normal),
    Font(R.font.jetbrains_mono_medium, FontWeight.Medium),
    Font(R.font.jetbrains_mono_bold, FontWeight.Bold),
)

/** Numeric readout style: tnum + mono baked in — replaces the 8 inline
 *  fontFeatureSettings="tnum" patches. */
val NumericReadout = TextStyle(
    fontFamily = JetBrainsMono,
    fontWeight = FontWeight.Medium,
    fontSize = 13.sp,
    fontFeatureSettings = "tnum",
    letterSpacing = 0.sp,
)

private val IndustrialTypography = Typography(
    // 标题：Bold，不大
    headlineLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),
    headlineSmall = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),

    // 标题组件
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),
    titleSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        letterSpacing = 0.sp,
        color = TextSecondary
    ),

    // 正文
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp,
        color = TextPrimary
    ),
    bodySmall = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        letterSpacing = 0.sp,
        color = TextSecondary
    ),

    // 标签：数字/读数类走 JetBrains Mono（tnum 内建）
    labelLarge = TextStyle(
        fontFamily = JetBrainsMono,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        fontFeatureSettings = "tnum",
        letterSpacing = 0.5.sp,
        color = TextSecondary
    ),
    labelMedium = TextStyle(
        fontFamily = JetBrainsMono,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        fontFeatureSettings = "tnum",
        letterSpacing = 0.5.sp,
        color = TextTertiary
    ),
    labelSmall = TextStyle(
        fontFamily = JetBrainsMono,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        fontFeatureSettings = "tnum",
        letterSpacing = 0.5.sp,
        color = TextTertiary
    )
)

// ═══════════════════════════════════════════════════════════════
// THEME COMPOSABLE
// ═══════════════════════════════════════════════════════════════

@Composable
fun UniLinkerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = IndustrialColorScheme,
        typography = IndustrialTypography,
        content = content,
    )
}

// ═══════════════════════════════════════════════════════════════
// DESIGN CONSTANTS: the ONLY spacing/radius/motion vocabulary
// ═══════════════════════════════════════════════════════════════

object IndustrialDesign {
    // 间距四级（4/8/12/16/24）——旧 2/5/6/9/10/14/18 一律就近归档
    val SP_XS = 4.dp
    val SP_S = 8.dp
    val SP_M = 12.dp
    val SP_L = 16.dp
    val SP_XL = 24.dp

    // 圆角三级（4/8/12）+ 胶囊/圆
    val R_SHARP = 4.dp
    val R_ROUND = 8.dp
    val R_CARD = 12.dp
    val R_FULL = 100.dp

    // 字号区间
    const val FONT_SIZE_MIN = 10
    const val FONT_SIZE_MAX = 18

    // 动效时长
    const val ANIM_INSTANT = 0
    const val ANIM_FAST = 100
    const val ANIM_NORMAL = 150
    const val ANIM_SLOW = 300

    // 状态指示器
    const val STATUS_INDICATOR_SIZE = 48
}
