package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C974760bMd;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_c2_lynx_preload_config")
/* loaded from: classes17.dex */
public final class NearbyC2LynxPreloadExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(294));

    public static C974760bMd LIZ() {
        return (C974760bMd) LIZ.getValue();
    }

    public static boolean LIZIZ() {
        C974760bMd c974760bMdLIZ = LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LJJIFFI() == 1) {
            return true;
        }
        return false;
    }
}
