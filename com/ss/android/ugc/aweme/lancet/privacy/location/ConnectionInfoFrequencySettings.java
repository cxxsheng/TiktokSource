package com.ss.android.ugc.aweme.lancet.privacy.location;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("connectionInfo_frequency")
/* loaded from: classes14.dex */
public final class ConnectionInfoFrequencySettings {
    public static final ConnectionInfoFrequencySettings INSTANCE = new ConnectionInfoFrequencySettings();

    @Group(isDefault = true, value = "default")
    public static final LocationSensitiveConfig DEFAULT_SETTING_DATA = new LocationSensitiveConfig(false, 0, false, false);

    public final LocationSensitiveConfig getDEFAULT_SETTING_DATA() {
        return DEFAULT_SETTING_DATA;
    }

    @JvmStatic
    public static final long duration() {
        LocationSensitiveConfig locationSensitiveConfig = (LocationSensitiveConfig) SettingsManager.getInstance().getValueSafely("connectionInfo_frequency", LocationSensitiveConfig.class, DEFAULT_SETTING_DATA);
        if (locationSensitiveConfig != null) {
            return locationSensitiveConfig.getValidationDuration();
        }
        return 0L;
    }

    @JvmStatic
    public static final boolean enable() {
        LocationSensitiveConfig locationSensitiveConfig = (LocationSensitiveConfig) SettingsManager.getInstance().getValueSafely("connectionInfo_frequency", LocationSensitiveConfig.class, DEFAULT_SETTING_DATA);
        if (locationSensitiveConfig != null) {
            return locationSensitiveConfig.getEnable();
        }
        return false;
    }

    @JvmStatic
    public static final boolean enableNetworkState() {
        LocationSensitiveConfig locationSensitiveConfig = (LocationSensitiveConfig) SettingsManager.getInstance().getValueSafely("connectionInfo_frequency", LocationSensitiveConfig.class, DEFAULT_SETTING_DATA);
        if (locationSensitiveConfig != null) {
            return locationSensitiveConfig.getEnableNetworkState();
        }
        return false;
    }

    @JvmStatic
    public static final boolean enableRssi() {
        LocationSensitiveConfig locationSensitiveConfig = (LocationSensitiveConfig) SettingsManager.getInstance().getValueSafely("connectionInfo_frequency", LocationSensitiveConfig.class, DEFAULT_SETTING_DATA);
        if (locationSensitiveConfig != null) {
            return locationSensitiveConfig.getEnableRssi();
        }
        return false;
    }
}
