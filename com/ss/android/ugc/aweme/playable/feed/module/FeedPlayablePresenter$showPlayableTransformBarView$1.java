package com.ss.android.ugc.aweme.playable.feed.module;

import X.C19I4;
import X.C19I8;
import X.C21558619In;
import X.C21558719Io;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableTransformBarView;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$showPlayableTransformBarView$1", f = "FeedPlayablePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class FeedPlayablePresenter$showPlayableTransformBarView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeRawAd $awemeRawAd;
    public int label;
    public final /* synthetic */ FeedPlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayablePresenter$showPlayableTransformBarView$1(FeedPlayablePresenter feedPlayablePresenter, AwemeRawAd awemeRawAd, Continuation<? super FeedPlayablePresenter$showPlayableTransformBarView$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPlayablePresenter;
        this.$awemeRawAd = awemeRawAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayablePresenter$showPlayableTransformBarView$1(this.this$0, this.$awemeRawAd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String openUrl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.c0().getVisibility() == 0) {
                return Unit.INSTANCE;
            }
            this.this$0.c0().setVisibility(0);
            Aweme aweme = null;
            if (C19I8.LIZ(this.$awemeRawAd)) {
                AwemeRawAd awemeRawAd = this.$awemeRawAd;
                C21558719Io c21558719Io = this.this$0.Q;
                if (c21558719Io != null) {
                    openUrl = awemeRawAd.getOpenUrl();
                    if (openUrl != null) {
                        Uri uri = Uri.parse(Uri.parse(openUrl).getQueryParameter("url"));
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        String string = SchemaUtilsKt.removeQueryParameterSafely(uri, "playable_event_id").buildUpon().appendQueryParameter("playable_event_id", c21558719Io.LJ).build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Uri uri2 = Uri.parse(openUrl);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        openUrl = SchemaUtilsKt.removeQueryParameterSafely(uri2, "url").buildUpon().appendQueryParameter("url", string).build().toString();
                    }
                } else {
                    openUrl = null;
                }
                awemeRawAd.setOpenUrl(openUrl);
            }
            Context context = this.this$0.getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PlayableTransformBarView playableTransformBarView = new PlayableTransformBarView(context, this.$awemeRawAd);
            C21558619In c21558619In = this.this$0.a;
            if (c21558619In != null) {
                aweme = c21558619In.d;
            }
            playableTransformBarView.setAweme(aweme);
            this.this$0.c0().addView(playableTransformBarView);
            FeedPlayablePresenter feedPlayablePresenter = this.this$0;
            C21558619In c21558619In2 = feedPlayablePresenter.a;
            if (c21558619In2 == null || !c21558619In2.i) {
                ViewGroup.LayoutParams layoutParams = feedPlayablePresenter.c0().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(this.this$0.getView().getContext(), 80.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.this$0.c0(), marginLayoutParams);
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.5f, 1, 0.0f);
            translateAnimation.setDuration(300L);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(translateAnimation);
            animationSet.addAnimation(alphaAnimation);
            playableTransformBarView.startAnimation(animationSet);
            this.this$0.n0(C19I4.LIZ.LIZIZ("button_show"));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
