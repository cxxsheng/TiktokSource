package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui;

import X.C0XNL;
import X.C1FJ0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public abstract class BaseTabStageView extends RelativeLayout {
    public final BaseEntranceConfig a;
    public long b;
    public final Lazy c;
    public AnimatorSet d;
    public AnimatorSet e;

    public abstract boolean LIZ();

    public void LIZJ(C1FJ0 disappear, C1FJ0 appear) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
    }

    public abstract void LJFF(Function0<Unit> function0);

    public abstract void LJI(Function0<Unit> function0);

    public final long getBaseAnimatorDuration() {
        return this.b;
    }

    public BaseEntranceConfig getConfig() {
        return this.a;
    }

    public final float getBaseViewAlpha() {
        return ((Number) this.c.getValue()).floatValue();
    }

    public void LIZIZ() {
        ALog.d("BaseTabStageView", "cancelAnimation");
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.d = null;
        this.e = null;
    }

    public final void setBaseAnimatorDuration(long j) {
        this.b = j;
    }

    public final void LJIIIIZZ(Function0<Unit> function0) {
        if (LIZ()) {
            LJI(new ALambdaS545S0200000_20(this, (BaseTabStageView) function0, (Function0<Unit>) 36));
        } else {
            LJ(function0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.ent.bot34.ui.BaseTabStageView", "com_ss_android_ugc_aweme_c2recommend_entrance_bottomtab_ui_BaseTabStageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(final Function0<Unit> function0) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(this.b);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(this.b);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "alpha", 0.0f, getBaseViewAlpha());
        objectAnimatorOfFloat3.setDuration(this.b);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0XaU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                booleanRef.element = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.setAlpha(0.0f);
                this.a.setScaleX(0.0f);
                this.a.setScaleY(0.0f);
                this.a.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (booleanRef.element) {
                    return;
                }
                BaseTabStageView baseTabStageView = this;
                baseTabStageView.d = null;
                this.a.setAlpha(baseTabStageView.getBaseViewAlpha());
                this.a.setScaleX(1.0f);
                this.a.setScaleY(1.0f);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet.start();
        this.d = animatorSet;
    }

    public final void LJ(final Function0<Unit> function0) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.b);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(this.b);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "alpha", getBaseViewAlpha(), 0.0f);
        objectAnimatorOfFloat3.setDuration(this.b);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0XaV
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                booleanRef.element = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.setAlpha(this.getBaseViewAlpha());
                this.a.setScaleX(1.0f);
                this.a.setScaleY(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (booleanRef.element) {
                    return;
                }
                this.e = null;
                this.a.setAlpha(0.0f);
                this.a.setScaleX(0.0f);
                this.a.setScaleY(0.0f);
                this.a.setVisibility(8);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet.start();
        this.e = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTabStageView(Context context, BaseEntranceConfig config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = 200L;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(180));
    }

    public final void LJII(Function0<Unit> function0, C1FJ0 disappear, C1FJ0 appear) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        LIZJ(disappear, appear);
        if (LIZ()) {
            LIZLLL(new ALambdaS545S0200000_20(this, (BaseTabStageView) function0, (Function0<Unit>) 35));
        } else {
            LIZLLL(function0);
        }
    }
}
