package com.ss.android.ugc.aweme.teen.homepage.api.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_eye_protect_remind_interval")
/* loaded from: classes.dex */
public final class TeenEyeRemindInterval {
    static {
        new TeenEyeRemindInterval();
    }

    @JvmStatic
    public static final long getValue() {
        return SettingsManager.getInstance().getLongValue("teen_eye_protect_remind_interval", 1200000L);
    }
}
