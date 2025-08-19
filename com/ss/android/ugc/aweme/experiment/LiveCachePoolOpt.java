package com.ss.android.ugc.aweme.experiment;

import X.C938540aQD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_cache_pool_opt")
/* loaded from: classes16.dex */
public final class LiveCachePoolOpt {

    @Group(isDefault = true, value = "默认配置")
    public static final C938540aQD LIZ;
    public static final Lazy LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ().LIZIZ();
    }

    public static C938540aQD LIZIZ() {
        return (C938540aQD) LIZIZ.getValue();
    }

    static {
        new C938540aQD(true, true, 1, false, true, true, 5, 10, false, 10, true, true, true);
        LIZ = new C938540aQD(false, false, 1, false, false, false, 5, 30, false, 10, false, false, false);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(749));
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (!LIZ() || LIZIZ().LJIIJJI() != 1 || !LIZIZ().LJII() || !CheckLiveStatusByteLinkOpt.LIZ().LJIIIZ()) {
            return false;
        }
        return true;
    }
}
