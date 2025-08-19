package com.ss.android.ugc.aweme.ad.base.log;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_ad_alog_thread_disable")
/* loaded from: classes21.dex */
public final class EnableAdALogThreadDisable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(406));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(405));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("enable_ad_alog_thread_disable", ABManager.getInstance().getBooleanValue(true, "enable_ad_alog_thread_disable", 31744, false));
    }
}
