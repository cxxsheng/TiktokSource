package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey(preciseExperiment = true, value = "network_recover_opt")
/* loaded from: classes36.dex */
public final class NetRecoverOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(311));

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void LIZIZ(boolean z) {
        Keva.getRepo("net_recover_opt_repo").storeBoolean("net_recover_key", z);
    }
}
