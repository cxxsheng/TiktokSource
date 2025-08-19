package com.ss.android.ugc.aweme.commercialize.views;

import X.AnonymousClass0459;
import X.C0XNL;
import X.C1069280dp5;
import X.C215289197c;
import X.InterfaceC215292197f;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AdHalfWebPageContainer extends AnonymousClass0459 {
    public InterfaceC215292197f b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public float i;
    public float j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9210m;
    public boolean n;
    public boolean o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdHalfWebPageContainer(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdHalfWebPageContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getNeedAdjustPositionX() {
        return this.d;
    }

    public final InterfaceC215292197f getScreenRectChangeObserver() {
        return this.b;
    }

    public final boolean getSkipDrawChild() {
        return this.o;
    }

    private final View getDecorView() {
        return (View) this.l.getValue();
    }

    public final boolean getCanCollapse() {
        if (this.f9210m && !this.n) {
            return true;
        }
        return false;
    }

    public final boolean getCanExpand() {
        if (this.f9210m && !this.n) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC215292197f interfaceC215292197f = this.b;
        if (interfaceC215292197f != null) {
            C215289197c.LIZJ(interfaceC215292197f);
            this.b = null;
        }
    }

    private final int getScreenHeight() {
        View decorView = getDecorView();
        if (decorView != null) {
            return decorView.getHeight();
        }
        return ScreenUtils.getScreenHeight(getContext());
    }

    public final void LIZ() {
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        setTranslationX(((C215289197c.LIZ(r1) - getWidth()) / 2.0f) - getLeft());
    }

    public final void LIZLLL() {
        if (this.f) {
            setZ(-1.0f);
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    public final void LJ() {
        setAlpha(0.0f);
        setVisibility(8);
        setTranslationX(getToTransX());
        setTranslationY(0.0f);
    }

    public final void LJII() {
        if (this.f) {
            setZ(0.0f);
            setVisibility(0);
        } else {
            setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            this.b = new InterfaceC215292197f() { // from class: X.195p
                @Override // X.InterfaceC215292197f
                public final void onChanged() {
                    if (this.LIZ.getNeedAdjustPositionX()) {
                        this.LIZ.LIZ();
                    }
                }
            };
        }
        InterfaceC215292197f interfaceC215292197f = this.b;
        if (interfaceC215292197f != null) {
            C215289197c.LIZIZ(interfaceC215292197f);
        }
    }

    private final float getToTransX() {
        int i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (C1069280dp5.LIZ(getContext())) {
            i = marginLayoutParams.width + marginLayoutParams.rightMargin;
        } else {
            i = -(marginLayoutParams.width + marginLayoutParams.leftMargin);
        }
        return i;
    }

    public final void setCollapsed(boolean z) {
        this.n = z;
    }

    public final void setExpanded(boolean z) {
        this.f9210m = z;
    }

    public final void setNeedAdjustPositionX(boolean z) {
        this.d = z;
    }

    public final void setScreenRectChangeObserver(InterfaceC215292197f interfaceC215292197f) {
        this.b = interfaceC215292197f;
    }

    public final void setUseZOrder(boolean z) {
        this.f = z;
    }

    public final void setInCleanMode(boolean z) {
        int i;
        this.e = z;
        if (z) {
            LIZLLL();
            i = 4;
        } else {
            LJII();
            i = 0;
        }
        setVisibility(i);
    }

    public final void LIZIZ(final Runnable runnable) {
        this.n = true;
        animate().translationY(getScreenHeight() - getTop()).withStartAction(new Runnable() { // from class: X.195w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = true;
            }
        }).withEndAction(new Runnable() { // from class: X.195o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = false;
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }).setDuration(400L).start();
    }

    @Override // X.AnonymousClass0459, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdHalfWebPageContainer", "com_ss_android_ugc_aweme_commercialize_views_AdHalfWebPageContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSkipAndInvalidate(boolean z) {
        if (this.o != z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set skip ");
            sb.append(z);
            sb.append(", this ");
            sb.append(hashCode());
            CrashlyticsWrapper.log(4, "AdHalfWeb", StringBuilderCache.release(sb));
            this.o = z;
            invalidate();
        }
    }

    public final void LJIIIIZZ(boolean z) {
        if (z) {
            animate().alpha(0.0f).translationY(UnitUtils.dp2px(15.0d)).withStartAction(new Runnable() { // from class: X.195q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = true;
                }
            }).setDuration(290L).withEndAction(new Runnable() { // from class: X.195m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AdHalfWebPageContainer adHalfWebPageContainer = this.a;
                    adHalfWebPageContainer.c = false;
                    adHalfWebPageContainer.LJ();
                }
            }).start();
        } else {
            animate().alpha(0.0f).translationX(getToTransX()).withStartAction(new Runnable() { // from class: X.195r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = true;
                }
            }).setDuration(200L).withEndAction(new Runnable() { // from class: X.195n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AdHalfWebPageContainer adHalfWebPageContainer = this.a;
                    adHalfWebPageContainer.c = false;
                    adHalfWebPageContainer.LJ();
                }
            }).start();
        }
    }

    public final void LJIIIZ(boolean z) {
        if (!this.e) {
            LJII();
        }
        if (z) {
            setTranslationX(0.0f);
            setTranslationY(UnitUtils.dp2px(15.0d));
            animate().alpha(1.0f).translationY(0.0f).withStartAction(new Runnable() { // from class: X.195s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = true;
                }
            }).setInterpolator(new LinearInterpolator()).setDuration(290L).withEndAction(new Runnable() { // from class: X.195t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = false;
                }
            }).start();
        } else {
            setTranslationX(getToTransX());
            setTranslationY(0.0f);
            animate().alpha(1.0f).translationX(0.0f).withStartAction(new Runnable() { // from class: X.195u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = true;
                }
            }).setDuration(200L).withEndAction(new Runnable() { // from class: X.195v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = false;
                }
            }).start();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && this.k && motionEvent.getX() > this.g && motionEvent.getX() < this.h && motionEvent.getY() > this.i && motionEvent.getY() < this.j && motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdHalfWebPageContainer", "com_ss_android_ugc_aweme_commercialize_views_AdHalfWebPageContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i, int i2) {
        this.f9210m = true;
        this.n = false;
        LJFF(i, i2, 100L);
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        animate().translationX(((((C215289197c.LIZ(r3) - i) / 2.0f) - getLeft()) + i) - getWidth()).translationY(((((getScreenHeight() - i2) / 2.0f) - getTop()) + i2) - getHeight()).withStartAction(new Runnable() { // from class: X.195x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = true;
            }
        }).withEndAction(new Runnable() { // from class: X.195y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = false;
            }
        }).setDuration(100L).start();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        if (!this.o && super.drawChild(canvas, child, j)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdHalfWebPageContainer(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setAlpha(0.0f);
        setRadius(UnitUtils.dp2px(4.0d));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, CameraPositionSearchWaitTime.DEFAULT));
    }

    public final void LJFF(int i, int i2, long j) {
        ViewWrapper viewWrapper = new ViewWrapper(this);
        if (j == 0) {
            if (i > 0 && viewWrapper.getWidth() != i) {
                viewWrapper.setWidth(i);
            }
            if (i2 > 0 && viewWrapper.getHeight() != i2) {
                viewWrapper.setHeight(i2);
                return;
            }
            return;
        }
        if (j <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (i > 0 && viewWrapper.getWidth() != i) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewWrapper, "width", viewWrapper.getWidth(), i);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
            arrayList.add(objectAnimatorOfInt);
        }
        if (i2 > 0 && viewWrapper.getHeight() != i2) {
            ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(viewWrapper, "height", viewWrapper.getHeight(), i2);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt2, "ofInt(...)");
            arrayList.add(objectAnimatorOfInt2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(j);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.195l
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
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.c = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.c = true;
            }
        });
        animatorSet.start();
    }

    public final void LJI(int i, int i2, int i3, int i4) {
        float f = getContext().getResources().getDisplayMetrics().density;
        this.g = i * f;
        this.h = i3 * f;
        this.i = i2 * f;
        this.j = i4 * f;
        this.k = true;
    }
}
