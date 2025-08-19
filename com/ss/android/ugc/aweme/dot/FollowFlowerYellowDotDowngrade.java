package com.ss.android.ugc.aweme.dot;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

/* loaded from: classes37.dex */
public final class FollowFlowerYellowDotDowngrade {
    public static final FollowFlowerYellowDotDowngrade LIZ = new FollowFlowerYellowDotDowngrade();
    public static final Keva LIZIZ = Keva.getRepo("follow_feed_cache");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(215));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(216));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(214));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(213));
    public static int LJI;
    public static int LJII;
    public static Long LJIIIIZZ;
    public static boolean LJIIIZ;

    @JvmStatic
    public static final void LIZIZ() {
        LJIIIZ = false;
        CrashlyticsWrapper.log("YellowDotDowngrade", "当前黄点降级已退出");
    }

    @JvmStatic
    public static final void LIZLLL() {
        if (LIZJ()) {
            LJIIIZ = false;
        }
        LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
    }

    @JvmStatic
    public static final boolean LIZJ() {
        long millis = TimeUnit.MINUTES.toMillis(((Number) LJ.getValue()).intValue());
        Long l = LJIIIIZZ;
        if (l == null) {
            return true;
        }
        if (System.currentTimeMillis() - l.longValue() >= millis) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        if (LJIIIZ && ((Boolean) LJFF.getValue()).booleanValue() && !LIZJ()) {
            CrashlyticsWrapper.log("YellowDotDowngrade", "请求已拦截");
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ() {
        boolean z;
        Lazy lazy = LIZJ;
        if ((((Number) lazy.getValue()).intValue() < 0 || LJI > ((Number) lazy.getValue()).intValue()) && LJII > ((Number) LIZLLL.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ = z;
        LJI = 0;
        LJII = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前黄点已降级: ");
        sb.append(LJIIIZ);
        CrashlyticsWrapper.log("YellowDotDowngrade", StringBuilderCache.release(sb));
    }
}
