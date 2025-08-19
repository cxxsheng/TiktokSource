package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.libra;

import X.C0UUT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_draw_coupon_config")
/* loaded from: classes13.dex */
public final class NearbyDrawCouponConfig {

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final C0UUT LIZ;
    public static final Lazy LIZIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C0UUT(bool, bool);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(386));
    }

    public static boolean LIZ() {
        return Intrinsics.areEqual(((C0UUT) LIZIZ.getValue()).LIZ(), Boolean.TRUE);
    }
}
