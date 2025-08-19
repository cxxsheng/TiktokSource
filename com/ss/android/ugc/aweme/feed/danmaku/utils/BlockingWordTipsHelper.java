package com.ss.android.ugc.aweme.feed.danmaku.utils;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BlockingWordTipsHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(359));

    public static Keva LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }
}
