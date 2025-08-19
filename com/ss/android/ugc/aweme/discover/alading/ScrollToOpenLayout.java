package com.ss.android.ugc.aweme.discover.alading;

import X.C0XNL;
import X.InterfaceC1220630hlC;
import Y.AUListenerS211S0100000_26;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScrollToOpenLayout extends LinearLayout implements NestedScrollingParent2 {
    public boolean a;
    public final NestedScrollingParentHelper b;
    public int c;
    public int d;
    public int e;
    public InterfaceC1220630hlC f;

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return i == 1;
    }

    public final boolean getEnable() {
        return this.a;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.b.getNestedScrollAxes();
    }

    public final double LIZ() {
        return Math.max(0.05d, 1 - Math.pow(getScrollX() / this.c, 0.9d));
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        if (!this.a) {
            return super.computeHorizontalScrollRange();
        }
        int childCount = getChildCount();
        int width = 0;
        for (int i = 0; i < childCount; i++) {
            width += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i).getWidth();
        }
        return width;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() == 2) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0) instanceof NestedScrollingChild2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
                return;
            }
            throw new IllegalArgumentException("first child must be an instance of NestedScrollingChild2");
        }
        throw new IllegalArgumentException("ScrollToOpenLayout must have two child");
    }

    public final void setEnable(boolean z) {
        this.a = z;
    }

    public final void setOnScrollToEndListener(InterfaceC1220630hlC interfaceC1220630hlC) {
        this.f = interfaceC1220630hlC;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.ScrollToOpenLayout", "com_ss_android_ugc_aweme_discover_alading_ScrollToOpenLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1).getMeasuredWidth();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollToOpenLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = new NestedScrollingParentHelper(this);
        setOrientation(0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        InterfaceC1220630hlC interfaceC1220630hlC;
        Intrinsics.checkNotNullParameter(target, "target");
        this.b.onStopNestedScroll(target, i);
        if (i == 0 && getScrollX() > 0) {
            if (getScrollX() > this.c * 0.88d && (interfaceC1220630hlC = this.f) != null) {
                interfaceC1220630hlC.LJII();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getScrollX(), 0);
            valueAnimatorOfInt.setDuration((long) ((getScrollX() / this.c) * CameraPositionSearchWaitTime.DEFAULT));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0100000_26(this, 6));
            valueAnimatorOfInt.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.a) {
            return false;
        }
        OverScroller overScroller = new OverScroller(target.getContext());
        overScroller.fling(0, 0, (int) f, (int) f2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
        this.d = overScroller.getFinalX();
        this.e = 0;
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.b.onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (this.a && i3 == 0 && i < 0 && getScrollX() > 0) {
            scrollBy(Math.max((int) (i * LIZ()), -getScrollX()), 0);
            consumed[0] = i;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.a) {
            return;
        }
        if (i5 == 0) {
            if (i3 > 0) {
                requestDisallowInterceptTouchEvent(true);
                scrollBy(Math.min((int) (i3 * LIZ()), this.c - getScrollX()), 0);
                return;
            }
            return;
        }
        if (i <= 0) {
            return;
        }
        int i6 = this.e + i;
        this.e = i6;
        if (i3 <= 0) {
            return;
        }
        int i7 = this.d - i6;
        float fApplyDimension = TypedValue.applyDimension(1, 800.0f, getContext().getResources().getDisplayMetrics());
        Float fValueOf = Float.valueOf(Math.min(i7, fApplyDimension) / fApplyDimension);
        float fFloatValue = 0.0f;
        if (fValueOf.floatValue() >= 0.0f) {
            fFloatValue = fValueOf.floatValue();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) (this.c * 0.66d * fFloatValue), 0);
        valueAnimatorOfInt.setDuration((long) (600 * fFloatValue));
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0100000_26(this, 7));
        valueAnimatorOfInt.start();
    }
}
