package com.ss.android.ugc.aweme.teen.creation.api;

import X.C1314180kC5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_creation_config")
/* loaded from: classes22.dex */
public final class TeenCreationSettings {
    public static final TeenCreationSettings INSTANCE = new TeenCreationSettings();

    @Group
    public static final C1314180kC5 LIZ = new C1314180kC5(false, 60000, 1000, 3, "6781876", "6781877", "6781716", "6781717", "2616079", "2616080", "2616097", "2616098", true);

    public final boolean showInfoSticker() {
        return LIZ().LIZIZ();
    }

    public final boolean isCreationEnable() {
        if (LIZ().LIZ() && TeenServiceProxy.INSTANCE.getMultiAppAdapter().isCreationEnable()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final C1314180kC5 LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1314180kC5 c1314180kC5 = LIZ;
            C1314180kC5 c1314180kC52 = (C1314180kC5) settingsManager.getValueSafely("teen_creation_config", C1314180kC5.class, c1314180kC5);
            if (c1314180kC52 != null) {
                return c1314180kC52;
            }
            return c1314180kC5;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.cre2.api.tee87", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
