package com.bytedance.live.photoviewer.transition;

import X.C0XNL;
import X.C846740X3l;
import X.InterfaceC832290We8;
import X.InterfaceC832300We9;
import X.InterfaceC846790X3q;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class TransitionLayout extends FrameLayout implements InterfaceC846790X3q<C846740X3l>, InterfaceC832300We9 {
    public Rect a;
    public final Rect b;
    public final Rect c;
    public final RectF d;
    public final Matrix e;
    public View f;
    public ViewGroup.LayoutParams g;
    public final FrameLayout.LayoutParams h;
    public final ValueAnimator i;
    public final C846740X3l j;
    public int k;
    public InterfaceC832300We9 l;

    /* renamed from: m, reason: collision with root package name */
    public final ValueAnimator f7895m;
    public final LinkedHashSet<InterfaceC832290We8> n;
    public float o;
    public float p;

    public final float getEps() {
        return this.p;
    }

    private final float getDragFactor() {
        float f = this.j.f;
        if (f > 0) {
            return 1 - RangesKt___RangesKt.coerceAtMost(f / 1300, 0.95f);
        }
        return 1.0f;
    }

    public final View LIZIZ() {
        if (getChildCount() < 2) {
            if (this.f == null) {
                this.f = getChildAt(0);
            }
            return this.f;
        }
        throw new IllegalStateException("only allow one child view");
    }

    @Override // X.InterfaceC846790X3q
    public final void onGestureBegin(C846740X3l c846740X3l) {
        this.k = -1;
    }

    public final void setEps(float f) {
        this.p = f;
    }

    @Override // X.InterfaceC832300We9
    public final void LIZ(InterfaceC832290We8 interfaceC832290We8) {
        this.n.add(interfaceC832290We8);
        InterfaceC832300We9 interfaceC832300We9 = this.l;
        if (interfaceC832300We9 != null) {
            interfaceC832300We9.LIZ(interfaceC832290We8);
        }
    }

    @Override // X.InterfaceC832300We9
    public final void LIZJ(InterfaceC832290We8 interfaceC832290We8) {
        this.n.remove(interfaceC832290We8);
        InterfaceC832300We9 interfaceC832300We9 = this.l;
        if (interfaceC832300We9 != null) {
            interfaceC832300We9.LIZJ(interfaceC832290We8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.i.isRunning()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setDelegateDragTransitionView(InterfaceC832300We9 interfaceC832300We9) {
        this.l = interfaceC832300We9;
        Iterator<InterfaceC832290We8> it = this.n.iterator();
        while (it.hasNext()) {
            InterfaceC832290We8 next = it.next();
            InterfaceC832300We9 interfaceC832300We92 = this.l;
            if (interfaceC832300We92 != null) {
                interfaceC832300We92.LIZ(next);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.k == 3) {
            requestDisallowInterceptTouchEvent(true);
        }
        this.j.LIZIZ(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.photoviewer.tra53.TransitionLayout", "com_bytedance_live_photoviewer_transition_TransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = true;
        if (this.l == null) {
            if (motionEvent != null) {
                this.j.LIZIZ(motionEvent);
            }
            if (this.k == 3) {
                z = true;
            } else {
                z = false;
            }
            requestDisallowInterceptTouchEvent(z);
        }
        if (this.k != 3) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.photoviewer.tra53.TransitionLayout", "com_bytedance_live_photoviewer_transition_TransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC846790X3q
    public final void onGestureEnd(C846740X3l c846740X3l) {
        if (this.k == 3) {
            Iterator<InterfaceC832290We8> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.k);
            }
            float dragFactor = getDragFactor();
            this.o = dragFactor;
            if (dragFactor < this.p) {
                this.a.set(this.c);
                this.e.reset();
                this.e.postScale(0.0f, 0.0f, this.c.centerX(), this.c.centerY());
                this.d.set(this.b);
                this.e.mapRect(this.d);
                Rect rect = this.c;
                RectF rectF = this.d;
                rect.left = (int) rectF.left;
                rect.top = (int) rectF.top;
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                this.b.set(rect);
                this.k = 2;
                this.i.start();
                this.f7895m.start();
                return;
            }
            this.a.set(this.c);
            this.k = 1;
            this.i.start();
        }
    }

    @Override // X.InterfaceC846790X3q
    public final void onGestureUpdate(C846740X3l c846740X3l) {
        if (this.j.l == 4 && this.k != 3) {
            this.k = 3;
            Iterator<InterfaceC832290We8> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().onTransitionBegin(this.k);
            }
            View viewLIZIZ = LIZIZ();
            if (viewLIZIZ != null) {
                this.g = viewLIZIZ.getLayoutParams();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, this.h);
            }
        }
        if (this.k == 3) {
            this.e.reset();
            this.o = getDragFactor();
            Matrix matrix = this.e;
            C846740X3l c846740X3l2 = this.j;
            matrix.postTranslate(c846740X3l2.e, c846740X3l2.f);
            Matrix matrix2 = this.e;
            float f = this.o;
            matrix2.postScale(f, f, this.c.centerX(), this.c.centerY());
            this.d.set(this.b);
            this.e.mapRect(this.d);
            Rect rect = this.c;
            RectF rectF = this.d;
            rect.left = (int) rectF.left;
            rect.top = (int) rectF.top;
            rect.right = (int) rectF.right;
            rect.bottom = (int) rectF.bottom;
            View viewLIZIZ2 = LIZIZ();
            if (viewLIZIZ2 != null) {
                LIZLLL(this.c, viewLIZIZ2);
            }
            Iterator<InterfaceC832290We8> it2 = this.n.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChanged(this.k, this.o);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null && this.k == -1) {
            this.b.set(0, 0, viewLIZIZ.getMeasuredWidth(), viewLIZIZ.getMeasuredHeight());
        }
    }

    public final void LIZLLL(Rect rect, View view) {
        view.setX(rect.left);
        view.setY(rect.top);
        view.getLayoutParams().width = rect.width();
        view.getLayoutParams().height = rect.height();
        view.requestLayout();
    }

    public TransitionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new RectF();
        this.e = new Matrix();
        this.h = new FrameLayout.LayoutParams(0, 0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkExpressionValueIsNotNull(valueAnimatorOfFloat, "ValueAnimator.ofFloat(0f, 1f)");
        this.i = valueAnimatorOfFloat;
        C846740X3l c846740X3l = new C846740X3l();
        this.j = c846740X3l;
        this.k = -1;
        ValueAnimator alphaAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f7895m = alphaAnimator;
        this.n = new LinkedHashSet<>();
        this.o = 1.0f;
        AUListenerS205S0100000_20 aUListenerS205S0100000_20 = new AUListenerS205S0100000_20(this, 117);
        AUListenerS205S0100000_20 aUListenerS205S0100000_202 = new AUListenerS205S0100000_20(this, 116);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0We7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                onAnimationEnd(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Iterator<InterfaceC832290We8> it = this.a.n.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(this.a.k);
                }
                View viewLIZIZ = this.a.LIZIZ();
                if (viewLIZIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, this.a.g);
                }
                this.a.k = -1;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                View viewLIZIZ;
                Iterator<InterfaceC832290We8> it = this.a.n.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(this.a.k);
                }
                TransitionLayout transitionLayout = this.a;
                if (transitionLayout.k == 0 && (viewLIZIZ = transitionLayout.LIZIZ()) != null) {
                    transitionLayout.g = viewLIZIZ.getLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, transitionLayout.h);
                }
            }
        };
        if (!c846740X3l.c.contains(2)) {
            c846740X3l.c.add(2);
        }
        valueAnimatorOfFloat.addUpdateListener(aUListenerS205S0100000_202);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, animatorListener);
        valueAnimatorOfFloat.setDuration(250L);
        Intrinsics.checkExpressionValueIsNotNull(alphaAnimator, "alphaAnimator");
        alphaAnimator.setDuration(250L);
        alphaAnimator.addUpdateListener(aUListenerS205S0100000_20);
        c846740X3l.a = this;
        this.p = 0.7f;
    }
}
