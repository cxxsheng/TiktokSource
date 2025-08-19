package com.minigame.merge.miniapp.business.gamegift;

import X.C0XNL;
import X.C1365280lWV;
import X.C1365340lWb;
import X.CountDownTimerC1365350lWc;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.gamegift.FloatBallLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class FloatBallLayout extends RelativeLayout {
    public static final /* synthetic */ int u = 0;
    public final String a;
    public ConstraintLayout b;
    public View c;
    public LinearLayout d;
    public TextView e;
    public TextView f;
    public TextView g;
    public View h;
    public ImageView i;
    public ImageView j;
    public ImageView k;
    public C1365340lWb l;

    /* renamed from: m, reason: collision with root package name */
    public FloatBallStatus f8292m;
    public volatile boolean n;
    public volatile boolean o;
    public CountDownTimerC1365350lWc p;
    public long q;
    public Animator r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f8293t;

    public enum FloatBallStatus {
        LEFT(-1),
        RIGHT(1);

        public final int direction;

        public final int getDirection() {
            return this.direction;
        }

        FloatBallStatus(int i) {
            this.direction = i;
        }
    }

    public final long getCountDownTime() {
        return this.q;
    }

    public final int getPlaceHolderImg() {
        C1365340lWb c1365340lWb = this.l;
        if (c1365340lWb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
            c1365340lWb = null;
        }
        if (c1365340lWb.LJ) {
            return R.drawable.__res_0x7f084891;
        }
        return R.drawable.__res_0x7f08488e;
    }

    public final void setCountDownTime(long j) {
        this.q = j;
    }

    public final void LIZIZ(Animator animator) {
        synchronized (this.f8293t) {
            if (Intrinsics.areEqual(this.r, animator)) {
                Animator animator2 = this.s;
                this.r = animator2;
                this.s = null;
                if (animator2 != null) {
                    animator2.start();
                }
            }
        }
    }

    public final void LJ(final Function0<Unit> function0) {
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lWh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.setVisibility(8);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                FloatBallLayout floatBallLayout = this;
                ObjectAnimator alphaHideAnim = objectAnimatorOfFloat;
                Intrinsics.checkNotNullExpressionValue(alphaHideAnim, "alphaHideAnim");
                floatBallLayout.LIZIZ(alphaHideAnim);
            }
        });
        LJFF(objectAnimatorOfFloat);
    }

    public final void LJFF(Animator animator) {
        synchronized (this.f8293t) {
            if (this.r == null) {
                this.r = animator;
                animator.start();
            } else {
                this.s = animator;
            }
        }
    }

    public static String LIZLLL(long j) {
        long j2 = j / 1000;
        long j3 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((j2 / j3) % j3), Long.valueOf(j2 % j3)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void LIZ(final Function0<Unit> attachedCallback) {
        int width;
        Intrinsics.checkNotNullParameter(attachedCallback, "attachedCallback");
        if (this.f8292m == FloatBallStatus.RIGHT) {
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            width = ((View) parent).getWidth();
        } else {
            width = -getWidth();
        }
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "x", width);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07sY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FloatBallLayout$attachToEdgeWithAnim$1_onAnimationEnd");
                final FloatBallLayout floatBallLayout = this;
                final Function0<Unit> function0 = attachedCallback;
                final ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0lWR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iDp2px;
                        ImageView imageView = floatBallLayout.j;
                        View view = null;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("giftWidgetIcon");
                            imageView = null;
                        }
                        imageView.setVisibility(4);
                        ImageView imageView2 = floatBallLayout.i;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                            imageView2 = null;
                        }
                        imageView2.setVisibility(4);
                        TextView textView = floatBallLayout.g;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                            textView = null;
                        }
                        textView.setVisibility(8);
                        View view2 = floatBallLayout.h;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                            view2 = null;
                        }
                        view2.setVisibility(8);
                        ImageView imageView3 = floatBallLayout.k;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
                            imageView3 = null;
                        }
                        imageView3.setVisibility(0);
                        View view3 = floatBallLayout.c;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bgView");
                        } else {
                            view = view3;
                        }
                        view.setBackgroundResource(R.drawable.__res_0x7f0845c2);
                        FloatBallLayout floatBallLayout2 = floatBallLayout;
                        if (floatBallLayout2.f8292m == FloatBallLayout.FloatBallStatus.RIGHT) {
                            Object parent2 = floatBallLayout2.getParent();
                            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                            iDp2px = ((View) parent2).getWidth() - DuxUnitExtensionKt.dp2px(18);
                        } else {
                            iDp2px = (-floatBallLayout2.getWidth()) + DuxUnitExtensionKt.dp2px(26);
                        }
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatBallLayout, "x", iDp2px);
                        final Function0<Unit> function02 = function0;
                        final FloatBallLayout floatBallLayout3 = floatBallLayout;
                        final ObjectAnimator objectAnimator2 = objectAnimator;
                        objectAnimatorOfFloat2.setDuration(270L);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lWT
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                function02.invoke();
                                floatBallLayout3.o = true;
                                FloatBallLayout floatBallLayout4 = floatBallLayout3;
                                ObjectAnimator attachAnim = objectAnimator2;
                                Intrinsics.checkNotNullExpressionValue(attachAnim, "attachAnim");
                                floatBallLayout4.LIZIZ(attachAnim);
                            }
                        });
                        objectAnimatorOfFloat2.start();
                    }
                }, 30L);
            }
        });
        LJFF(objectAnimatorOfFloat);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.flo31", "com_minigame_merge_miniapp_business_gamegift_FloatBallLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.view.View] */
    public final void setTipText(C1365340lWb c1365340lWb) {
        TextView textView = null;
        if (!c1365340lWb.LJ) {
            if (c1365340lWb.LIZLLL.length() == 0) {
                TextView textView2 = this.g;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                    textView2 = null;
                }
                textView2.setVisibility(4);
                ?? r0 = this.h;
                if (r0 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                } else {
                    textView = r0;
                }
                textView.setVisibility(4);
                return;
            }
            TextView textView3 = this.g;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
            } else {
                textView = textView3;
            }
            textView.setText(c1365340lWb.LIZLLL);
            return;
        }
        try {
            TextView textView4 = this.g;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                textView4 = null;
            }
            textView4.setText(LIZLLL(Long.parseLong(c1365340lWb.LIZLLL)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.flo31", "setip1te", "java/lang/Exception", ProfileManager.VERSION);
            TextView textView5 = this.g;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
            } else {
                textView = textView5;
            }
            textView.setText("");
        }
    }

    public final void LJII(FloatBallStatus to) {
        Intrinsics.checkNotNullParameter(to, "to");
        if (this.f8292m == to) {
            return;
        }
        int i = C1365280lWV.LIZ[to.ordinal()];
        LinearLayout linearLayout = null;
        if (i != 1) {
            if (i == 2) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.LJ(R.layout.__res_0x7f0d2485, getContext());
                ConstraintLayout constraintLayout = this.b;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                    constraintLayout = null;
                }
                constraintSet.applyTo(constraintLayout);
                ImageView imageView = this.k;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
                    imageView = null;
                }
                imageView.setImageResource(R.drawable.__res_0x7f0845c0);
                LinearLayout linearLayout2 = this.d;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                    linearLayout2 = null;
                }
                linearLayout2.setGravity(8388611);
                LinearLayout linearLayout3 = this.d;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                } else {
                    linearLayout = linearLayout3;
                }
                linearLayout.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(16), 0);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 8388611;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
                setTranslationX(DuxUnitExtensionKt.dp2px(8.0f));
            }
        } else {
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.LJ(R.layout.__res_0x7f0d2486, getContext());
            ConstraintLayout constraintLayout2 = this.b;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                constraintLayout2 = null;
            }
            constraintSet2.applyTo(constraintLayout2);
            ImageView imageView2 = this.k;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f0845bf);
            LinearLayout linearLayout4 = this.d;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                linearLayout4 = null;
            }
            linearLayout4.setGravity(8388613);
            LinearLayout linearLayout5 = this.d;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
            } else {
                linearLayout = linearLayout5;
            }
            linearLayout.setPadding(DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(4), 0);
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.gravity = 8388613;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams4);
            setTranslationX(0.0f);
        }
        this.f8292m = to;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "GameGiftNewServiceImpl_FloatBallLayout";
        this.f8292m = FloatBallStatus.RIGHT;
        this.n = true;
        this.f8293t = new Object();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lWc, android.os.CountDownTimer, java.lang.Object] */
    public final void LJI(C1365340lWb c1365340lWb, final Function0<Unit> function0) throws NumberFormatException {
        if (c1365340lWb.LJ) {
            final long j = Long.parseLong(c1365340lWb.LIZLLL);
            CountDownTimerC1365350lWc countDownTimerC1365350lWc = this.p;
            if (countDownTimerC1365350lWc != null) {
                countDownTimerC1365350lWc.cancel();
            }
            ?? r0 = new CountDownTimer(j) { // from class: X.0lWc
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        function0.invoke();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    TextView textView = this.g;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                        textView = null;
                    }
                    this.getClass();
                    textView.setText(FloatBallLayout.LIZLLL(j2));
                    this.setCountDownTime(j2);
                }
            };
            this.p = r0;
            CallbackContextCarrier.captureAndSet(r0);
            r0.start();
            return;
        }
        CountDownTimerC1365350lWc countDownTimerC1365350lWc2 = this.p;
        if (countDownTimerC1365350lWc2 != null) {
            countDownTimerC1365350lWc2.cancel();
        }
        this.p = null;
    }

    public final void LIZJ(C1365340lWb initInfo, final Function0<Unit> countDownOverCallback) {
        long j;
        float f;
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        Intrinsics.checkNotNullParameter(countDownOverCallback, "countDownOverCallback");
        BdpLogger.d(this.a, "enterWithAnim start... ");
        this.l = initInfo;
        ImageView imageView = null;
        if (initInfo.LJ) {
            C1365340lWb c1365340lWb = this.l;
            if (c1365340lWb == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                c1365340lWb = null;
            }
            j = Long.parseLong(c1365340lWb.LIZLLL);
        } else {
            j = 0;
        }
        this.q = j;
        this.n = false;
        final float translationX = getTranslationX();
        C1365340lWb c1365340lWb2 = this.l;
        if (c1365340lWb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
            c1365340lWb2 = null;
        }
        if (c1365340lWb2.LJFF) {
            f = 180.0f;
        } else {
            f = 60.0f;
        }
        setTranslationX((DuxUnitExtensionKt.dp2px(f) * this.f8292m.getDirection()) + translationX);
        setAlpha(0.0f);
        C1365340lWb c1365340lWb3 = this.l;
        if (c1365340lWb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
            c1365340lWb3 = null;
        }
        if (!c1365340lWb3.LJFF) {
            BdpLogger.d(this.a, "enterWithAnim isShowWithTitle is false... ");
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            TextView textView = this.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                textView = null;
            }
            textView.setVisibility(0);
            View view = this.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                view = null;
            }
            view.setVisibility(0);
            C1365340lWb c1365340lWb4 = this.l;
            if (c1365340lWb4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                c1365340lWb4 = null;
            }
            setTipText(c1365340lWb4);
        } else {
            BdpLogger.d(this.a, "enterWithAnim isShowWithTitle is true... ");
            LinearLayout linearLayout = this.d;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            TextView textView2 = this.e;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainTitleTextView");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.e;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainTitleTextView");
                textView3 = null;
            }
            textView3.setAlpha(1.0f);
            TextView textView4 = this.f;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitleTextView");
                textView4 = null;
            }
            textView4.setVisibility(0);
            TextView textView5 = this.f;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitleTextView");
                textView5 = null;
            }
            textView5.setAlpha(1.0f);
            TextView textView6 = this.g;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                textView6 = null;
            }
            textView6.setVisibility(8);
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                view2 = null;
            }
            view2.setVisibility(8);
            ImageView imageView3 = this.i;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                imageView3 = null;
            }
            imageView3.setVisibility(8);
        }
        ImageView imageView4 = this.k;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
            imageView4 = null;
        }
        imageView4.setVisibility(8);
        ImageView imageView5 = this.j;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftWidgetIcon");
            imageView5 = null;
        }
        imageView5.setVisibility(0);
        View view3 = this.c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgView");
            view3 = null;
        }
        view3.setBackgroundResource(R.drawable.__res_0x7f0845c1);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.minigame.merge.miniapp.business.gamegift.FloatBallLayout$enterWithAnim$animAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int width;
                BdpLogger.d(this.this$0.a, "animAction start... ");
                if (this.this$0.o) {
                    FloatBallLayout floatBallLayout = this.this$0;
                    if (floatBallLayout.f8292m == FloatBallLayout.FloatBallStatus.RIGHT) {
                        width = -(floatBallLayout.getWidth() - DuxUnitExtensionKt.dp2px(18));
                    } else {
                        width = floatBallLayout.getWidth() - DuxUnitExtensionKt.dp2px(18);
                    }
                } else {
                    width = 0;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.this$0, "alpha", 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.this$0, "translationX", translationX + width);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(300L);
                final FloatBallLayout floatBallLayout2 = this.this$0;
                final Function0<Unit> function02 = countDownOverCallback;
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lWZ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        BdpLogger.d(floatBallLayout2.a, "onAnimationStart: ");
                        floatBallLayout2.setVisibility(0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) throws NumberFormatException {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        BdpLogger.d(floatBallLayout2.a, "onAnimationEnd: ");
                        C1365340lWb c1365340lWb5 = floatBallLayout2.l;
                        C1365340lWb c1365340lWb6 = null;
                        if (c1365340lWb5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                            c1365340lWb5 = null;
                        }
                        if (c1365340lWb5.LJFF) {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "FloatBallLayout$enterWithAnim$animAction$1$1_onAnimationEnd");
                            final FloatBallLayout floatBallLayout3 = floatBallLayout2;
                            final AnimatorSet animatorSet2 = animatorSet;
                            final Function0<Unit> function03 = function02;
                            Runnable runnable = new Runnable() { // from class: X.0lWW
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final FloatBallLayout floatBallLayout4 = floatBallLayout3;
                                    final AnimatorSet animatorSet3 = animatorSet2;
                                    final Function0<Unit> function04 = function03;
                                    int[] iArr = new int[2];
                                    LinearLayout linearLayout2 = floatBallLayout4.d;
                                    TextView textView7 = null;
                                    if (linearLayout2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                                        linearLayout2 = null;
                                    }
                                    iArr[0] = linearLayout2.getWidth();
                                    iArr[1] = 0;
                                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                                    valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(floatBallLayout4, 32));
                                    AnimatorSet animatorSet4 = new AnimatorSet();
                                    TextView textView8 = floatBallLayout4.g;
                                    if (textView8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                                        textView8 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView8, "alpha", 1.0f);
                                    View view4 = floatBallLayout4.h;
                                    if (view4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                                        view4 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f);
                                    ImageView imageView6 = floatBallLayout4.i;
                                    if (imageView6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                                        imageView6 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView6, "alpha", 1.0f);
                                    TextView textView9 = floatBallLayout4.e;
                                    if (textView9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mainTitleTextView");
                                        textView9 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView9, "alpha", 0.0f);
                                    TextView textView10 = floatBallLayout4.f;
                                    if (textView10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("subTitleTextView");
                                    } else {
                                        textView7 = textView10;
                                    }
                                    animatorSet4.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, ObjectAnimator.ofFloat(textView7, "alpha", 0.0f));
                                    animatorSet4.setDuration(200L);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0lWX
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) throws NumberFormatException {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            LinearLayout linearLayout3 = floatBallLayout4.d;
                                            C1365340lWb c1365340lWb7 = null;
                                            if (linearLayout3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                                                linearLayout3 = null;
                                            }
                                            linearLayout3.setVisibility(8);
                                            FloatBallLayout floatBallLayout5 = floatBallLayout4;
                                            C1365340lWb c1365340lWb8 = floatBallLayout5.l;
                                            if (c1365340lWb8 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                                                c1365340lWb8 = null;
                                            }
                                            floatBallLayout5.LJI(c1365340lWb8, function04);
                                            floatBallLayout4.n = true;
                                            floatBallLayout4.o = false;
                                            FloatBallLayout floatBallLayout6 = floatBallLayout4;
                                            C1365340lWb c1365340lWb9 = floatBallLayout6.l;
                                            if (c1365340lWb9 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                                            } else {
                                                c1365340lWb7 = c1365340lWb9;
                                            }
                                            floatBallLayout6.setTipText(c1365340lWb7);
                                            floatBallLayout4.LIZIZ(animatorSet3);
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            TextView textView11 = floatBallLayout4.g;
                                            ImageView imageView7 = null;
                                            if (textView11 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                                                textView11 = null;
                                            }
                                            textView11.setAlpha(0.0f);
                                            TextView textView12 = floatBallLayout4.g;
                                            if (textView12 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                                                textView12 = null;
                                            }
                                            textView12.setVisibility(0);
                                            View view5 = floatBallLayout4.h;
                                            if (view5 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                                                view5 = null;
                                            }
                                            view5.setAlpha(0.0f);
                                            View view6 = floatBallLayout4.h;
                                            if (view6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                                                view6 = null;
                                            }
                                            view6.setVisibility(0);
                                            FloatBallLayout floatBallLayout5 = floatBallLayout4;
                                            C1365340lWb c1365340lWb7 = floatBallLayout5.l;
                                            if (c1365340lWb7 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                                                c1365340lWb7 = null;
                                            }
                                            floatBallLayout5.setTipText(c1365340lWb7);
                                            ImageView imageView8 = floatBallLayout4.i;
                                            if (imageView8 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                                                imageView8 = null;
                                            }
                                            imageView8.setAlpha(0.0f);
                                            ImageView imageView9 = floatBallLayout4.i;
                                            if (imageView9 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                                            } else {
                                                imageView7 = imageView9;
                                            }
                                            imageView7.setVisibility(0);
                                        }
                                    });
                                    animatorSet4.start();
                                }
                            };
                            C1365340lWb c1365340lWb7 = floatBallLayout3.l;
                            if (c1365340lWb7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                            } else {
                                c1365340lWb6 = c1365340lWb7;
                            }
                            transmitHandler.postDelayed(runnable, c1365340lWb6.LJI);
                            return;
                        }
                        FloatBallLayout floatBallLayout4 = floatBallLayout2;
                        C1365340lWb c1365340lWb8 = floatBallLayout4.l;
                        if (c1365340lWb8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                            c1365340lWb8 = null;
                        }
                        floatBallLayout4.LJI(c1365340lWb8, function02);
                        floatBallLayout2.n = true;
                        floatBallLayout2.o = false;
                        FloatBallLayout floatBallLayout5 = floatBallLayout2;
                        C1365340lWb c1365340lWb9 = floatBallLayout5.l;
                        if (c1365340lWb9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
                        } else {
                            c1365340lWb6 = c1365340lWb9;
                        }
                        floatBallLayout5.setTipText(c1365340lWb6);
                        floatBallLayout2.LIZIZ(animatorSet);
                    }
                });
                this.this$0.LJFF(animatorSet);
                return Unit.INSTANCE;
            }
        };
        TextView textView7 = this.e;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainTitleTextView");
            textView7 = null;
        }
        C1365340lWb c1365340lWb5 = this.l;
        if (c1365340lWb5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
            c1365340lWb5 = null;
        }
        textView7.setText(c1365340lWb5.LIZIZ);
        TextView textView8 = this.f;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitleTextView");
            textView8 = null;
        }
        C1365340lWb c1365340lWb6 = this.l;
        if (c1365340lWb6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
            c1365340lWb6 = null;
        }
        textView8.setText(c1365340lWb6.LIZJ);
        C1365340lWb c1365340lWb7 = this.l;
        if (c1365340lWb7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curFloatBallInfo");
            c1365340lWb7 = null;
        }
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(c1365340lWb7.LIZ);
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0lWd
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
                BdpLogger.d(this.LIZ.a, "BdpLoadImageOptions success");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception exc) {
                String message;
                String str = this.LIZ.a;
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BdpLoadImageOptions onFail: ");
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.d(str, objArr);
            }
        });
        bdpLoadImageOptions.placeholder(getPlaceHolderImg());
        ImageView imageView6 = this.j;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftWidgetIcon");
        } else {
            imageView = imageView6;
        }
        bdpLoadImageOptions.into(imageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        function0.invoke();
    }
}
