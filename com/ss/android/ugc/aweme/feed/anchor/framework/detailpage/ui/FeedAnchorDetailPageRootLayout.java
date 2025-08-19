package com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class FeedAnchorDetailPageRootLayout extends FrameLayout {
    public float a;
    public float b;
    public final int c;
    public Function0<Unit> d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;

    public final Function0<Unit> getOnPanelClose() {
        return this.d;
    }

    public final boolean getShouldIntercept() {
        return this.e;
    }

    private final View getCoordinator() {
        return (View) this.g.getValue();
    }

    private final VelocityTracker getVelocityTracker() {
        return (VelocityTracker) this.f.getValue();
    }

    public final void setOnPanelClose(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.d = function0;
    }

    public final void setShouldIntercept(boolean z) {
        if (!z) {
            getVelocityTracker().clear();
        }
        this.e = z;
    }

    public final void LIZ(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 3) {
            getVelocityTracker().clear();
        }
        getVelocityTracker().addMovement(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent != null) {
            if (motionEvent.getActionMasked() == 0) {
                this.a = motionEvent.getX();
                this.b = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 3) {
                this.a = 0.0f;
                this.b = 0.0f;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (!this.e) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            LIZ(motionEvent);
            zOnInterceptTouchEvent = true;
            if (motionEvent == null || motionEvent.getActionMasked() != 2 || motionEvent.getX() - this.a <= Math.abs(motionEvent.getY() - this.b) || motionEvent.getX() - this.a <= this.c) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.det41.ui.FeedAnchorDetailPageRootLayout", "com_ss_android_ugc_aweme_feed_anchor_framework_detailpage_ui_FeedAnchorDetailPageRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (!this.e) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            LIZ(motionEvent);
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
                if (numValueOf.intValue() == 1) {
                    getVelocityTracker().computeCurrentVelocity(1000);
                    if ((motionEvent.getX() - this.a) + (getVelocityTracker().getXVelocity() * 0.1d) > getWidth() / 2) {
                        ViewPropertyAnimator viewPropertyAnimatorTranslationX = getCoordinator().animate().translationX(getWidth());
                        viewPropertyAnimatorTranslationX.setListener(new AnimatorListenerAdapter() { // from class: X.0O9D
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.getOnPanelClose().invoke();
                            }
                        });
                        viewPropertyAnimatorTranslationX.setDuration(260L);
                        viewPropertyAnimatorTranslationX.start();
                    } else {
                        ViewPropertyAnimator viewPropertyAnimatorTranslationX2 = getCoordinator().animate().translationX(0.0f);
                        viewPropertyAnimatorTranslationX2.setDuration(260L);
                        viewPropertyAnimatorTranslationX2.start();
                    }
                } else {
                    if (numValueOf.intValue() == 2) {
                        getCoordinator().setTranslationX(RangesKt___RangesKt.coerceAtLeast(motionEvent.getX() - this.a, 0.0f));
                    }
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                }
                zOnTouchEvent = true;
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.det41.ui.FeedAnchorDetailPageRootLayout", "com_ss_android_ugc_aweme_feed_anchor_framework_detailpage_ui_FeedAnchorDetailPageRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAnchorDetailPageRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
        this.d = AFLambdaS311S0000000_14.get$arr$(599);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(600));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 911));
    }
}
