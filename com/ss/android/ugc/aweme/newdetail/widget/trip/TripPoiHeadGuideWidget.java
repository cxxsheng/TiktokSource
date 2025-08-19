package com.ss.android.ugc.aweme.newdetail.widget.trip;

import X.C08MF;
import X.C0XNL;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadGuideWidget;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class TripPoiHeadGuideWidget extends FrameLayout {
    public final int a;
    public final TransmitHandler b;
    public final LottieAnimationView c;
    public ValueAnimator d;
    public ValueAnimator e;
    public C08MF f;
    public boolean g;

    public final int getTopOffset() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.e = null;
        QmiHandler.removeCallbacksAndMessages2(this.b, null);
        if (!this.g) {
            this.g = true;
            C08MF c08mf = this.f;
            if (c08mf != null) {
                c08mf.LIZ();
            }
        }
    }

    public final void setOnGuideEndListener(C08MF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadGuideWidget", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadGuideWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPoiHeadGuideWidget(Context context, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.08MB
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message it) {
                Intrinsics.checkNotNullParameter(it, "it");
                final TripPoiHeadGuideWidget tripPoiHeadGuideWidget = this.a;
                tripPoiHeadGuideWidget.getClass();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                tripPoiHeadGuideWidget.e = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration(500L);
                }
                ValueAnimator valueAnimator = tripPoiHeadGuideWidget.e;
                if (valueAnimator != null) {
                    valueAnimator.addUpdateListener(new AUListenerS192S0100000_4(tripPoiHeadGuideWidget, 135));
                }
                ValueAnimator valueAnimator2 = tripPoiHeadGuideWidget.e;
                if (valueAnimator2 != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.08ME
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            tripPoiHeadGuideWidget.setVisibility(4);
                            TripPoiHeadGuideWidget tripPoiHeadGuideWidget2 = tripPoiHeadGuideWidget;
                            if (!tripPoiHeadGuideWidget2.g) {
                                tripPoiHeadGuideWidget2.g = true;
                                C08MF c08mf = tripPoiHeadGuideWidget2.f;
                                if (c08mf != null) {
                                    c08mf.LIZ();
                                }
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            tripPoiHeadGuideWidget.setVisibility(4);
                            TripPoiHeadGuideWidget tripPoiHeadGuideWidget2 = tripPoiHeadGuideWidget;
                            if (!tripPoiHeadGuideWidget2.g) {
                                tripPoiHeadGuideWidget2.g = true;
                                C08MF c08mf = tripPoiHeadGuideWidget2.f;
                                if (c08mf != null) {
                                    c08mf.LIZ();
                                }
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator3 = tripPoiHeadGuideWidget.e;
                if (valueAnimator3 != null) {
                    valueAnimator3.start();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "TripPoiHeadGuideWidget_<init>_endHandler");
        this.b = transmitHandler;
        setVisibility(4);
        setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(48)));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d29b5, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07x_res_0x7f0ab0cd);
        this.c = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07y_res_0x7f0ab0ce);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() : null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i - ((int) UIUtils.dip2Px(context, 78.0f));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08MH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(0);
                this.a.setAlpha(0.0f);
                LottieAnimationView lottieAnimationView = this.a.c;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("poi_trip_head_image_guide.json");
                }
                LottieAnimationView lottieAnimationView2 = this.a.c;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setRepeatMode(1);
                }
                LottieAnimationView lottieAnimationView3 = this.a.c;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setRepeatCount(-1);
                }
                LottieAnimationView lottieAnimationView4 = this.a.c;
                if (lottieAnimationView4 != null) {
                    lottieAnimationView4.resumeAnimation();
                }
                this.a.d = ValueAnimator.ofFloat(0.0f, 1.0f);
                ValueAnimator valueAnimator = this.a.d;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(500L);
                }
                TripPoiHeadGuideWidget tripPoiHeadGuideWidget = this.a;
                ValueAnimator valueAnimator2 = tripPoiHeadGuideWidget.d;
                if (valueAnimator2 != null) {
                    valueAnimator2.addUpdateListener(new AUListenerS192S0100000_4(tripPoiHeadGuideWidget, 134));
                }
                ValueAnimator valueAnimator3 = this.a.d;
                if (valueAnimator3 != null) {
                    valueAnimator3.start();
                }
                this.a.b.sendEmptyMessageDelayed(0, 2000L);
            }
        });
    }
}
