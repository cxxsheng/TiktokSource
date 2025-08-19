package com.ss.android.ugc.aweme.smartslice;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("network_smart_slice_model")
/* loaded from: classes11.dex */
public final class NetworkSmartSliceConfiguration {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(845));

    public static boolean LIZ() {
        SmartService smartService = (SmartService) LIZ.getValue();
        if (smartService != null) {
            if (smartService.LJI()) {
                return true;
            }
            smartService.LJIIIZ();
            return smartService.LJI();
        }
        return false;
    }

    public static SmartSliceModel LIZIZ() {
        try {
            return (SmartSliceModel) SettingsManager.getInstance().getValueSafely("network_smart_slice_model", SmartSliceModel.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sma91.net69", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
