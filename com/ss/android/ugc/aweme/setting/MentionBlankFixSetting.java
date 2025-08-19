package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("mention_blank_fix")
/* loaded from: classes.dex */
public final class MentionBlankFixSetting {

    @Group(isDefault = true, value = "开启")
    public static final int ENABLE = 1;
    public static final MentionBlankFixSetting INSTANCE = new MentionBlankFixSetting();
    public static final int value = SettingsManager.getInstance().getIntValue("mention_blank_fix", 1);

    @JvmStatic
    public static final boolean isOpen() {
        if (value == 1) {
            return true;
        }
        return false;
    }
}
