package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("setting_search_middle_page_device_score_config")
/* loaded from: classes.dex */
public final class SearchDeviceScoreSettings {
    public static final SearchDeviceScoreSettings INSTANCE = new SearchDeviceScoreSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final String DEFAULT = "6.5";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final String getDeviceScore() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String str = DEFAULT;
            String str2 = (String) settingsManager.getValueSafely("setting_search_middle_page_device_score_config", String.class, str);
            if (str2 != null) {
                return str2;
            }
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.SearchDeviceScoreSettings", "getDeviceScore", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
