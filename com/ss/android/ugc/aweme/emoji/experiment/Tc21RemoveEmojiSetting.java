package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("remove_tc21_emoji_setting")
/* loaded from: classes.dex */
public final class Tc21RemoveEmojiSetting {
    public static final int LIZ;

    @JvmStatic
    public static final boolean isOpen() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }

    static {
        new Tc21RemoveEmojiSetting();
        LIZ = SettingsManager.getInstance().getIntValue("remove_tc21_emoji_setting", 1);
    }
}
