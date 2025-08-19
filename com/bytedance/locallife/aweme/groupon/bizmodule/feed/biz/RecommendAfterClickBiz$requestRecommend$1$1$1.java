package com.bytedance.locallife.aweme.groupon.bizmodule.feed.biz;

import X.C792160Uvb;
import X.C983290baO;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.GrouponFeedInsertCards;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.biz.RecommendAfterClickBiz$requestRecommend$1$1$1", f = "RecommendAfterClickBiz.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class RecommendAfterClickBiz$requestRecommend$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GrouponFeedInsertCards $it;
    public final /* synthetic */ String $requestId;
    public int label;
    public final /* synthetic */ C983290baO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendAfterClickBiz$requestRecommend$1$1$1(C983290baO c983290baO, String str, GrouponFeedInsertCards grouponFeedInsertCards, Continuation<? super RecommendAfterClickBiz$requestRecommend$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c983290baO;
        this.$requestId = str;
        this.$it = grouponFeedInsertCards;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendAfterClickBiz$requestRecommend$1$1$1(this.this$0, this.$requestId, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C983290baO c983290baO = this.this$0;
            String str = this.$requestId;
            GrouponFeedInsertCards grouponFeedInsertCards = this.$it;
            C792160Uvb c792160Uvb = c983290baO.LJ;
            if (c792160Uvb != null && Intrinsics.areEqual(c792160Uvb.LIZ, str)) {
                c792160Uvb.LIZLLL = grouponFeedInsertCards.getGrouponFrontCardRawData();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
