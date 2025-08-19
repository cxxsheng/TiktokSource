package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.C1020630cYc;
import X.C1020750cYo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$loadFeedCacheLocked$3$1$1", f = "FeedLoadCacheHandler.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FeedLoadCacheHandler$loadFeedCacheLocked$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1020630cYc $model;
    public final /* synthetic */ C1020750cYo<FeedItemList> $response;
    public int label;
    public final /* synthetic */ FeedLoadCacheHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLoadCacheHandler$loadFeedCacheLocked$3$1$1(FeedLoadCacheHandler feedLoadCacheHandler, C1020630cYc c1020630cYc, C1020750cYo<FeedItemList> c1020750cYo, Continuation<? super FeedLoadCacheHandler$loadFeedCacheLocked$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = feedLoadCacheHandler;
        this.$model = c1020630cYc;
        this.$response = c1020750cYo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedLoadCacheHandler$loadFeedCacheLocked$3$1$1(this.this$0, this.$model, this.$response, continuation);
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
            FeedLoadCacheHandler feedLoadCacheHandler = this.this$0;
            C1020630cYc c1020630cYc = this.$model;
            C1020750cYo<FeedItemList> c1020750cYo = this.$response;
            this.label = 1;
            if (feedLoadCacheHandler.emitResponseWithSplash(c1020630cYc, c1020750cYo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
