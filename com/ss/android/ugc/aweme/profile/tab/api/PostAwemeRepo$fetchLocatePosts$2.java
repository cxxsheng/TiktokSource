package com.ss.android.ugc.aweme.profile.tab.api;

import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo$fetchLocatePosts$2", f = "PostAwemeRepo.kt", i = {0}, l = {108, 114}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PostAwemeRepo$fetchLocatePosts$2 extends SuspendLambda implements Function2<FlowCollector<? super FeedItemList>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $queryMap;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PostAwemeRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeRepo$fetchLocatePosts$2(PostAwemeRepo postAwemeRepo, Map<String, String> map, Continuation<? super PostAwemeRepo$fetchLocatePosts$2> continuation) {
        super(2, continuation);
        this.this$0 = postAwemeRepo;
        this.$queryMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PostAwemeRepo$fetchLocatePosts$2 postAwemeRepo$fetchLocatePosts$2 = new PostAwemeRepo$fetchLocatePosts$2(this.this$0, this.$queryMap, continuation);
        postAwemeRepo$fetchLocatePosts$2.L$0 = obj;
        return postAwemeRepo$fetchLocatePosts$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Continuation<? super Unit> continuation) {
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
            PostAwemeRepo postAwemeRepo = this.this$0;
            Deferred<FeedItemList> deferredLocatePost = postAwemeRepo.LIZ.locatePost(((Number) postAwemeRepo.LIZIZ.getValue()).intValue(), this.$queryMap);
            this.L$0 = flowCollector;
            this.label = 1;
            obj = deferredLocatePost.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) obj;
        if (feedItemList.getStatusCode() == 0) {
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(feedItemList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        ApiServerException apiServerException = new ApiServerException(feedItemList.getStatusCode());
        apiServerException.setErrorMsg(feedItemList.status_msg);
        throw apiServerException;
    }
}
