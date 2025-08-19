package com.ss.android.ugc.aweme.ad.base.log;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_ad_alog_queue_opt")
/* loaded from: classes21.dex */
public final class EnableAdALogQueueOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(404));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(403));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("enable_ad_alog_queue_opt", ABManager.getInstance().getBooleanValue(true, "enable_ad_alog_queue_opt", 31744, false));
    }
}
