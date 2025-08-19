package com.ss.android.ugc.aweme.lancet.privacy;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("before_privacy_dialog_hook")
/* loaded from: classes.dex */
public class BeforePrivacyDialogHookSwitch {

    @Group
    public static int ENABLE;

    public static boolean enable() {
        if (SettingsManager.getInstance().getIntValue("before_privacy_dialog_hook", 0) == 0) {
            return false;
        }
        return true;
    }
}
