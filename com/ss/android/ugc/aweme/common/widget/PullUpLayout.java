package com.ss.android.ugc.aweme.common.widget;

import X.InterfaceC763780Tqv;
import X.InterfaceC839100Wp7;
import X.InterfaceC839110Wp8;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class PullUpLayout extends FrameLayout {
    public final Context a;
    public float b;
    public View c;
    public InterfaceC839100Wp7 d;
    public VelocityTracker e;
    public final boolean f;
    public ObjectAnimator g;
    public InterfaceC763780Tqv h;

    public void setAnimationListener(InterfaceC839110Wp8 interfaceC839110Wp8) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = VelocityTracker.obtain();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VelocityTracker velocityTracker = this.e;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.e.recycle();
            this.e = null;
        }
    }

    public final void LIZIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, "translationY", this.c.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public void setInternalTouchEventListener(InterfaceC763780Tqv interfaceC763780Tqv) {
        this.h = interfaceC763780Tqv;
    }

    public void setPullUpListener(InterfaceC839100Wp7 interfaceC839100Wp7) {
        this.d = interfaceC839100Wp7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC763780Tqv interfaceC763780Tqv = this.h;
        if (interfaceC763780Tqv != null) {
            interfaceC763780Tqv.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            if (r0 != 0) goto L18
            float r0 = r7.getY()
            r6.b = r0
        Lc:
            r0 = 0
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L5c
            boolean r5 = r0.booleanValue()
            goto L38
        L18:
            int r1 = r7.getAction()
            r0 = 2
            if (r1 != r0) goto Lc
            float r1 = r6.b
            float r0 = r7.getY()
            float r1 = r1 - r0
            android.content.Context r0 = r6.a
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lc
            boolean r0 = r6.f
            goto Ld
        L38:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L5b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L5b
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L4f
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L4f
            return r5
        L4f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com.w.PullUpLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_common_widget_PullUpLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5b:
            return r5
        L5c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.PullUpLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.e
            r0.addMovement(r7)
            int r0 = r7.getAction()
            if (r0 != 0) goto L11
            float r0 = r7.getY()
            r6.b = r0
        L11:
            int r2 = r7.getAction()
            r0 = 2
            r3 = 0
            r1 = 1
            if (r2 != r0) goto L4b
            android.view.View r0 = r6.c
            r2 = 0
            if (r0 == 0) goto L27
            float r0 = r0.getTranslationY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L2d
        L27:
            boolean r0 = r6.onInterceptTouchEvent(r7)
            if (r0 == 0) goto L40
        L2d:
            float r1 = r7.getY()
            float r0 = r6.b
            float r1 = r1 - r0
            float r0 = java.lang.Math.min(r2, r1)
            int r0 = (int) r0
            android.view.View r1 = r6.c
            float r0 = (float) r0
            r1.setTranslationY(r0)
        L3f:
            r3 = 1
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L94
            boolean r5 = r0.booleanValue()
            goto L75
        L4b:
            int r0 = r7.getAction()
            if (r0 != r1) goto L3f
            android.view.View r0 = r6.c
            float r2 = r0.getTranslationY()
            android.view.View r0 = r6.c
            float r1 = r0.getTranslationY()
            android.view.View r0 = r6.c
            int r0 = r0.getHeight()
            float r0 = (float) r0
            float r1 = r1 / r0
            float r1 = java.lang.Math.abs(r1)
            r0 = 1050253722(0x3e99999a, float:0.3)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L71
            r3 = 1
        L71:
            r6.LIZ(r2, r3)
            goto L3f
        L75:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L87
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L93
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L87
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L93
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L87
            return r5
        L87:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com.w.PullUpLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_common_widget_PullUpLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L93:
            return r5
        L94:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.PullUpLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PullUpLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f = true;
        this.a = context;
        this.e = VelocityTracker.obtain();
    }

    public final void LIZ(float f, final boolean z) {
        long jAbs;
        if (this.c != null) {
            this.e.computeCurrentVelocity(2);
            long jAbs2 = 300;
            if (z) {
                if (this.e.getYVelocity() != 0.0f) {
                    jAbs = (long) ((this.c.getHeight() + f) / Math.abs(this.e.getYVelocity()));
                } else {
                    jAbs = 300;
                }
                this.g = ObjectAnimator.ofFloat(this.c, "translationY", f, -r8.getHeight());
            } else {
                if (this.e.getYVelocity() != 0.0f) {
                    jAbs = (long) (f / Math.abs(this.e.getYVelocity()));
                } else {
                    jAbs = 300;
                }
                this.g = ObjectAnimator.ofFloat(this.c, "translationY", f, 0.0f);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            if (Math.abs(jAbs) <= 300) {
                jAbs2 = Math.abs(jAbs);
            }
            animatorSet.setDuration(jAbs2);
            animatorSet.play(this.g);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Wp6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.b.getClass();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    this.b.getClass();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.b.getClass();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    InterfaceC839100Wp7 interfaceC839100Wp7 = this.b.d;
                    if (interfaceC839100Wp7 != null) {
                        if (z) {
                            interfaceC839100Wp7.LIZIZ();
                        } else {
                            interfaceC839100Wp7.LIZ();
                        }
                    }
                    this.b.getClass();
                }
            });
            animatorSet.start();
        }
    }
}
