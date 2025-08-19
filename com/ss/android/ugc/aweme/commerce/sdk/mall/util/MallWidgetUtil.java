package com.ss.android.ugc.aweme.commerce.sdk.mall.util;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes45.dex */
public final class MallWidgetUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(237));

    public static void LIZ(long j, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZ.getValue(), null, null, new MallWidgetUtil$runPost$1(j, block, null), 3, null);
    }
}
