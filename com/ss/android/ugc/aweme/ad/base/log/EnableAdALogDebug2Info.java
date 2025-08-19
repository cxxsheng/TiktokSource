package com.ss.android.ugc.aweme.ad.base.log;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_ad_alog_debug_to_info")
/* loaded from: classes21.dex */
public final class EnableAdALogDebug2Info {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(402));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(401));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("enable_ad_alog_debug_to_info", ABManager.getInstance().getBooleanValue(true, "enable_ad_alog_debug_to_info", 31744, false));
    }
}
