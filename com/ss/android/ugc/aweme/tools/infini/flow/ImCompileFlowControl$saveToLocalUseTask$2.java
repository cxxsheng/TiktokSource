package com.ss.android.ugc.aweme.tools.infini.flow;

import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$2", f = "ImCompileFlowControl.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ImCompileFlowControl$saveToLocalUseTask$2 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public ImCompileFlowControl$saveToLocalUseTask$2(Continuation<? super ImCompileFlowControl$saveToLocalUseTask$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        ImCompileFlowControl$saveToLocalUseTask$2 imCompileFlowControl$saveToLocalUseTask$2 = new ImCompileFlowControl$saveToLocalUseTask$2(continuation);
        imCompileFlowControl$saveToLocalUseTask$2.L$0 = flowCollector;
        imCompileFlowControl$saveToLocalUseTask$2.L$1 = th;
        return imCompileFlowControl$saveToLocalUseTask$2.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            if (this.L$1 != null) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
