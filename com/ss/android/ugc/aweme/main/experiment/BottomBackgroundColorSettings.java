package com.ss.android.ugc.aweme.main.experiment;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("screen_in_burn_v6_bottom_background_color_config")
/* loaded from: classes.dex */
public final class BottomBackgroundColorSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.main.experiment.BottomBackgroundColorSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = SettingsManager.getInstance().getIntValue("screen_in_burn_v6_bottom_background_color_config", 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.ex.BottomBackgroundColorSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = BottomBackgroundColorSettings.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static Integer LIZ() {
        String hexString = Integer.toHexString(((Number) LIZ.getValue()).intValue());
        try {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(O.C("#FF", hexString, hexString, hexString)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.ex.bot36", "gcolint3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
