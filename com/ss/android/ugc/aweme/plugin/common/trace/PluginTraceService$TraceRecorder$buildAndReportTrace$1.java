package com.ss.android.ugc.aweme.plugin.common.trace;

import X.AbstractC2319011FjE;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService$TraceRecorder$buildAndReportTrace$1", f = "PluginTraceService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PluginTraceService$TraceRecorder$buildAndReportTrace$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $cost;
    public final /* synthetic */ AbstractC2319011FjE $state;
    public final /* synthetic */ long $totalCost;
    public int label;
    public final /* synthetic */ PluginTraceService.TraceRecorder<AbstractC2319011FjE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginTraceService$TraceRecorder$buildAndReportTrace$1(PluginTraceService.TraceRecorder<AbstractC2319011FjE> traceRecorder, AbstractC2319011FjE abstractC2319011FjE, long j, long j2, Continuation<? super PluginTraceService$TraceRecorder$buildAndReportTrace$1> continuation) {
        super(2, continuation);
        this.this$0 = traceRecorder;
        this.$state = abstractC2319011FjE;
        this.$cost = j;
        this.$totalCost = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginTraceService$TraceRecorder$buildAndReportTrace$1(this.this$0, this.$state, this.$cost, this.$totalCost, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObjectLIZLLL = this.this$0.LIZLLL(this.$state, this.$cost, this.$totalCost);
            if (jSONObjectLIZLLL != null) {
                PluginTraceService.TraceRecorder<AbstractC2319011FjE> traceRecorder = this.this$0;
                traceRecorder.LJ(traceRecorder.LIZ.LIZIZ, jSONObjectLIZLLL);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
