package com.ss.android.ugc.aweme.dislike.presenter;

import X.C840490WrM;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dislike.DislikeHelper;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter$executeApiCall$1", f = "FeedDislikeRevocablePresenter.kt", i = {0}, l = {156, 161}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class FeedDislikeRevocablePresenter$executeApiCall$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends BaseResponse>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedDislikeRevocablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDislikeRevocablePresenter$executeApiCall$1(FeedDislikeRevocablePresenter feedDislikeRevocablePresenter, Continuation<? super FeedDislikeRevocablePresenter$executeApiCall$1> continuation) {
        super(2, continuation);
        this.this$0 = feedDislikeRevocablePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedDislikeRevocablePresenter$executeApiCall$1 feedDislikeRevocablePresenter$executeApiCall$1 = new FeedDislikeRevocablePresenter$executeApiCall$1(this.this$0, continuation);
        feedDislikeRevocablePresenter$executeApiCall$1.L$0 = obj;
        return feedDislikeRevocablePresenter$executeApiCall$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Result<? extends BaseResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        String aid;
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
            String authorUid = this.this$0.videoItemParams.LJJJJI().getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            DislikeHelper.LIZ(authorUid);
            FeedDislikeApi feedDislikeApi = (FeedDislikeApi) this.this$0.d.getValue();
            Aweme awemeLJJJJI = this.this$0.videoItemParams.LJJJJI();
            if (awemeLJJJJI == null || (aid = awemeLJJJJI.getAid()) == null) {
                aid = "";
            }
            this.L$0 = flowCollector;
            this.label = 1;
            obj = feedDislikeApi.dislikeDimensionUpdate(2, aid, map, this);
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
