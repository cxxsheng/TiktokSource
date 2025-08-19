package com.ss.android.ugc.aweme.playable.feed.view;

import X.C19I4;
import X.C19I5;
import X.C19IM;
import android.view.animation.AlphaAnimation;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.view.PlayableTransformBarView$startLandPageButtonHighLightAnimation$1", f = "PlayableTransformBarView.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class PlayableTransformBarView$startLandPageButtonHighLightAnimation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PlayableTransformBarView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableTransformBarView$startLandPageButtonHighLightAnimation$1(PlayableTransformBarView playableTransformBarView, Continuation<? super PlayableTransformBarView$startLandPageButtonHighLightAnimation$1> continuation) {
        super(2, continuation);
        this.this$0 = playableTransformBarView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayableTransformBarView$startLandPageButtonHighLightAnimation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        C19I5 c19i5LIZJ;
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
            AwemeRawAd awemeRawAd = this.this$0.i;
            if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C19I4.LIZ.LIZIZ("button_highlight");
            } else {
                AwemeRawAd awemeRawAd2 = this.this$0.i;
                if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(this.this$0.i)) != null) {
                    c19i5LIZJ.LJI("button_highlight");
                }
            }
            BlurMaskRectView blurMaskRectView = this.this$0.getBlurMaskRectView();
            if (blurMaskRectView != null) {
                blurMaskRectView.setVisibility(0);
            }
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            BlurMaskRectView blurMaskRectView2 = this.this$0.getBlurMaskRectView();
            if (blurMaskRectView2 != null) {
                blurMaskRectView2.startAnimation(alphaAnimation);
            }
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(300L);
        BlurMaskRectView blurMaskRectView3 = this.this$0.getBlurMaskRectView();
        if (blurMaskRectView3 != null) {
            blurMaskRectView3.startAnimation(alphaAnimation2);
        }
        BlurMaskRectView blurMaskRectView4 = this.this$0.getBlurMaskRectView();
        if (blurMaskRectView4 != null) {
            blurMaskRectView4.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
