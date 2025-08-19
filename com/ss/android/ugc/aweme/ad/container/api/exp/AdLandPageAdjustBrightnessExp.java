package com.ss.android.ugc.aweme.ad.container.api.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_ad_land_page_adjust_brightness")
/* loaded from: classes.dex */
public final class AdLandPageAdjustBrightnessExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdLandPageAdjustBrightnessExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.container.api.exp.AdLandPageAdjustBrightnessExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_ad_land_page_adjust_brightness", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.api.exp1.AdLandPageAdjustBrightnessExp$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
