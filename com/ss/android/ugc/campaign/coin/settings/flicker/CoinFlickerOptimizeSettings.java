package com.ss.android.ugc.campaign.coin.settings.flicker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("dy_pendant_show_flicker_opt")
/* loaded from: classes.dex */
public final class CoinFlickerOptimizeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CoinFlickerOptimizeSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.campaign.coin.settings.flicker.CoinFlickerOptimizeSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1;
            try {
                intValue = SettingsManager.getInstance().getIntValue("dy_pendant_show_flicker_opt", 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.set1.flicker.CoinFlickerOptimizeSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
