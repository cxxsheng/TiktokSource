package com.ss.android.ugc.aweme.ad.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_long_press_speed_control")
/* loaded from: classes.dex */
public final class AdLongPressSpeedControlExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdLongPressSpeedControlExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.ab.AdLongPressSpeedControlExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "ad_long_press_speed_control", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ab.AdLongPressSpeedControlExp$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = AdLongPressSpeedControlExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
