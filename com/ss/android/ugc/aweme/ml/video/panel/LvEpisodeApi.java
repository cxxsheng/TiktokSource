package com.ss.android.ugc.aweme.ml.video.panel;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LvEpisodeApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS318S0000000_20.get$arr$(495));

    public static LongVideoPlusApi LIZ() {
        LongVideoPlusApi longVideoPlusApi = (LongVideoPlusApi) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(longVideoPlusApi, "<get-longVideoPlusApi>(...)");
        return longVideoPlusApi;
    }
}
