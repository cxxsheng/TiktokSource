package com.ss.android.ugc.aweme.commercialize.coupon;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_live_ad_get_coupon_after_clicking")
/* loaded from: classes.dex */
public final class LiveAdGetCouponAfterClickingAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveAdGetCouponAfterClickingAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.coupon.LiveAdGetCouponAfterClickingAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_live_ad_get_coupon_after_clicking", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cou.LiveAdGetCouponAfterClickingAB$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
