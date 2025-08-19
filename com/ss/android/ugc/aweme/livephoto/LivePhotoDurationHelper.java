package com.ss.android.ugc.aweme.livephoto;

import X.C1339120kqJ;
import X.C1G59;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class LivePhotoDurationHelper {
    public Integer LIZ;
    public long LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;

    public LivePhotoDurationHelper() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(241));
        this.LIZJ = lazy;
        this.LIZLLL = ((Keva) lazy.getValue()).getInt("key_duration_diff_count", 0);
        this.LJ = ((Keva) lazy.getValue()).getInt("key_duration_diff", 150);
    }

    public final void LIZ(Integer num) {
        this.LIZ = num;
        this.LIZIZ = System.currentTimeMillis();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordStartAnim animDuration: ");
        sb.append(num);
        C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb));
    }
}
