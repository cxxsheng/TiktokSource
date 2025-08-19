package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui;

import X.C0XNL;
import X.C507860Jp7;
import X.C782350Ufm;
import X.InterpolatorC300840Bjz;
import Y.AUListenerS0S0104000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.DoubleCardEntranceConfig;
import com.ss.android.ugc.aweme.homepage.ui.view.antiburn.AntiBurnDuxImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DoubleCardEntranceStageView extends BaseTabStageView {
    public final DoubleCardEntranceConfig f;
    public final boolean g;
    public final AntiBurnDuxImageView h;
    public final AntiBurnDuxImageView i;
    public final float j;
    public ValueAnimator k;
    public ValueAnimator l;

    public final float getBackCardRotate() {
        return -12.0f;
    }

    public final float getFontCardRotate() {
        return 6.0f;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public DoubleCardEntranceConfig getConfig() {
        return this.f;
    }

    private final float getBackCardXOffset() {
        return -getFontCardXOffset();
    }

    private final float getBackCardYOffset() {
        return -getFontCardYOffset();
    }

    private final float getFontCardXOffset() {
        float f;
        float f2;
        if (this.g) {
            f = this.j * 2.0f;
            f2 = 16.0f;
        } else {
            f = this.j * 5.0f;
            f2 = 24.0f;
        }
        return f / f2;
    }

    private final float getFontCardYOffset() {
        float f;
        float f2;
        if (this.g) {
            f = (-this.j) * 1.0f;
            f2 = 16.0f;
        } else {
            f = (-this.j) * 2.0f;
            f2 = 24.0f;
        }
        return f / f2;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final boolean LIZ() {
        Integer num = getConfig().LJIIJ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LIZIZ() {
        ALog.d("DoubleCardEntranceStageView", "cancelAnimation");
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.l;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.k = null;
        this.l = null;
        super.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.ent.bot34.ui.DoubleCardEntranceStageView", "com_ss_android_ugc_aweme_c2recommend_entrance_bottomtab_ui_DoubleCardEntranceStageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJFF(final Function0<Unit> function0) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getFontCardXOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getFontCardYOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getBackCardXOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getBackCardYOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.17f, 0.17f, 0.67f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0104000_20(this, iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4, 0));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0XaS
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
                if (!booleanRef.element) {
                    Function0 function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.k = null;
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07um
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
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
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                booleanRef.element = true;
            }
        });
        valueAnimatorOfFloat.start();
        this.k = valueAnimatorOfFloat;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJI(final Function0<Unit> function0) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getFontCardXOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getFontCardYOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getBackCardXOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getBackCardYOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.17f, 0.17f, 0.67f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0104000_20(this, iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4, 1));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0XaT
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
                if (!booleanRef.element) {
                    Function0 function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.l = null;
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07un
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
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
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                booleanRef.element = true;
            }
        });
        valueAnimatorOfFloat.start();
        this.l = valueAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DoubleCardEntranceStageView(Context context, DoubleCardEntranceConfig config, boolean z) {
        float f;
        int iRoundToInt;
        boolean zBooleanValue;
        LifecycleOwner lifecycleOwner;
        IHomeBottomTabAbility bottomTabAbility;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        C782350Ufm viewModel2;
        MutableLiveData<Boolean> mutableLiveData2;
        Boolean value;
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = config;
        this.g = z;
        setBaseAnimatorDuration(100L);
        if (z) {
            f = 16.0f;
        } else {
            f = 24.0f;
        }
        this.j = f;
        if (z) {
            iRoundToInt = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 5) / 4;
        } else {
            iRoundToInt = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 4) / 3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(iRoundToInt, iRoundToInt));
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel2 = bottomTabAbility2.getViewModel()) != null && (mutableLiveData2 = viewModel2.a) != null && (value = mutableLiveData2.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AntiBurnDuxImageView antiBurnDuxImageView = new AntiBurnDuxImageView(context, null, 6, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(antiBurnDuxImageView, layoutParams);
        antiBurnDuxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        antiBurnDuxImageView.setAlpha(0.3f);
        if (zBooleanValue) {
            antiBurnDuxImageView.setImageDrawable(getConfig().LJIILIIL);
        } else {
            antiBurnDuxImageView.setImageDrawable(getConfig().LJIILJJIL);
        }
        this.i = antiBurnDuxImageView;
        addView(antiBurnDuxImageView);
        AntiBurnDuxImageView antiBurnDuxImageView2 = new AntiBurnDuxImageView(context, null, 6, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(antiBurnDuxImageView2, layoutParams2);
        antiBurnDuxImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (zBooleanValue) {
            antiBurnDuxImageView2.setImageDrawable(getConfig().LJIIJJI);
        } else {
            antiBurnDuxImageView2.setImageDrawable(getConfig().LJIIL);
        }
        this.h = antiBurnDuxImageView2;
        addView(antiBurnDuxImageView2);
        if (!LIZ()) {
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getFontCardXOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getFontCardYOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getBackCardXOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getBackCardYOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            antiBurnDuxImageView2.setTranslationX(iRoundToInt2);
            antiBurnDuxImageView2.setTranslationY(iRoundToInt3);
            antiBurnDuxImageView2.setRotation(getFontCardRotate());
            antiBurnDuxImageView.setTranslationX(iRoundToInt4);
            antiBurnDuxImageView.setTranslationY(iRoundToInt5);
            antiBurnDuxImageView.setRotation(getBackCardRotate());
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(lifecycleOwner, new C507860Jp7(new ALambdaS904S0100000_20(this, 104)));
        }
    }
}
