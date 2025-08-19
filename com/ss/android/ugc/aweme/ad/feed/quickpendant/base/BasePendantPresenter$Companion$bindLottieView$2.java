package com.ss.android.ugc.aweme.ad.feed.quickpendant.base;

import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieResult;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter$Companion$bindLottieView$2", f = "BasePendantPresenter.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class BasePendantPresenter$Companion$bindLottieView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Runnable $callback;
    public final /* synthetic */ IAdComponentMonitorLogService $logService;
    public final /* synthetic */ String $lottieSourceUrl;
    public final /* synthetic */ AnimationImageView $pendantView;
    public final /* synthetic */ boolean $selected;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePendantPresenter$Companion$bindLottieView$2(boolean z, Aweme aweme, AnimationImageView animationImageView, String str, IAdComponentMonitorLogService iAdComponentMonitorLogService, Runnable runnable, Continuation<? super BasePendantPresenter$Companion$bindLottieView$2> continuation) {
        super(2, continuation);
        this.$selected = z;
        this.$aweme = aweme;
        this.$pendantView = animationImageView;
        this.$lottieSourceUrl = str;
        this.$logService = iAdComponentMonitorLogService;
        this.$callback = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePendantPresenter$Companion$bindLottieView$2(this.$selected, this.$aweme, this.$pendantView, this.$lottieSourceUrl, this.$logService, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            BasePendantPresenter$Companion$bindLottieView$2$task$1 basePendantPresenter$Companion$bindLottieView$2$task$1 = new BasePendantPresenter$Companion$bindLottieView$2$task$1(this.$lottieSourceUrl, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, basePendantPresenter$Companion$bindLottieView$2$task$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LottieResult lottieResult = (LottieResult) obj;
        if (lottieResult.getException() == null) {
            if (!this.$selected && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.$aweme)) != null) {
                this.$logService.LIZLLL(0, awemeRawAdLIZIZ2.getCreativeId(), "preload_result", awemeRawAdLIZIZ2.getLogExtra(), this.$aweme.getAid());
            }
            LottieComposition lottieComposition = (LottieComposition) lottieResult.getValue();
            if (lottieComposition != null) {
                Runnable runnable = this.$callback;
                AnimationImageView animationImageView = this.$pendantView;
                if (runnable != null) {
                    runnable.run();
                }
                animationImageView.setComposition(lottieComposition);
                animationImageView.playAnimation();
            }
        } else {
            if (!this.$selected && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.$aweme)) != null) {
                this.$logService.LIZLLL(1, awemeRawAdLIZIZ.getCreativeId(), "preload_result", awemeRawAdLIZIZ.getLogExtra(), this.$aweme.getAid());
            }
            this.$pendantView.setVisibility(8);
            CrashlyticsWrapper.logException(lottieResult.getException());
        }
        return Unit.INSTANCE;
    }
}
