package com.ss.android.ugc.aweme.hamlet.impl.debugBall;

import X.C0XNL;
import X.C901503Xm;
import X.RunnableC346240Db1;
import Y.AUListenerS0S0204000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.FloatLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class FloatLayout extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public final Lazy a;
    public final Lazy b;
    public final RunnableC346240Db1 c;
    public WindowManager.LayoutParams d;
    public float e;
    public float f;
    public float g;
    public float h;
    public boolean i;

    public final WindowManager.LayoutParams getWindowParams() {
        return this.d;
    }

    private final int getStatusBarHeight() {
        return ((Number) this.b.getValue()).intValue();
    }

    public final WindowManager getWindowManager() {
        return (WindowManager) this.a.getValue();
    }

    public final void setWindowParams(WindowManager.LayoutParams layoutParams) {
        this.d = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Db1] */
    public FloatLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 1072));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 1071));
        this.c = new Runnable() { // from class: X.0Db1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setAlpha(0.5f);
            }
        };
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        int iLIZ;
        WindowManager.LayoutParams layoutParams;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        boolean z = false;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.i = false;
                this.g = motionEvent.getX();
                this.h = motionEvent.getY();
                this.e = motionEvent.getRawX();
                this.f = motionEvent.getRawY();
                setAlpha(1.0f);
                TimonTransmit.android_view_View_removeCallbacks(this, this.c);
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    if (isShown()) {
                        if (!this.i) {
                            float rawY = motionEvent.getRawY() - this.f;
                            float rawX = motionEvent.getRawX() - this.e;
                            if ((rawY * rawY) + (rawX * rawX) > 160.0f) {
                                this.i = true;
                            }
                        }
                        if (this.i && (layoutParams = this.d) != null) {
                            layoutParams.x = (int) (motionEvent.getRawX() - this.g);
                            layoutParams.y = (int) ((motionEvent.getRawY() - getStatusBarHeight()) - this.h);
                            getWindowManager().updateViewLayout(this, layoutParams);
                        }
                    }
                } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                    if (this.i) {
                        if (this.d != null) {
                            if (motionEvent.getRawX() - this.g > UIUtils.getScreenWidth(getContext()) / 2) {
                                iLIZ = (UIUtils.getScreenWidth(getContext()) - getMeasuredWidth()) - C901503Xm.LIZ(10);
                            } else {
                                iLIZ = C901503Xm.LIZ(10);
                            }
                            int rawY2 = (int) ((motionEvent.getRawY() - getStatusBarHeight()) - this.h);
                            WindowManager.LayoutParams layoutParams2 = this.d;
                            if (layoutParams2 != null) {
                                int i = layoutParams2.x;
                                int i2 = layoutParams2.y;
                                ValueAnimator duration = ValueAnimator.ofInt(0, 1).setDuration(250L);
                                duration.addUpdateListener(new AUListenerS0S0204000_7(layoutParams2, iLIZ, i, rawY2, i2, this, 1));
                                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0Db0
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        FloatLayout floatLayout = this.a;
                                        TimonTransmit.android_view_View_postDelayed(floatLayout, floatLayout.c, 2000L);
                                    }
                                });
                                duration.start();
                            }
                        }
                    } else {
                        TimonTransmit.android_view_View_postDelayed(this, this.c, 2000L);
                    }
                }
            }
        }
        if (this.i || super.onTouchEvent(motionEvent)) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.FloatLayout", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_FloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
