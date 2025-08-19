package com.ss.android.ugc.aweme.network;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.ttm.player.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.network.RecommendRelatedDataSource$doLoad$2$responseData$value$1", f = "RecommendRelatedDataSource.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecommendRelatedDataSource$doLoad$2$responseData$value$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ int $pageCount;
    public int label;
    public final /* synthetic */ RecommendRelatedDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendRelatedDataSource$doLoad$2$responseData$value$1(String str, RecommendRelatedDataSource recommendRelatedDataSource, int i, Continuation<? super RecommendRelatedDataSource$doLoad$2$responseData$value$1> continuation) {
        super(2, continuation);
        this.$aid = str;
        this.this$0 = recommendRelatedDataSource;
        this.$pageCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendRelatedDataSource$doLoad$2$responseData$value$1(this.$aid, this.this$0, this.$pageCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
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
            if (this.$aid.length() == 0) {
                return null;
            }
            RecommendRelatedDataSource recommendRelatedDataSource = this.this$0;
            int i2 = this.$pageCount;
            String str = this.$aid;
            this.label = 1;
            obj = recommendRelatedDataSource.LIZJ(i2, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
