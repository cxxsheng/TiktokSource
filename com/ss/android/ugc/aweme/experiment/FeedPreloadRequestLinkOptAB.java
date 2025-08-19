package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_preload_request_link_opt")
/* loaded from: classes13.dex */
public final class FeedPreloadRequestLinkOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(484));
    public static Function0<Boolean> LIZIZ;

    public static void LIZIZ() {
        Keva.getRepo("feed_preload_request_link_opt").storeInt("config", ABManager.getInstance().getIntValue(true, "feed_preload_request_link_opt", 31744, 0));
    }

    @JvmStatic
    public static final boolean LIZ(int i) {
        Lazy lazy = LIZ;
        boolean z = false;
        if ((((Number) lazy.getValue()).intValue() & i) == i) {
            if (i != 1 || (((Number) lazy.getValue()).intValue() & 2) != 2) {
                return true;
            }
            Function0<Boolean> function0 = LIZIZ;
            if (function0 != null && function0.invoke().booleanValue()) {
                z = true;
            }
            return !z;
        }
        return false;
    }
}
