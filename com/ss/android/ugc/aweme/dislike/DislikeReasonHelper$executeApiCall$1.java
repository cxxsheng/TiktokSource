package com.ss.android.ugc.aweme.dislike;

import X.C840490WrM;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.DislikeReasonHelper$executeApiCall$1", f = "DislikeReasonHelper.kt", i = {0}, l = {86, 91}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class DislikeReasonHelper$executeApiCall$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends BaseResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeReasonHelper$executeApiCall$1(String str, Continuation<? super DislikeReasonHelper$executeApiCall$1> continuation) {
        super(2, continuation);
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DislikeReasonHelper$executeApiCall$1 dislikeReasonHelper$executeApiCall$1 = new DislikeReasonHelper$executeApiCall$1(this.$aid, continuation);
        dislikeReasonHelper$executeApiCall$1.L$0 = obj;
        return dislikeReasonHelper$executeApiCall$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Result<? extends BaseResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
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
            Map<String, String> map = C840490WrM.LIZ;
            FeedDislikeApi feedDislikeApi = (FeedDislikeApi) FeedDislikeHelperKt.LIZ.getValue();
            String str = this.$aid;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = feedDislikeApi.dislikeDimensionUpdate(2, str, map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        Result resultM1865boximpl = Result.m1865boximpl(obj);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
