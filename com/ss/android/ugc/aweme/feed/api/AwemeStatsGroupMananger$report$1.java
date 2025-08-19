package com.ss.android.ugc.aweme.feed.api;

import com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger$report$1", f = "AwemeStatsGroupMananger.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AwemeStatsGroupMananger$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AwemeStatsGroupMananger$report$1(Continuation<? super AwemeStatsGroupMananger$report$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeStatsGroupMananger$report$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (AwemeStatsGroupMananger.LIZIZ()) {
                return Unit.INSTANCE;
            }
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new AwemeStatsGroupMananger$exexcuteApiCall$1(null)), new AwemeStatsGroupMananger$exexcuteApiCall$2(null));
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0egO
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    Integer intOrNull;
                    String imprId;
                    Integer intOrNull2;
                    ((ArrayList) AwemeStatsGroupMananger.LIZ).clear();
                    ((ArrayList) AwemeStatsGroupMananger.LIZIZ).clear();
                    AwemeStatsGroupMananger.LJII = false;
                    Result result = (Result) obj2;
                    int iIntValue = -1;
                    if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                        Object objM1875unboximpl = result.m1875unboximpl();
                        AwemeStatsResponse awemeStatsResponse = new AwemeStatsResponse();
                        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                            objM1875unboximpl = awemeStatsResponse;
                        }
                        LogPbBean logPb = ((AwemeStatsResponse) objM1875unboximpl).getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        } else {
                            imprId = null;
                        }
                        String str = AwemeStatsGroupMananger.LJ;
                        String str2 = AwemeStatsGroupMananger.LJFF;
                        if (str2 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                            iIntValue = intOrNull2.intValue();
                        }
                        C2178271A6s.LJ("aweme_stats", null, imprId, str, iIntValue, null, null, 96);
                    } else {
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(result.m1875unboximpl());
                        String strLIZ = C2178271A6s.LIZ(Result.m1869exceptionOrNullimpl(result.m1875unboximpl()));
                        String strValueOf = String.valueOf(AwemeStatsGroupMananger.LJ);
                        String str3 = AwemeStatsGroupMananger.LJFF;
                        if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                            iIntValue = intOrNull.intValue();
                        }
                        C2178271A6s.LJ("aweme_stats", thM1869exceptionOrNullimpl, strLIZ, strValueOf, iIntValue, null, null, 96);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
