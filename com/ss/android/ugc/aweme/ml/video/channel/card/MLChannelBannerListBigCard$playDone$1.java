package com.ss.android.ugc.aweme.ml.video.channel.card;

import androidx.lifecycle.Lifecycle;
import com.bytedance.dux.banner.DuxBanner;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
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
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard$playDone$1", f = "MLChannelBannerListBigCard.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MLChannelBannerListBigCard$playDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MLChannelBannerListBigCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLChannelBannerListBigCard$playDone$1(MLChannelBannerListBigCard mLChannelBannerListBigCard, Continuation<? super MLChannelBannerListBigCard$playDone$1> continuation) {
        super(2, continuation);
        this.this$0 = mLChannelBannerListBigCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLChannelBannerListBigCard$playDone$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lifecycle.State currentState;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        DuxBanner duxBanner = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            DuxBanner duxBanner2 = this.this$0.f;
            if (duxBanner2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner2 = null;
            }
            long delayAfterUserTouch = duxBanner2.getDelayAfterUserTouch();
            this.label = 1;
            if (DelayKt.delay(delayAfterUserTouch, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2Feed c2Feed = this.this$0.getC2Feed();
        if (c2Feed != null && (currentState = c2Feed.getLifecycle().getCurrentState()) != null) {
            if (currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                DuxBanner duxBanner3 = this.this$0.f;
                if (duxBanner3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                } else {
                    duxBanner = duxBanner3;
                }
                duxBanner.LIZ();
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
