package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("search_lynx_video_btm_enable_settings")
/* loaded from: classes.dex */
public final class SearchLynxVideoBtmEnableSettings {
    static {
        new SearchLynxVideoBtmEnableSettings();
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (SettingsManager.getInstance().getIntValue("search_lynx_video_btm_enable_settings", 1) == 1) {
            return true;
        }
        return false;
    }
}
