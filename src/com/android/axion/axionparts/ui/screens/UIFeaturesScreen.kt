package com.android.axion.axionparts.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.DynamicFeed
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.SignalCellularAlt
import androidx.compose.material.icons.filled.SwipeVertical
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.axion.axionparts.R
import com.android.axion.axionparts.ui.components.FeatureCard
import com.android.axion.compose.preferences.*
import com.android.axion.compose.scaffold.AxionScaffold

private enum class UIFeaturesSubScreen {
    MAIN,
    QUICK_SETTINGS,
    VOLUME_PANEL,
    STATUS_BAR,
    DYNAMIC_BAR,
    AX_BAR,
    DYNAMIC_BAR_GUIDE,
    SCROLL_BOUNCE,
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun UIFeaturesScreen(onBackClick: () -> Unit) {
    var currentScreen by rememberSaveable { mutableStateOf(UIFeaturesSubScreen.MAIN) }

    val screenTitle =
        when (currentScreen) {
            UIFeaturesSubScreen.MAIN -> stringResource(R.string.user_interface)
            UIFeaturesSubScreen.QUICK_SETTINGS -> stringResource(R.string.quick_settings)
            UIFeaturesSubScreen.VOLUME_PANEL -> stringResource(R.string.volume_panel)
            UIFeaturesSubScreen.STATUS_BAR -> stringResource(R.string.status_bar)
            UIFeaturesSubScreen.DYNAMIC_BAR -> stringResource(R.string.dynamic_bar)
            UIFeaturesSubScreen.AX_BAR -> stringResource(R.string.axbar_title)
            UIFeaturesSubScreen.DYNAMIC_BAR_GUIDE -> stringResource(R.string.dynamic_bar_guide_title)
            UIFeaturesSubScreen.SCROLL_BOUNCE -> stringResource(R.string.scroll_bounce)
        }

    val handleBack: () -> Unit = {
        if (currentScreen == UIFeaturesSubScreen.MAIN) {
            onBackClick()
        } else {
            currentScreen = UIFeaturesSubScreen.MAIN
        }
    }

    BackHandler(enabled = currentScreen != UIFeaturesSubScreen.MAIN, onBack = handleBack)

    AxionScaffold(title = screenTitle, onBackClick = handleBack) { innerPadding ->
        val motionScheme = MaterialTheme.motionScheme
        AnimatedContent(
            targetState = currentScreen,
            transitionSpec = {
                val isNavigatingForward = targetState != UIFeaturesSubScreen.MAIN

                if (isNavigatingForward) {
                    (slideInHorizontally(
                            animationSpec = motionScheme.defaultSpatialSpec(),
                            initialOffsetX = { fullWidth -> fullWidth },
                        ) + fadeIn(animationSpec = motionScheme.defaultEffectsSpec()))
                        .togetherWith(
                            slideOutHorizontally(
                                animationSpec = motionScheme.defaultSpatialSpec(),
                                targetOffsetX = { fullWidth -> -fullWidth / 3 },
                            ) + fadeOut(animationSpec = motionScheme.defaultEffectsSpec())
                        )
                } else {
                    (slideInHorizontally(
                            animationSpec = motionScheme.defaultSpatialSpec(),
                            initialOffsetX = { fullWidth -> -fullWidth / 3 },
                        ) + fadeIn(animationSpec = motionScheme.defaultEffectsSpec()))
                        .togetherWith(
                            slideOutHorizontally(
                                animationSpec = motionScheme.defaultSpatialSpec(),
                                targetOffsetX = { fullWidth -> fullWidth },
                            ) + fadeOut(animationSpec = motionScheme.defaultEffectsSpec())
                        )
                }
            },
            label = "screenTransition",
        ) { screen ->
            when (screen) {
                UIFeaturesSubScreen.MAIN ->
                    UIFeaturesMainContent(
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToQuickSettings = {
                            currentScreen = UIFeaturesSubScreen.QUICK_SETTINGS
                        },
                        onNavigateToVolumePanel = {
                            currentScreen = UIFeaturesSubScreen.VOLUME_PANEL
                        },
                        onNavigateToStatusBar = { currentScreen = UIFeaturesSubScreen.STATUS_BAR },
                        onNavigateToDynamicBar = { currentScreen = UIFeaturesSubScreen.DYNAMIC_BAR },
                        onNavigateToAxBar = { currentScreen = UIFeaturesSubScreen.AX_BAR },
                        onNavigateToScrollBounce = {
                            currentScreen = UIFeaturesSubScreen.SCROLL_BOUNCE
                        },
                    )
                UIFeaturesSubScreen.QUICK_SETTINGS ->
                    QuickSettingsContent(modifier = Modifier.padding(innerPadding))
                UIFeaturesSubScreen.VOLUME_PANEL ->
                    VolumePanelContent(modifier = Modifier.padding(innerPadding))
                UIFeaturesSubScreen.STATUS_BAR ->
                    StatusBarContent(modifier = Modifier.padding(innerPadding))
                UIFeaturesSubScreen.DYNAMIC_BAR ->
                    DynamicBarMainContent(
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToGuide = { currentScreen = UIFeaturesSubScreen.DYNAMIC_BAR_GUIDE },
                    )
                UIFeaturesSubScreen.AX_BAR ->
                    AxBarContent(
                        modifier = Modifier.padding(innerPadding),
                        onBackClick = handleBack,
                    )
                UIFeaturesSubScreen.DYNAMIC_BAR_GUIDE ->
                    DynamicBarGuideContent(modifier = Modifier.padding(innerPadding))
                UIFeaturesSubScreen.SCROLL_BOUNCE ->
                    ScrollBounceContent(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
private fun UIFeaturesMainContent(
    modifier: Modifier = Modifier,
    onNavigateToQuickSettings: () -> Unit,
    onNavigateToVolumePanel: () -> Unit,
    onNavigateToStatusBar: () -> Unit,
    onNavigateToDynamicBar: () -> Unit,
    onNavigateToAxBar: () -> Unit,
    onNavigateToScrollBounce: () -> Unit,
) {
    Column(
        modifier =
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        FeatureCard(
            title = stringResource(R.string.quick_settings),
            subtitle = stringResource(R.string.quick_settings_description),
            icon = Icons.Filled.Tune,
            onClick = onNavigateToQuickSettings,
            illustrationColor = MaterialTheme.colorScheme.primaryContainer,
            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            title = stringResource(R.string.volume_panel),
            subtitle = stringResource(R.string.volume_panel_description),
            icon = Icons.Filled.VolumeUp,
            onClick = onNavigateToVolumePanel,
            illustrationColor = MaterialTheme.colorScheme.primaryContainer,
            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            FeatureCard(
                title = stringResource(R.string.status_bar),
                subtitle = stringResource(R.string.status_bar_description),
                icon = Icons.Filled.SignalCellularAlt,
                onClick = onNavigateToStatusBar,
                illustrationColor = MaterialTheme.colorScheme.secondaryContainer,
                iconTint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.weight(1f),
            )
            FeatureCard(
                title = stringResource(R.string.dynamic_bar),
                subtitle = stringResource(R.string.dynamic_bar_summary),
                icon = Icons.Filled.DynamicFeed,
                onClick = onNavigateToDynamicBar,
                illustrationColor = MaterialTheme.colorScheme.tertiaryContainer,
                iconTint = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            title = stringResource(R.string.axbar_title),
            subtitle = stringResource(R.string.axbar_summary),
            icon = Icons.Filled.Tune,
            onClick = onNavigateToAxBar,
            illustrationColor = MaterialTheme.colorScheme.primaryContainer,
            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            title = stringResource(R.string.scroll_bounce),
            subtitle = stringResource(R.string.scroll_bounce_description),
            icon = Icons.Filled.SwipeVertical,
            onClick = onNavigateToScrollBounce,
            illustrationColor = MaterialTheme.colorScheme.primaryContainer,
            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun VolumePanelContent(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val style by rememberSettingString("compose_volume_style", SettingsType.SYSTEM, "0")
    Column(
        modifier =
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        PreferenceGroup(title = stringResource(R.string.volume_panel_style)) {
            item {
                ListPreference(
                    title = stringResource(R.string.volume_panel_style),
                    summary = stringResource(R.string.volume_panel_style_summary),
                    options =
                        listOf(
                            "0" to stringResource(R.string.volume_panel_style_axion),
                            "2" to stringResource(R.string.volume_panel_style_motorola),
                        ),
                    value = style,
                    onValueChange = { value ->
                        Settings.System.putInt(
                            context.contentResolver,
                            "compose_volume_style",
                            value.toInt(),
                        )
                    },
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun mediaPlayerStyleOptions(
    includeAxion: Boolean,
    notification: Boolean = false,
): List<Pair<String, String>> = buildList {
    if (notification) {
        add("1" to stringResource(R.string.media_style_one_ui))
        add("2" to stringResource(R.string.media_style_album_cover))
        add("3" to stringResource(R.string.media_style_artwork))
        if (includeAxion) add("4" to stringResource(R.string.media_style_axion))
    } else {
        add("0" to stringResource(R.string.media_style_artwork))
        add("1" to stringResource(R.string.media_style_album_cover))
        add("2" to stringResource(R.string.media_style_one_ui))
        if (includeAxion) add("3" to stringResource(R.string.media_style_axion))
    }
}

@Composable
fun QuickSettingsContent(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val panelStyle by rememberSettingString("ax_qs_panel_style", SettingsType.SECURE, "0")
    Column(
        modifier =
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        PreferenceGroup(title = stringResource(R.string.qs_panel_style)) {
            item {
                ListPreference(
                    title = stringResource(R.string.qs_panel_style),
                    summary = stringResource(R.string.qs_panel_style_summary),
                    options =
                        listOf(
                            "0" to stringResource(R.string.qs_panel_style_modular),
                            "1" to stringResource(R.string.qs_panel_style_stock),
                        ),
                    value = panelStyle,
                    onValueChange = { value ->
                        if (value != panelStyle) {
                            Settings.Secure.putInt(
                                context.contentResolver,
                                "ax_qs_panel_style",
                                value.toInt(),
                            )
                        }
                    },
                )
            }
            if (panelStyle == "1") {
                item {
                    SecureListPreference(
                        key = "ax_qs_panel_mode",
                        title = stringResource(R.string.qs_panel_layout),
                        summary = stringResource(R.string.qs_panel_layout_summary),
                        options =
                            listOf(
                                "0" to stringResource(R.string.qs_panel_together),
                                "1" to stringResource(R.string.qs_panel_split),
                            ),
                        defaultValue = "0",
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (panelStyle == "0") {
            PreferenceGroup(title = stringResource(R.string.qs_media_player)) {
                item {
                    SecureListPreference(
                        key = "ax_qs_media_style",
                        title = stringResource(R.string.qs_media_style),
                        summary = stringResource(R.string.media_player_style_summary),
                        options = mediaPlayerStyleOptions(includeAxion = true),
                        defaultValue = "3",
                    )
                }
                item {
                    SecureListPreference(
                        key = "ax_qs_media_wide_style",
                        title = stringResource(R.string.qs_media_wide_style),
                        summary = stringResource(R.string.media_player_style_summary),
                        options = mediaPlayerStyleOptions(includeAxion = true),
                        defaultValue = "3",
                    )
                }
                item {
                    SecureListPreference(
                        key = "ax_qs_show_notification_media",
                        title = stringResource(R.string.qs_notification_media_style),
                        summary = stringResource(R.string.media_player_style_summary),
                        options =
                            listOf("0" to stringResource(R.string.media_style_none)) +
                                mediaPlayerStyleOptions(includeAxion = true, notification = true),
                        defaultValue = "4",
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        if (panelStyle == "1") {
            PreferenceGroup(title = stringResource(R.string.brightness_slider)) {
                item {
                    SecureListPreference(
                        key = "qs_show_brightness_slider",
                        title = stringResource(R.string.brightness_slider),
                        summary = stringResource(R.string.brightness_slider_summary),
                        options =
                            listOf(
                                "0" to stringResource(R.string.brightness_hidden),
                                "1" to stringResource(R.string.brightness_show_expanded),
                                "2" to stringResource(R.string.brightness_always_visible),
                            ),
                        defaultValue = "1",
                    )
                }
                item {
                    SecureListPreference(
                        key = "qs_brightness_slider_position",
                        title = stringResource(R.string.brightness_slider_position),
                        summary = stringResource(R.string.brightness_slider_position_summary),
                        options =
                            listOf(
                                "1" to stringResource(R.string.position_bottom),
                                "0" to stringResource(R.string.position_top),
                            ),
                        defaultValue = "0",
                    )
                }
            }

            PreferenceGroup(title = stringResource(R.string.volume_slider)) {
                item {
                    SecureListPreference(
                        key = "ax_stock_qs_volume_slider_enabled",
                        title = stringResource(R.string.volume_slider),
                        summary = stringResource(R.string.volume_slider_summary),
                        options =
                            listOf(
                                "0" to stringResource(R.string.brightness_hidden),
                                "1" to stringResource(R.string.brightness_show_expanded),
                                "2" to stringResource(R.string.brightness_always_visible),
                            ),
                        defaultValue = "1",
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        PreferenceGroup(title = stringResource(R.string.blur)) {
            item {
                SystemSettingSwitch(
                    settingKey = "qs_blur_enabled",
                    title = stringResource(R.string.qs_blur),
                    summary = stringResource(R.string.qs_blur_summary),
                    defaultValue = true,
                    icon = Icons.Default.BlurOn,
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun StatusBarContent(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier =
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        PreferenceGroup(title = stringResource(R.string.status_bar_icons)) {
            item {
                ClickablePreference(
                    title = stringResource(R.string.status_bar_tuner),
                    summary = stringResource(R.string.status_bar_tuner_summary),
                    icon = Icons.Default.Tune,
                    showExternalIcon = true,
                    onClick = {
                        val intent =
                            Intent("com.android.settings.action.STATUS_BAR_TUNER").apply {
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK
                            }
                        context.startActivity(intent)
                    },
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}
