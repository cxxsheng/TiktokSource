package com.ss.android.ugc.aweme.longvideo.presenter;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedPreloadMetaPresenter$feedPlayListener$1$onRenderFirstFrame$1$1", f = "LongVideoFeedPreloadMetaPresenter.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LongVideoFeedPreloadMetaPresenter$feedPlayListener$1$onRenderFirstFrame$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ LongVideoFeedPreloadMetaPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoFeedPreloadMetaPresenter$feedPlayListener$1$onRenderFirstFrame$1$1(LongVideoFeedPreloadMetaPresenter longVideoFeedPreloadMetaPresenter, VideoItemParams videoItemParams, Continuation<? super LongVideoFeedPreloadMetaPresenter$feedPlayListener$1$onRenderFirstFrame$1$1> continuation) {
        super(2, continuation);
        this.this$0 = longVideoFeedPreloadMetaPresenter;
        this.$videoItemParams = videoItemParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVideoFeedPreloadMetaPresenter$feedPlayListener$1$onRenderFirstFrame$1$1(this.this$0, this.$videoItemParams, continuation);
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
            LongVideoFeedPreloadMetaPresenter longVideoFeedPreloadMetaPresenter = this.this$0;
            VideoItemParams videoItemParams = this.$videoItemParams;
            this.label = 1;
            longVideoFeedPreloadMetaPresenter.getClass();
            LongVideoNetUtils longVideoNetUtils = LongVideoNetUtils.LIZ;
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            if (longVideoNetUtils.LIZLLL(aweme, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
