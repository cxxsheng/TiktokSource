package com.ss.android.ugc.aweme.feed.api;

import X.C960470aza;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupApi;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger$exexcuteApiCall$1", f = "AwemeStatsGroupMananger.kt", i = {0, 1}, l = {113, 115, 119}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes19.dex */
public final class AwemeStatsGroupMananger$exexcuteApiCall$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends AwemeStatsResponse>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AwemeStatsGroupMananger$exexcuteApiCall$1(Continuation<? super AwemeStatsGroupMananger$exexcuteApiCall$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AwemeStatsGroupMananger$exexcuteApiCall$1 awemeStatsGroupMananger$exexcuteApiCall$1 = new AwemeStatsGroupMananger$exexcuteApiCall$1(continuation);
        awemeStatsGroupMananger$exexcuteApiCall$1.L$0 = obj;
        return awemeStatsGroupMananger$exexcuteApiCall$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Result<? extends AwemeStatsResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objCommitAwemeStats = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(objCommitAwemeStats);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(objCommitAwemeStats);
        } else {
            ResultKt.throwOnFailure(objCommitAwemeStats);
            flowCollector = (FlowCollector) this.L$0;
            HashMap map = new HashMap();
            String json = Json.INSTANCE.toJson(AwemeStatsGroupMananger.LIZ);
            if (json == null) {
                json = "";
            }
            map.put("batch_stats", json);
            C960470aza c960470aza = AwemeStatsGroupMananger.LJI;
            map.put("batch_time", String.valueOf(c960470aza.LIZIZ - c960470aza.LIZ));
            map.put("target_batch_time", AwemeStatsGroupMananger.LJIIIIZZ.getValue());
            map.put("target_batch_count", AwemeStatsGroupMananger.LJIIIZ.getValue());
            map.put("batch_item_ids", CollectionsKt___CollectionsKt.joinToString$default(AwemeStatsGroupMananger.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            if (AwemeStatsGroupMananger.LIZLLL != null) {
                AwemeStatsGroupApi.LIZ.getClass();
                AwemeStatsGroupApi value = AwemeStatsGroupApi.Companion.LIZIZ.getValue();
                String str = AwemeStatsGroupMananger.LIZLLL;
                Intrinsics.checkNotNull(str);
                this.L$0 = flowCollector;
                this.label = 1;
                objCommitAwemeStats = value.commitAwemeStats(str, map, this);
                if (objCommitAwemeStats == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                AwemeStatsGroupApi.LIZ.getClass();
                AwemeStatsGroupApi value2 = AwemeStatsGroupApi.Companion.LIZIZ.getValue();
                this.L$0 = flowCollector;
                this.label = 2;
                objCommitAwemeStats = value2.commitAwemeStats(map, this);
                if (objCommitAwemeStats == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        ((ArrayList) AwemeStatsGroupMananger.LIZ).clear();
        Result.m1866constructorimpl(objCommitAwemeStats);
        Result resultM1865boximpl = Result.m1865boximpl(objCommitAwemeStats);
        this.L$0 = null;
        this.label = 3;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
