package com.ss.android.ugc.aweme.playable.feed.module;

import X.C085A;
import X.C19IJ;
import X.C21558619In;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableComplianceView;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$showPlayableComplianceView$1", f = "FeedPlayablePresenter.kt", i = {}, l = {923}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class FeedPlayablePresenter$showPlayableComplianceView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayTime;
    public final /* synthetic */ PkgInfos $pkgInfos;
    public int label;
    public final /* synthetic */ FeedPlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayablePresenter$showPlayableComplianceView$1(long j, FeedPlayablePresenter feedPlayablePresenter, PkgInfos pkgInfos, Continuation<? super FeedPlayablePresenter$showPlayableComplianceView$1> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.this$0 = feedPlayablePresenter;
        this.$pkgInfos = pkgInfos;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayablePresenter$showPlayableComplianceView$1(this.$delayTime, this.this$0, this.$pkgInfos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwemeRawAd awemeRawAd;
        PkgInfos pkgInfos;
        PkgInfos pkgInfos2;
        PkgInfos pkgInfos3;
        PkgInfos pkgInfos4;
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
        if (this.this$0.X().getVisibility() == 0) {
            return Unit.INSTANCE;
        }
        C21558619In c21558619In = this.this$0.a;
        if (c21558619In != null && (awemeRawAd = c21558619In.e) != null && (pkgInfos = awemeRawAd.getPkgInfos()) != null && pkgInfos.getDeveloperName() != null && (pkgInfos2 = awemeRawAd.getPkgInfos()) != null && pkgInfos2.getVersionName() != null && (pkgInfos3 = awemeRawAd.getPkgInfos()) != null && pkgInfos3.getPermissionUrl() != null && (pkgInfos4 = awemeRawAd.getPkgInfos()) != null && pkgInfos4.getPolicyUrl() != null) {
            this.this$0.X().setVisibility(0);
            FeedPlayablePresenter feedPlayablePresenter = this.this$0;
            C21558619In c21558619In2 = feedPlayablePresenter.a;
            if (c21558619In2 != null && c21558619In2.j) {
                ViewGroup.LayoutParams layoutParams = feedPlayablePresenter.X().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = ((int) C085A.LIZIZ(67)) + UIUtils.getStatusBarHeight(this.this$0.getView().getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.this$0.X(), marginLayoutParams);
            }
            Context context = this.this$0.getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PlayableComplianceView playableComplianceView = new PlayableComplianceView(context);
            playableComplianceView.D1(this.$pkgInfos);
            this.this$0.X().addView(playableComplianceView);
            this.this$0.X().startAnimation(C19IJ.LIZJ());
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
