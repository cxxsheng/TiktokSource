package com.ss.android.ugc.aweme.main.manager;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_landing_log_switch")
/* loaded from: classes9.dex */
public final class FamiliarLandingLogSwitch {
    public static final FamiliarLandingLogSwitch INSTANCE = new FamiliarLandingLogSwitch();

    public final boolean isEnable() {
        if (SettingsManager.getInstance().getBooleanValue("familiar_landing_log_switch", true)) {
            return true;
        }
        return false;
    }
}
