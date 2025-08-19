package com.ss.android.ugc.aweme.feed.recommend.postscript.repo;

import X.C0LS7;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.recommend.postscript.repo.FRPostscriptRepo$submit$1", f = "FRPostscriptRepo.kt", i = {0}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED, 28}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class FRPostscriptRepo$submit$1 extends SuspendLambda implements Function2<FlowCollector<? super FRPostscriptSubmitResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LS7 $params;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FRPostscriptRepo$submit$1(C0LS7 c0ls7, Continuation<? super FRPostscriptRepo$submit$1> continuation) {
        super(2, continuation);
        this.$params = c0ls7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FRPostscriptRepo$submit$1 fRPostscriptRepo$submit$1 = new FRPostscriptRepo$submit$1(this.$params, continuation);
        fRPostscriptRepo$submit$1.L$0 = obj;
        return fRPostscriptRepo$submit$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FRPostscriptSubmitResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object obj2;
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
            obj2 = this.L$1;
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            obj2 = FRPostscriptRepo.LIZ;
            FRPostscriptApi fRPostscriptApi = FRPostscriptApi.LIZIZ;
            Map<String, String> mapLIZ = this.$params.LIZ();
            this.L$0 = flowCollector;
            this.L$1 = obj2;
            this.label = 1;
            obj = fRPostscriptApi.submitSuspend(mapLIZ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        obj2.getClass();
        if (baseResponse.status_code == 0) {
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (flowCollector.emit(baseResponse, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        ApiServerException apiServerException = new ApiServerException(baseResponse.status_code);
        apiServerException.setErrorMsg(baseResponse.status_msg);
        apiServerException.setResponse(baseResponse);
        throw apiServerException;
    }
}
