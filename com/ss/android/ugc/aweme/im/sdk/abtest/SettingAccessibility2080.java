package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("accessibility_2080_setting")
/* loaded from: classes.dex */
public final class SettingAccessibility2080 {
    static {
        new SettingAccessibility2080();
    }

    @JvmStatic
    public static final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("accessibility_2080_setting", true);
    }
}
