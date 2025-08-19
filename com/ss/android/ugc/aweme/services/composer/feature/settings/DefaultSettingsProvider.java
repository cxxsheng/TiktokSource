package com.ss.android.ugc.aweme.services.composer.feature.settings;

import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;

/* loaded from: classes47.dex */
public interface DefaultSettingsProvider {
    <T extends ISettingsItem<?, ?>> T getSettingItem(CameraSettingsKey cameraSettingsKey);
}
