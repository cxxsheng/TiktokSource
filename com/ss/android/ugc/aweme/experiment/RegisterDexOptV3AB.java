package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@ABKey("register_dex_v3")
/* loaded from: classes3.dex */
public final class RegisterDexOptV3AB {
    public static final RegisterDexOptV3AB LIZ = new RegisterDexOptV3AB();
    public static final int LIZIZ = Keva.getRepo("ab_repo_cold_boot").getInt("register_dex_v3", 0);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(194));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(197));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(193));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(196));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(192));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(195));

    public static int LIZ() {
        return ((Number) LJI.getValue()).intValue();
    }

    public static int LIZIZ() {
        return ((Number) LJ.getValue()).intValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBindBigCore=");
        sb.append(((Boolean) LIZJ.getValue()).booleanValue());
        sb.append(" isOnlyMainBindBigCore = ");
        sb.append(((Boolean) LIZLLL.getValue()).booleanValue());
        sb.append(" boostCpuDuration=");
        sb.append(LIZIZ());
        sb.append("  blockGCDuration = ");
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }
}
