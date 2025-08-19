package com.ss.android.ugc.incentive_social.goldlike;

import X.C1114080ezL;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class GoldLikeStorageUtils {
    public static Integer LIZ;
    public static Integer LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(564));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(565));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(566));

    public static Keva LIZIZ() {
        return (Keva) LIZJ.getValue();
    }

    public static long LIZJ() {
        long jLIZ = C1114080ezL.LIZ() / 1000;
        return jLIZ - ((28800 + jLIZ) % 86400);
    }

    public static boolean LIZLLL() {
        if (LIZIZ == null) {
            LIZIZ = Integer.valueOf(LIZIZ().getInt("show_days_without_click", 0));
        }
        Integer num = LIZIZ;
        if (num == null || num.intValue() < ((Number) LIZLLL.getValue()).intValue()) {
            return false;
        }
        return true;
    }

    public static int LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_times_per_day_");
        sb.append(LIZJ());
        String strRelease = StringBuilderCache.release(sb);
        if (LIZ == null) {
            LIZ = Integer.valueOf(LIZIZ().getInt(strRelease, 0));
        }
        if (z) {
            LIZ = Integer.valueOf(LIZIZ().getInt(strRelease, 0));
        }
        Integer num = LIZ;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
