package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("studio_live_sticker_maxdaycount")
/* loaded from: classes.dex */
public final class LiveNoticeSettings {
    public static final LiveNoticeSettings INSTANCE = new LiveNoticeSettings();

    @Group(isDefault = true)
    public static final int DEFAULT = 14;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final int get() {
        return SettingsManager.getInstance().getIntValue("studio_live_sticker_maxdaycount", 14);
    }
}
