package com.ss.android.ugc.aweme.network.experiment;

import X.C20214213wP;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("network_enlarge_thread_size")
/* loaded from: classes36.dex */
public final class NetworkThreadPoolExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(680));

    @Group(isDefault = true, value = "disable")
    public static final C20214213wP LIZIZ = new C20214213wP(0, 0);

    public static C20214213wP LIZ() {
        Lazy lazy = LIZ;
        return new C20214213wP(((Keva) lazy.getValue()).getInt("api", 0), ((Keva) lazy.getValue()).getInt("download", 0));
    }

    public static void LIZIZ() {
        C20214213wP c20214213wP = (C20214213wP) ABManager.getInstance().getValueSafely(true, "network_enlarge_thread_size", 31744, C20214213wP.class, LIZIZ);
        if (c20214213wP != null) {
            Lazy lazy = LIZ;
            ((Keva) lazy.getValue()).storeInt("api", c20214213wP.LIZ());
            ((Keva) lazy.getValue()).storeInt("download", c20214213wP.LIZIZ());
        }
    }
}
