package com.ss.android.ugc.aweme.playable.feed.module;

import X.C1050403wx;
import X.C21558619In;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.model.playable.SkipBtnModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$showPlayableSlideUpView$1", f = "FeedPlayablePresenter.kt", i = {}, l = {902}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FeedPlayablePresenter$showPlayableSlideUpView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayTime;
    public int label;
    public final /* synthetic */ FeedPlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayablePresenter$showPlayableSlideUpView$1(long j, FeedPlayablePresenter feedPlayablePresenter, Continuation<? super FeedPlayablePresenter$showPlayableSlideUpView$1> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.this$0 = feedPlayablePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayablePresenter$showPlayableSlideUpView$1(this.$delayTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String string;
        AwemeRawAd awemeRawAd;
        FeedPlayableModel feedPlayable;
        SkipBtnModel skipBtn;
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
            long j = this.$delayTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.this$0.b0().getVisibility() == 0) {
            return Unit.INSTANCE;
        }
        this.this$0.b0().setVisibility(0);
        Context context = this.this$0.getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1050403wx c1050403wx = new C1050403wx(context);
        C21558619In c21558619In = this.this$0.a;
        if (c21558619In == null || (awemeRawAd = c21558619In.e) == null || (feedPlayable = awemeRawAd.getFeedPlayable()) == null || (skipBtn = feedPlayable.getSkipBtn()) == null || (string = skipBtn.getTitle()) == null) {
            string = c1050403wx.getContext().getResources().getString(R.string.__res_0x7f118419);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        c1050403wx.LIZ(string);
        this.this$0.b0().addView(c1050403wx);
        FeedPlayablePresenter feedPlayablePresenter = this.this$0;
        C21558619In c21558619In2 = feedPlayablePresenter.a;
        if (c21558619In2 == null || !c21558619In2.i) {
            ViewGroup.LayoutParams layoutParams = feedPlayablePresenter.b0().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(this.this$0.getView().getContext(), 59.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.this$0.b0(), marginLayoutParams);
        }
        ViewGroup viewGroupB0 = this.this$0.b0();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.5f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        viewGroupB0.startAnimation(translateAnimation);
        return Unit.INSTANCE;
    }
}
