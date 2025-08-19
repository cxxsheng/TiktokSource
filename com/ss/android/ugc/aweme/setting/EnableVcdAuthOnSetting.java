package com.ss.android.ugc.aweme.setting;

import X.C400101aG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.VcdService;
import kotlin.jvm.JvmStatic;

@SettingsKey("vcd_auth_setting_entrance_type")
/* loaded from: classes13.dex */
public final class EnableVcdAuthOnSetting {

    @Group(isDefault = true, value = "Value")
    public static final int ENABLED_ON_SPRING_FESTIVAL = 1;
    public static final EnableVcdAuthOnSetting INSTANCE = new EnableVcdAuthOnSetting();

    @JvmStatic
    public static final boolean isEnabled() {
        try {
            ((VcdService) AccountProxyService.vcdService()).getClass();
            if (C400101aG.LIZIZ()) {
                int intValue = SettingsManager.getInstance().getIntValue("vcd_auth_setting_entrance_type", 1);
                if (intValue != 0 && intValue != 1 && intValue == 2) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ena8", "isena2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
