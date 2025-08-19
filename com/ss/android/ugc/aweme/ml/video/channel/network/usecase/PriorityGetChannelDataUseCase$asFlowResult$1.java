package com.ss.android.ugc.aweme.ml.video.channel.network.usecase;

import X.C09I5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.network.usecase.PriorityGetChannelDataUseCase$asFlowResult$1", f = "GetChannelDataUseCase.kt", i = {0, 0}, l = {81, 71}, m = "invokeSuspend", n = {"$this$flow", "call"}, s = {"L$0", "L$1"})
/* loaded from: classes45.dex */
public final class PriorityGetChannelDataUseCase$asFlowResult$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<Object>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Call<Object> $this_asFlowResult;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriorityGetChannelDataUseCase$asFlowResult$1(Call<Object> call, Continuation<? super PriorityGetChannelDataUseCase$asFlowResult$1> continuation) {
        super(2, continuation);
        this.$this_asFlowResult = call;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PriorityGetChannelDataUseCase$asFlowResult$1 priorityGetChannelDataUseCase$asFlowResult$1 = new PriorityGetChannelDataUseCase$asFlowResult$1(this.$this_asFlowResult, continuation);
        priorityGetChannelDataUseCase$asFlowResult$1.L$0 = obj;
        return priorityGetChannelDataUseCase$asFlowResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I5<Object>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Call<Object> callM624clone;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            if (this.$this_asFlowResult.isExecuted()) {
                callM624clone = this.$this_asFlowResult.m624clone();
                Intrinsics.checkNotNullExpressionValue(callM624clone, "clone(...)");
            } else {
                callM624clone = this.$this_asFlowResult;
            }
            this.L$0 = flowCollector;
            this.L$1 = callM624clone;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            callM624clone.enqueue(new Callback<Object>() { // from class: X.09Eu
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<Object> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    CancellableContinuation<C09I5<Object>> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(t2);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<Object> call, SsResponse<Object> ssResponse) {
                    C09IA c09ia;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                    try {
                        BaseResponse baseResponse = (BaseResponse) ssResponse.body();
                        if (ssResponse.isSuccessful() && baseResponse.status_code == 0) {
                            C09I9 c09i9 = new C09I9(baseResponse);
                            c09i9.LIZJ = ssResponse.headers();
                            c09ia = c09i9;
                        } else {
                            C09IA c09ia2 = new C09IA(new Exception(baseResponse.message));
                            c09ia2.LIZJ = baseResponse;
                            c09ia2.LIZLLL = ssResponse.headers();
                            c09ia = c09ia2;
                        }
                        CancellableContinuation<C09I5<Object>> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(c09ia);
                        cancellableContinuation.resumeWith(c09ia);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.n.use3.PriorityGetChannelDataUseCase$asFlowResult$1$result$1$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        CancellableContinuation<C09I5<Object>> cancellableContinuation2 = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(e);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation2.resumeWith(objCreateFailure);
                    }
                }
            });
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(callM624clone, (Call<Object>) 589));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (flowCollector.emit(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
