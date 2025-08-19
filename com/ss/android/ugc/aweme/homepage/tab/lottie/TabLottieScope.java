package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C1BUJ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TabLottieScope {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(164));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("TabLottieScope");
        sb.append("]:");
        sb.append(msg);
        c1buj.LIZLLL("Lottie", StringBuilderCache.release(sb));
    }
}
