package com.ss.android.ugc.aweme.privacy.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("privacy_user_select_list_opt_downgrade")
/* loaded from: classes11.dex */
public final class PrivacyUserSelectListOptDowngrade {
    public static final boolean LIZ;

    @JvmStatic
    public static final boolean isDowngrade() {
        return LIZ;
    }

    static {
        new PrivacyUserSelectListOptDowngrade();
        LIZ = SettingsManager.getInstance().getBooleanValue("privacy_user_select_list_opt_downgrade", false);
    }
}
