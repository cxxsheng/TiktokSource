package com.ss.android.ugc.aweme.payment.request;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes2.dex */
public final class PlayletGoldTaskRequest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(339));

    public static Flow LIZIZ(int i, String str, String str2) {
        return FlowKt.m3542catch(FlowKt.flow(new PlayletGoldTaskRequest$getGoldTaskRequest$2(str, str2, i, null)), new PlayletGoldTaskRequest$getGoldTaskRequest$3(null));
    }

    public static Flow LIZ(String str, int i, String str2, String str3, Integer num) {
        return FlowKt.m3542catch(FlowKt.flow(new PlayletGoldTaskRequest$doTaskDoneRequest$2(str, str2, str3, i, num, null)), new PlayletGoldTaskRequest$doTaskDoneRequest$3(null));
    }
}
