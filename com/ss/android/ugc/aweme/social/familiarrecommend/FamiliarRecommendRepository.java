package com.ss.android.ugc.aweme.social.familiarrecommend;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class FamiliarRecommendRepository {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(330));

    public static Object LIZ(int i, String str, long j, Continuation continuation) {
        return ((FamiliarRecommendTabApi) LIZ.getValue()).queryList(1073741824, str, j, i, 1, continuation);
    }
}
