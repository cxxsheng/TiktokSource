package com.ss.android.ugc.aweme.detail.FreeFlowToast.experiment;

import X.C1G1K;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class FreeFlowToastConfig {
    public static final Lazy<Gson> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(303));
    public static final Lazy<List<Long>> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(302));
    public static final Lazy<List<Long>> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(304));
    public static final Lazy<List<Long>> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(306));
    public static final Lazy<List<Long>> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(305));

    @SerializedName("freeFlowToast")
    public final C1G1K LIZ;

    @SerializedName("networkChangeFreeFlowToast")
    public final C1G1K LIZIZ;

    @SerializedName("warnNonFreeFlowToast")
    public final C1G1K LIZJ;

    @SerializedName("orderFreeFlowToast")
    public final C1G1K LIZLLL;

    public final C1G1K LIZ() {
        return this.LIZ;
    }

    public final C1G1K LIZIZ() {
        return this.LIZIZ;
    }

    public final C1G1K LIZJ() {
        return this.LIZLLL;
    }

    public final C1G1K LIZLLL() {
        return this.LIZJ;
    }
}
