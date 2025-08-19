package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C1101420eev;
import X.C1383550lzy;
import Y.AUListenerS0S0100001_1;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.view.SweepHighLightDuxTextView;
import com.ss.android.ugc.aweme.payment.experiment.BottomActionDelegateSettings;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1", f = "FeedAds2BtnPaymentBottomActionPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class FeedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1 extends SuspendLambda implements Function2<AdsPaymentBottomButtonStatus, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedAds2BtnPaymentBottomActionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1(FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter, Continuation<? super FeedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1> continuation) {
        super(2, continuation);
        this.this$0 = feedAds2BtnPaymentBottomActionPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1 feedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1 = new FeedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1(this.this$0, continuation);
        feedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1.L$0 = obj;
        return feedAds2BtnPaymentBottomActionPresenter$onAsyncBind$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(adsPaymentBottomButtonStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Long lValueOf;
        String str;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        Drawable drawable;
        DuxTextView duxTextView;
        AnimatorSet animatorSet;
        final SweepHighLightDuxTextView sweepHighLightDuxTextView;
        Long lValueOf2;
        String str2;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ2;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct2;
        Drawable drawable2;
        boolean z2;
        Long lValueOf3;
        String str3;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ3;
        SeriesStructV2 seriesStructV23;
        SeriesStatsStruct seriesStatsStruct3;
        Drawable drawable3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus = (AdsPaymentBottomButtonStatus) this.L$0;
            final FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter = this.this$0;
            feedAds2BtnPaymentBottomActionPresenter.getClass();
            feedAds2BtnPaymentBottomActionPresenter.LJJJJLL(adsPaymentBottomButtonStatus.name());
            feedAds2BtnPaymentBottomActionPresenter.LJJJJZ();
            switch (C1101420eev.LIZ[adsPaymentBottomButtonStatus.ordinal()]) {
                case 1:
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "FeedAds2BtnPaymentBottomActionPresenter_onNewButtonStatus");
                    transmitHandler.post(new Runnable() { // from class: X.0u2B
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            feedAds2BtnPaymentBottomActionPresenter.LJJJLIIL();
                        }
                    });
                    break;
                case 2:
                case 3:
                    if (adsPaymentBottomButtonStatus == AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    DuxTextView duxTextView2 = feedAds2BtnPaymentBottomActionPresenter.v;
                    if (duxTextView2 != null) {
                        if (z2) {
                            drawable3 = ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128d);
                        } else {
                            drawable3 = ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128c);
                        }
                        duxTextView2.setBackground(drawable3);
                    }
                    feedAds2BtnPaymentBottomActionPresenter.LJJJLL(0.0f);
                    DuxTextView duxTextView3 = feedAds2BtnPaymentBottomActionPresenter.y;
                    if (duxTextView3 != null) {
                        ViewExtensionsKt.makeGone(duxTextView3);
                    }
                    BaseBottomActionDelegate baseBottomActionDelegate = feedAds2BtnPaymentBottomActionPresenter.r;
                    if (baseBottomActionDelegate != null) {
                        baseBottomActionDelegate.LJIJ(feedAds2BtnPaymentBottomActionPresenter.v);
                    }
                    if (feedAds2BtnPaymentBottomActionPresenter.G || BottomActionDelegateSettings.LIZ()) {
                        StringBuilder sb = new StringBuilder("showSingleButton: showBtn, episode=");
                        Aweme awemeLJJIJLIJ = feedAds2BtnPaymentBottomActionPresenter.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null && (seriesStructV23 = awemeLJJIJLIJ.seriesInfo) != null && (seriesStatsStruct3 = seriesStructV23.stats) != null) {
                            lValueOf3 = Long.valueOf(seriesStatsStruct3.currentEpisode);
                        } else {
                            lValueOf3 = null;
                        }
                        sb.append(lValueOf3);
                        sb.append(", isActivated=");
                        sb.append(feedAds2BtnPaymentBottomActionPresenter.q.isActivated());
                        sb.append(",  btnName=");
                        Aweme awemeLJJIJLIJ2 = feedAds2BtnPaymentBottomActionPresenter.LJJIJLIJ();
                        if (awemeLJJIJLIJ2 != null && (commonBtnBasicInfoStructLIZ3 = feedAds2BtnPaymentBottomActionPresenter.q.LIZ(awemeLJJIJLIJ2)) != null) {
                            str3 = commonBtnBasicInfoStructLIZ3.btnName;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        ALog.i("FeedAdsPaymentBottomActionPresenter", sb.toString());
                        feedAds2BtnPaymentBottomActionPresenter.q.showBtn(AFLambdaS391S0000000_33.get$arr$(213));
                        View view = feedAds2BtnPaymentBottomActionPresenter.u;
                        if (view != null) {
                            ViewExtensionsKt.LJIIIIZZ(view);
                            break;
                        }
                    }
                    break;
                case 4:
                case 5:
                case 6:
                    if (adsPaymentBottomButtonStatus != AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE && adsPaymentBottomButtonStatus != AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE_SWEEP) {
                        z = false;
                    } else {
                        z = true;
                    }
                    AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus2 = feedAds2BtnPaymentBottomActionPresenter.s;
                    if (adsPaymentBottomButtonStatus2 != AdsPaymentBottomButtonStatus.SINGLE_NORMAL && adsPaymentBottomButtonStatus2 != AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE) {
                        DuxTextView duxTextView4 = feedAds2BtnPaymentBottomActionPresenter.w;
                        if (duxTextView4 != null) {
                            if (z) {
                                drawable2 = ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128d);
                            } else {
                                drawable2 = ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128c);
                            }
                            duxTextView4.setBackground(drawable2);
                            duxTextView4.setAlpha(1.0f);
                        }
                        feedAds2BtnPaymentBottomActionPresenter.LJJJLL(1.0f);
                        DuxTextView duxTextView5 = feedAds2BtnPaymentBottomActionPresenter.v;
                        if (duxTextView5 != null) {
                            duxTextView5.setBackground(ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128c));
                        }
                        BaseBottomActionDelegate baseBottomActionDelegate2 = feedAds2BtnPaymentBottomActionPresenter.r;
                        if (baseBottomActionDelegate2 != null) {
                            baseBottomActionDelegate2.LJIJI(feedAds2BtnPaymentBottomActionPresenter.v, feedAds2BtnPaymentBottomActionPresenter.w);
                        }
                        BaseBottomActionDelegate baseBottomActionDelegate3 = feedAds2BtnPaymentBottomActionPresenter.r;
                        if (baseBottomActionDelegate3 != null) {
                            baseBottomActionDelegate3.LJIIZILJ(feedAds2BtnPaymentBottomActionPresenter.y);
                        }
                        if (feedAds2BtnPaymentBottomActionPresenter.G || BottomActionDelegateSettings.LIZ()) {
                            StringBuilder sb2 = new StringBuilder("showDoubleButton: showBtn, episode=");
                            Aweme awemeLJJIJLIJ3 = feedAds2BtnPaymentBottomActionPresenter.LJJIJLIJ();
                            if (awemeLJJIJLIJ3 != null && (seriesStructV22 = awemeLJJIJLIJ3.seriesInfo) != null && (seriesStatsStruct2 = seriesStructV22.stats) != null) {
                                lValueOf2 = Long.valueOf(seriesStatsStruct2.currentEpisode);
                            } else {
                                lValueOf2 = null;
                            }
                            sb2.append(lValueOf2);
                            sb2.append(", isActivated=");
                            sb2.append(feedAds2BtnPaymentBottomActionPresenter.q.isActivated());
                            sb2.append(",  btnName=");
                            Aweme awemeLJJIJLIJ4 = feedAds2BtnPaymentBottomActionPresenter.LJJIJLIJ();
                            if (awemeLJJIJLIJ4 != null && (commonBtnBasicInfoStructLIZ2 = feedAds2BtnPaymentBottomActionPresenter.q.LIZ(awemeLJJIJLIJ4)) != null) {
                                str2 = commonBtnBasicInfoStructLIZ2.btnName;
                            } else {
                                str2 = null;
                            }
                            sb2.append(str2);
                            ALog.i("FeedAdsPaymentBottomActionPresenter", sb2.toString());
                            feedAds2BtnPaymentBottomActionPresenter.q.showBtn(AFLambdaS391S0000000_33.get$arr$(211));
                            View view2 = feedAds2BtnPaymentBottomActionPresenter.u;
                            if (view2 != null) {
                                ViewExtensionsKt.LJIIIIZZ(view2);
                            }
                        }
                    } else {
                        if (feedAds2BtnPaymentBottomActionPresenter.G || BottomActionDelegateSettings.LIZ()) {
                            StringBuilder sb3 = new StringBuilder("showDoubleButtonWithAnimation: showBtn, episode=");
                            Aweme awemeLJJIJLIJ5 = feedAds2BtnPaymentBottomActionPresenter.LJJIJLIJ();
                            if (awemeLJJIJLIJ5 != null && (seriesStructV2 = awemeLJJIJLIJ5.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                                lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
                            } else {
                                lValueOf = null;
                            }
                            sb3.append(lValueOf);
                            sb3.append(", isActivated=");
                            sb3.append(feedAds2BtnPaymentBottomActionPresenter.q.isActivated());
                            sb3.append(",  btnName=");
                            Aweme awemeLJJIJLIJ6 = feedAds2BtnPaymentBottomActionPresenter.LJJIJLIJ();
                            if (awemeLJJIJLIJ6 != null && (commonBtnBasicInfoStructLIZ = feedAds2BtnPaymentBottomActionPresenter.q.LIZ(awemeLJJIJLIJ6)) != null) {
                                str = commonBtnBasicInfoStructLIZ.btnName;
                            } else {
                                str = null;
                            }
                            sb3.append(str);
                            ALog.i("FeedAdsPaymentBottomActionPresenter", sb3.toString());
                            feedAds2BtnPaymentBottomActionPresenter.q.showBtn(AFLambdaS391S0000000_33.get$arr$(212));
                            View view3 = feedAds2BtnPaymentBottomActionPresenter.u;
                            if (view3 != null) {
                                ViewExtensionsKt.LJIIIIZZ(view3);
                            }
                        }
                        DuxTextView duxTextView6 = feedAds2BtnPaymentBottomActionPresenter.v;
                        if (duxTextView6 != null) {
                            duxTextView6.setBackground(ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128c));
                        }
                        DuxTextView duxTextView7 = feedAds2BtnPaymentBottomActionPresenter.w;
                        if (duxTextView7 != null) {
                            duxTextView7.setAlpha(1.0f);
                            if (z) {
                                drawable = ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128d);
                            } else {
                                drawable = ContextCompat.getDrawable(feedAds2BtnPaymentBottomActionPresenter.getQContext().context(), R.drawable.__res_0x7f08128c);
                            }
                            duxTextView7.setBackground(drawable);
                        }
                        BaseBottomActionDelegate baseBottomActionDelegate4 = feedAds2BtnPaymentBottomActionPresenter.r;
                        if (baseBottomActionDelegate4 != null) {
                            baseBottomActionDelegate4.LJIJI(feedAds2BtnPaymentBottomActionPresenter.v, feedAds2BtnPaymentBottomActionPresenter.w);
                        }
                        BaseBottomActionDelegate baseBottomActionDelegate5 = feedAds2BtnPaymentBottomActionPresenter.r;
                        if (baseBottomActionDelegate5 != null) {
                            baseBottomActionDelegate5.LJIIZILJ(feedAds2BtnPaymentBottomActionPresenter.y);
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(300L);
                        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f));
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(feedAds2BtnPaymentBottomActionPresenter, 22));
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0u2A
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                feedAds2BtnPaymentBottomActionPresenter.D = null;
                            }
                        });
                        feedAds2BtnPaymentBottomActionPresenter.D = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.start();
                    }
                    if (adsPaymentBottomButtonStatus.getNeedSweepEmphasize() && (duxTextView = feedAds2BtnPaymentBottomActionPresenter.v) != null && !ABManager.getInstance().getBooleanValue(true, "iaa_standby_cancel_anim_disable", 31744, false)) {
                        if ((duxTextView instanceof SweepHighLightDuxTextView) && (sweepHighLightDuxTextView = (SweepHighLightDuxTextView) duxTextView) != null) {
                            final ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(feedAds2BtnPaymentBottomActionPresenter, 741);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat2.setDuration(300L);
                            valueAnimatorOfFloat2.setInterpolator(new EaseOutInterpolator());
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) sweepHighLightDuxTextView, 208));
                            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat3.setDuration(300L);
                            valueAnimatorOfFloat3.setInterpolator(new C1383550lzy());
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) sweepHighLightDuxTextView, 209));
                            final float textSize = sweepHighLightDuxTextView.getTextSize();
                            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 1.14f);
                            valueAnimatorOfFloat4.setDuration(300L);
                            valueAnimatorOfFloat4.setInterpolator(new EaseOutInterpolator());
                            valueAnimatorOfFloat4.setStartDelay(300L);
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS0S0100001_1(textSize, sweepHighLightDuxTextView, 19));
                            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(1.14f, 1.0f);
                            valueAnimatorOfFloat5.setDuration(1200L);
                            valueAnimatorOfFloat5.setInterpolator(new EaseOutInterpolator());
                            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS0S0100001_1(textSize, sweepHighLightDuxTextView, 18));
                            float f = 50;
                            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(-TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), sweepHighLightDuxTextView.getWidth() + TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            valueAnimatorOfFloat6.setDuration(1200L);
                            valueAnimatorOfFloat6.setInterpolator(new EaseOutInterpolator());
                            valueAnimatorOfFloat6.addUpdateListener(new AUListenerS189S0100000_1((Object) sweepHighLightDuxTextView, 210));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat6, new AnimatorListenerAdapter() { // from class: X.04AH
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    sweepHighLightDuxTextView.n = true;
                                }
                            });
                            animatorSet = new AnimatorSet();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(valueAnimatorOfFloat5, valueAnimatorOfFloat6);
                            animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, animatorSet2);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.04AI
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LIZ(animation);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LIZ(animation);
                                }

                                public final void LIZ(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    sweepHighLightDuxTextView.setTextSize(0, textSize);
                                    sweepHighLightDuxTextView.setVisibility(0);
                                    sweepHighLightDuxTextView.setAlpha(1.0f);
                                    sweepHighLightDuxTextView.n = false;
                                    Function0<Unit> function0 = aLambdaS864S0100000_33;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                }
                            });
                            animatorSet.start();
                        } else {
                            animatorSet = null;
                        }
                        feedAds2BtnPaymentBottomActionPresenter.E = animatorSet;
                        break;
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            feedAds2BtnPaymentBottomActionPresenter.s = adsPaymentBottomButtonStatus;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
