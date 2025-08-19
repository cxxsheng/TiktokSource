package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch;

import X.C0XNL;
import X.InterfaceC1362390lRq;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.DoubleClickDiggLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class PinchStableView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public InterfaceC1362390lRq h;
    public final GestureDetector i;
    public final GestureDetector j;

    private final int getBtmBarHeight() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final ViewGroup getContentRoot() {
        return (ViewGroup) this.a.getValue();
    }

    private final int getDisplayWidth() {
        return getContentRoot().getWidth();
    }

    private final ViewGroup getGestureRoot() {
        return (ViewGroup) this.d.getValue();
    }

    private final ViewGroup getPinchBtmBar() {
        return (ViewGroup) this.c.getValue();
    }

    private final int getStatusHeight() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final ViewGroup getDisplayRoot() {
        return (ViewGroup) this.b.getValue();
    }

    public final int getTouchSlop() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final int getDisplayHeight() {
        return (getContentRoot().getHeight() - getBtmBarHeight()) - getStatusHeight();
    }

    public final void LJ() {
        DoubleClickDiggLayout doubleClickDiggLayout;
        View childAt = getGestureRoot().getChildAt(0);
        if ((childAt instanceof DoubleClickDiggLayout) && (doubleClickDiggLayout = (DoubleClickDiggLayout) childAt) != null) {
            doubleClickDiggLayout.LIZJ();
        }
    }

    public final void LIZ() {
        ViewGroup displayRoot = getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "<get-displayRoot>(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = -1;
            marginLayoutParams.width = -1;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = getBtmBarHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void setGestureListener(InterfaceC1362390lRq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void LJFF(boolean z) {
        float f;
        ViewGroup pinchBtmBar = getPinchBtmBar();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        pinchBtmBar.setAlpha(f);
        ViewGroup pinchBtmBar2 = getPinchBtmBar();
        Intrinsics.checkNotNullExpressionValue(pinchBtmBar2, "<get-pinchBtmBar>(...)");
        ViewExtentionKt.LIZIZ(pinchBtmBar2, z);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.i.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.pin17", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_PinchStableView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Object objCreateFailure;
        boolean zDispatchTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 5) {
            LJ();
        }
        try {
            if (this.j.onTouchEvent(ev)) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                super.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                zDispatchTouchEvent = true;
            } else {
                zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            }
            objCreateFailure = Boolean.valueOf(zDispatchTouchEvent);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.pin.pin17", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchStableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CommonUtilsKt.LJJIIZ(new ALambdaS860S0100000_29(this, 78));
        this.b = CommonUtilsKt.LJJIIZ(new ALambdaS860S0100000_29(this, 79));
        this.c = CommonUtilsKt.LJJIIZ(new ALambdaS860S0100000_29(this, 81));
        this.d = CommonUtilsKt.LJJIIZ(new ALambdaS860S0100000_29(this, 80));
        this.e = CommonUtilsKt.LJJIIZ(AFLambdaS327S0000000_29.get$arr$(145));
        this.f = CommonUtilsKt.LJJIIZ(AFLambdaS322S0000000_24.get$arr$(26));
        this.g = CommonUtilsKt.LJJIIZ(new ALambdaS835S0100000_4(context, 83));
        this.h = new InterfaceC1362390lRq() { // from class: X.0lRn
            @Override // X.InterfaceC1362390lRq
            public final boolean LJIJJ(String gesture) {
                Intrinsics.checkNotNullParameter(gesture, "gesture");
                return false;
            }
        };
        this.i = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.0lSV
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float y = e2.getY() - motionEvent.getY();
                float x = e2.getX() - motionEvent.getX();
                if (x <= 150.0f || y <= (-this.a.getTouchSlop()) || Math.abs(y) / x >= 1.0f) {
                    return false;
                }
                return this.a.h.LJIJJ("slide_right");
            }
        });
        this.j = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.0lSW
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                this.a.LJ();
                return false;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                String str;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float y = e2.getY() - motionEvent.getY();
                float x = e2.getX() - motionEvent.getX();
                if (Math.abs(y) <= 150.0f || Math.abs(x) / Math.abs(y) >= 1.0f) {
                    return false;
                }
                InterfaceC1362390lRq interfaceC1362390lRq = this.a.h;
                if (y > 0.0f) {
                    str = "pull_down";
                } else {
                    str = "pull_up";
                }
                return interfaceC1362390lRq.LJIJJ(str);
            }
        });
    }

    public final void LIZJ(int i, int i2, boolean z, Function0<Unit> onExitEnd) {
        Intrinsics.checkNotNullParameter(onExitEnd, "onExitEnd");
        int statusHeight = i2 - getStatusHeight();
        if (!z) {
            LIZ();
            setVisibility(8);
            LJFF(false);
            onExitEnd.invoke();
            return;
        }
        final ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29((Function0) onExitEnd, (Function0<Unit>) this, (PinchStableView) 11);
        AnimatorSet duration = new AnimatorSet().setDuration(250L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getDisplayHeight(), i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 23));
        AnimatorSet.Builder builderPlay = duration.play(valueAnimatorOfInt);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, statusHeight);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS213S0100000_29(this, 22));
        builderPlay.with(valueAnimatorOfInt2);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0lRl
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.LJFF(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.setVisibility(8);
                aLambdaS554S0200000_29.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.setVisibility(8);
                aLambdaS554S0200000_29.invoke();
            }
        });
        duration.start();
    }

    public final void LIZIZ(int i, int i2, boolean z, Function0<Unit> onEnterEnd) {
        Intrinsics.checkNotNullParameter(onEnterEnd, "onEnterEnd");
        setVisibility(0);
        if (!z) {
            LIZ();
            LJFF(true);
            onEnterEnd.invoke();
            return;
        }
        final ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29((Function0) onEnterEnd, (Function0<Unit>) this, (PinchStableView) 10);
        AnimatorSet duration = new AnimatorSet().setDuration(250L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, getDisplayHeight());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 21));
        AnimatorSet.Builder builderPlay = duration.play(valueAnimatorOfInt);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i2 - getStatusHeight(), 0);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS213S0100000_29(this, 20));
        builderPlay.with(valueAnimatorOfInt2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getPinchBtmBar(), "alpha", 0.0f, 1.0f);
        LJFF(true);
        builderPlay.with(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.03dJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                aLambdaS554S0200000_29.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                aLambdaS554S0200000_29.invoke();
            }
        });
        duration.start();
    }

    public final void LIZLLL(View view, int[] location, boolean z, Function0<Unit> onExitEnd) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(onExitEnd, "onExitEnd");
        int height = view.getHeight();
        int width = view.getWidth();
        int statusHeight = location[1] - getStatusHeight();
        int i = location[0];
        if (!z) {
            LIZ();
            setVisibility(8);
            LJFF(false);
            onExitEnd.invoke();
            return;
        }
        final ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29((Function0) onExitEnd, (Function0<Unit>) this, (PinchStableView) 12);
        AnimatorSet duration = new AnimatorSet().setDuration(250L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getDisplayHeight(), height);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 27));
        AnimatorSet.Builder builderPlay = duration.play(valueAnimatorOfInt);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(getDisplayWidth(), width);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS213S0100000_29(this, 24));
        builderPlay.with(valueAnimatorOfInt2);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt3.addUpdateListener(new AUListenerS213S0100000_29(this, 25));
        builderPlay.with(valueAnimatorOfInt3);
        ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(0, statusHeight);
        valueAnimatorOfInt4.addUpdateListener(new AUListenerS213S0100000_29(this, 26));
        builderPlay.with(valueAnimatorOfInt4);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0lRm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.LJFF(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.setVisibility(8);
                aLambdaS554S0200000_29.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.setVisibility(8);
                aLambdaS554S0200000_29.invoke();
            }
        });
        duration.start();
    }
}
