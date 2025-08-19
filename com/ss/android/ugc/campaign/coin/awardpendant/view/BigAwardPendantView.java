package com.ss.android.ugc.campaign.coin.awardpendant.view;

import X.C0XNL;
import X.C1034203uL;
import X.C1050003wt;
import X.C1125760fIB;
import X.C1125770fIC;
import X.C1125800fIF;
import X.C1125810fIG;
import X.C1125830fII;
import X.C1125850fIK;
import X.C1125890fIO;
import X.C2041307sO;
import Y.AConsumerS112S0100000_25;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class BigAwardPendantView extends FloatViewLayout {
    public final TimerItalicView A;
    public final LottieAnimationView B;
    public final RemoteImageView C;
    public int D;
    public final Lazy E;
    public Disposable q;
    public WeakReference<Activity> r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public C1125810fIG f13756t;
    public boolean u;
    public final RemoteImageView v;
    public final RemoteImageView w;
    public final RemoteImageView x;
    public final ConstraintLayout y;
    public final RemoteImageView z;

    public final C2041307sO getAnimator() {
        return (C2041307sO) this.E.getValue();
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
    }

    public final void LJIL() {
        Disposable disposable;
        try {
            Disposable disposable2 = this.q;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.q) != null) {
                disposable.dispose();
            }
            this.q = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.v.big7", "cledis11", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("BigAwardPendantView", "clearDispose " + th);
        }
        LIZIZ(false);
        getAnimator().getClass();
    }

    public final void LJIJJLI(BehaviorSubject<Pair<C1125810fIG, String>> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.q = behavior.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 234), 134), new AConsumerS112S0100000_25((Function1) AFLambdaS365S0000000_12.get$arr$(916), 134));
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.awa.v.big7", "com_ss_android_ugc_campaign_coin_awardpendant_view_BigAwardPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigAwardPendantView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.u = true;
        this.D = -1;
        this.E = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS300S0000000_4.get$arr$(1004));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06de, this, true);
        this.v = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d3t);
        this.w = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d33);
        this.x = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d4j);
        this.y = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d2v);
        this.z = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d2t);
        this.A = (TimerItalicView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d2w);
        this.B = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d2q);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d2k);
        this.C = remoteImageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS909S0100000_25(this, 232));
        }
        if (remoteImageView != null) {
            C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, remoteImageView, new ALambdaS909S0100000_25(this, 233));
        }
    }

    public final void LIZIZ(boolean z) {
        final C1050003wt c1050003wt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2l);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof C1050003wt) && (c1050003wt = (C1050003wt) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            if (z) {
                if (c1050003wt.getVisibility() == 0) {
                    C2041307sO animator = getAnimator();
                    final AFLambdaS383S0000000_25 onEnd = AFLambdaS383S0000000_25.get$arr$(600);
                    animator.getClass();
                    Intrinsics.checkNotNullParameter(onEnd, "onEnd");
                    animator.LIZ();
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1050003wt, R.id.d2m);
                    c1050003wt.clearAnimation();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
                    c1050003wt.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c1050003wt.getMeasuredWidth(), 0);
                    valueAnimatorOfInt.setDuration(200L);
                    valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.53f, 0.01f, 0.72f, 1.0f));
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.campaign.coin.awardpendant.view.BigAwardViewAnimator$edgeExtend$extendAnimator$1$1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator value) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS526S0200000_1(value, c1050003wt, 59));
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.041t
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            UIUtils.setViewVisibility(c1050003wt, 8);
                        }
                    });
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setDuration(83L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 313));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03bS
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.awardpendant.view.BigAwardViewAnimator$edgeExtend$1$1
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 526));
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 527));
                        }
                    });
                    animatorSet.start();
                    animator.LIZIZ = new WeakReference<>(animatorSet);
                    return;
                }
                return;
            }
            UIUtils.setViewVisibility(c1050003wt, 8);
        }
    }

    public final void LJIJJ(C1125800fIF c1125800fIF) {
        String strLIZLLL;
        C1125770fIC c1125770fICLIZIZ;
        String strLIZLLL2;
        String strLJ;
        C1125770fIC c1125770fICLIZLLL;
        String strLIZLLL3;
        C1125770fIC c1125770fICLJ;
        C1125770fIC c1125770fICLJ2;
        C1125770fIC c1125770fICLIZLLL2;
        int iLIZLLL;
        int iLIZIZ;
        int iLJFF;
        int iLIZLLL2;
        int iLIZJ;
        int iLJFF2;
        int iLIZIZ2;
        C1125770fIC c1125770fICLIZ;
        C1125890fIO.LIZIZ(this.v, c1125800fIF.LJII());
        RemoteImageView remoteImageView = this.v;
        C1125770fIC c1125770fICLJII = c1125800fIF.LJII();
        String strLIZLLL4 = null;
        if (c1125770fICLJII != null) {
            strLIZLLL = c1125770fICLJII.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C1125890fIO.LIZJ(remoteImageView, strLIZLLL);
        ConstraintLayout constraintLayout = this.y;
        C1125830fII c1125830fIILJI = c1125800fIF.LJI();
        if (c1125830fIILJI != null) {
            c1125770fICLIZIZ = c1125830fIILJI.LIZIZ();
        } else {
            c1125770fICLIZIZ = null;
        }
        C1125890fIO.LIZIZ(constraintLayout, c1125770fICLIZIZ);
        RemoteImageView remoteImageView2 = this.z;
        C1125830fII c1125830fIILJI2 = c1125800fIF.LJI();
        if (c1125830fIILJI2 != null && (c1125770fICLIZ = c1125830fIILJI2.LIZ()) != null) {
            strLIZLLL2 = c1125770fICLIZ.LIZLLL();
        } else {
            strLIZLLL2 = null;
        }
        C1125890fIO.LIZJ(remoteImageView2, strLIZLLL2);
        RemoteImageView remoteImageView3 = this.C;
        C1125760fIB c1125760fIBLJIIJ = c1125800fIF.LJIIJ();
        int iLIZ = 0;
        if (remoteImageView3 != null) {
            if (c1125760fIBLJIIJ != null) {
                iLIZLLL2 = c1125760fIBLJIIJ.LIZLLL();
                iLIZJ = c1125760fIBLJIIJ.LIZJ();
                iLJFF2 = c1125760fIBLJIIJ.LJFF();
                iLIZIZ2 = c1125760fIBLJIIJ.LIZIZ();
            } else {
                iLIZLLL2 = 0;
                iLIZJ = 0;
                iLJFF2 = 0;
                iLIZIZ2 = 0;
            }
            C1125890fIO.LIZ(remoteImageView3, iLIZJ, iLIZLLL2, iLJFF2, iLIZIZ2);
        }
        RemoteImageView remoteImageView4 = this.C;
        C1125760fIB c1125760fIBLJIIJ2 = c1125800fIF.LJIIJ();
        if (c1125760fIBLJIIJ2 != null) {
            strLJ = c1125760fIBLJIIJ2.LJ();
        } else {
            strLJ = null;
        }
        C1125890fIO.LIZJ(remoteImageView4, strLJ);
        LottieAnimationView lottieAnimationView = this.B;
        C1125850fIK c1125850fIKLJIIIIZZ = c1125800fIF.LJIIIIZZ();
        if (lottieAnimationView != null) {
            if (c1125850fIKLJIIIIZZ != null) {
                iLIZLLL = c1125850fIKLJIIIIZZ.LIZLLL();
                iLIZIZ = c1125850fIKLJIIIIZZ.LIZIZ();
                iLJFF = c1125850fIKLJIIIIZZ.LJFF();
                iLIZ = c1125850fIKLJIIIIZZ.LIZ();
            } else {
                iLIZLLL = 0;
                iLIZIZ = 0;
                iLJFF = 0;
            }
            C1125890fIO.LIZ(lottieAnimationView, iLIZIZ, iLIZLLL, iLJFF, iLIZ);
        }
        RemoteImageView remoteImageView5 = this.w;
        C1125830fII c1125830fIILJI3 = c1125800fIF.LJI();
        if (c1125830fIILJI3 != null) {
            c1125770fICLIZLLL = c1125830fIILJI3.LIZLLL();
        } else {
            c1125770fICLIZLLL = null;
        }
        C1125890fIO.LIZIZ(remoteImageView5, c1125770fICLIZLLL);
        RemoteImageView remoteImageView6 = this.w;
        C1125830fII c1125830fIILJI4 = c1125800fIF.LJI();
        if (c1125830fIILJI4 != null && (c1125770fICLIZLLL2 = c1125830fIILJI4.LIZLLL()) != null) {
            strLIZLLL3 = c1125770fICLIZLLL2.LIZLLL();
        } else {
            strLIZLLL3 = null;
        }
        C1125890fIO.LIZJ(remoteImageView6, strLIZLLL3);
        RemoteImageView remoteImageView7 = this.x;
        C1125830fII c1125830fIILJI5 = c1125800fIF.LJI();
        if (c1125830fIILJI5 != null) {
            c1125770fICLJ = c1125830fIILJI5.LJ();
        } else {
            c1125770fICLJ = null;
        }
        C1125890fIO.LIZIZ(remoteImageView7, c1125770fICLJ);
        RemoteImageView remoteImageView8 = this.x;
        C1125830fII c1125830fIILJI6 = c1125800fIF.LJI();
        if (c1125830fIILJI6 != null && (c1125770fICLJ2 = c1125830fIILJI6.LJ()) != null) {
            strLIZLLL4 = c1125770fICLJ2.LIZLLL();
        }
        C1125890fIO.LIZJ(remoteImageView8, strLIZLLL4);
    }
}
