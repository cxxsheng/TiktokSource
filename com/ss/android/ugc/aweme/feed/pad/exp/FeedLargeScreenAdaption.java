package com.ss.android.ugc.aweme.feed.pad.exp;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class FeedLargeScreenAdaption {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(581));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(582));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(583));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((FeedLargeScreenAdaption$rightEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption$rightEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (((Number) FeedLargeScreenAdaption.LIZJ.getValue()).intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(370));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(369));

    public static final boolean LIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static final boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}
