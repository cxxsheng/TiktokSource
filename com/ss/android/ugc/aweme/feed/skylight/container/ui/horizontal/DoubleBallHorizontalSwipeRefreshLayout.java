package com.ss.android.ugc.aweme.feed.skylight.container.ui.horizontal;

import X.C0XNL;
import X.C1214150hak;
import X.C2255108lm;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DoubleBallHorizontalSwipeRefreshLayout extends ViewGroup implements NestedScrollingParent3 {
    public DoubleColorBallAnimationView a;
    public View b;
    public final int c;
    public final int d;
    public int e;
    public boolean f;
    public boolean g;
    public Function0<Unit> h;
    public final NestedScrollingParentHelper i;

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public final boolean getEnableNestScroll() {
        return this.g;
    }

    public final Function0<Unit> getRefreshCallBack() {
        return this.h;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.i.getNestedScrollAxes();
    }

    public final void LIZIZ() {
        if (this.b == null) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.a)) {
                    this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        int childCount = getChildCount();
        int width = 0;
        for (int i = 0; i < childCount; i++) {
            width += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i).getWidth();
        }
        return width;
    }

    public final void LIZ() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getScrollX(), 0);
        valueAnimatorOfInt.setDuration((long) ((Math.abs(getScrollX()) / this.e) * CameraPositionSearchWaitTime.DEFAULT));
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0100000_26(this, 17));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0hri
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
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.a.a;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.LIZJ();
                }
            }
        });
        valueAnimatorOfInt.start();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(getContext(), null, 0, "follow_feed_DoubleBallHorizontalSwipeRefreshLayout");
        this.a = doubleColorBallAnimationView;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.d, this.c);
        marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        addView(doubleColorBallAnimationView, 0, marginLayoutParams);
        if (getChildCount() == 2) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1) instanceof NestedScrollingChild2) {
                this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
                return;
            }
            throw new IllegalArgumentException("second child must be an instance of NestedScrollingChild2");
        }
        throw new IllegalArgumentException("ScrollToRefreshLayout must have two child");
    }

    public final void setEnableNestScroll(boolean z) {
        this.g = z;
    }

    public final void setRefreshCallBack(Function0<Unit> function0) {
        this.h = function0;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (!Intrinsics.areEqual(C2255108lm.LIZ((FragmentActivity) context).b.getValue(), Boolean.TRUE)) {
                return false;
            }
        }
        if (!this.g && isShown()) {
            return true;
        }
        return super.canScrollHorizontally(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ui.hor1.DoubleBallHorizontalSwipeRefreshLayout", "com_ss_android_ugc_aweme_feed_skylight_container_ui_horizontal_DoubleBallHorizontalSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleBallHorizontalSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = 36;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.g = true;
        this.i = new NestedScrollingParentHelper(this);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.i.onStopNestedScroll(target, i);
        if (i == 0) {
            if (getScrollX() < (-(this.e * 0.75d))) {
                if (!this.f) {
                    this.f = true;
                    DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.LIZIZ();
                    }
                    Function0<Unit> function0 = this.h;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                return;
            }
            LIZ();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        LIZIZ();
        View view = this.b;
        if (view == null) {
            return;
        }
        int iLIZIZ = 0;
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.measure(View.MeasureSpec.makeMeasureSpec(this.d, 1073741824), View.MeasureSpec.makeMeasureSpec(this.c, 1073741824));
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.a;
        if (doubleColorBallAnimationView2 != null) {
            int measuredWidth = doubleColorBallAnimationView2.getMeasuredWidth();
            DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.a;
            if (doubleColorBallAnimationView3 != null) {
                iLIZIZ = C1214150hak.LIZIZ(doubleColorBallAnimationView3);
            }
            iLIZIZ += measuredWidth;
        }
        this.e = iLIZIZ;
        View view2 = this.b;
        if (view2 != null) {
            i2 = View.MeasureSpec.makeMeasureSpec(view2.getMeasuredHeight(), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        new OverScroller(target.getContext()).fling(0, 0, (int) f, (int) f2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.i.onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.g && i == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 0 && i > 0 && getScrollX() < 0 && !this.f) {
            scrollBy(i, 0);
            consumed[0] = i;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredHeight;
        if (getChildCount() == 0) {
            return;
        }
        LIZIZ();
        if (this.b == null) {
            return;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingLeft2 = (measuredWidth2 - getPaddingLeft()) - getPaddingRight();
        int paddingTop2 = (measuredHeight2 - getPaddingTop()) - getPaddingBottom();
        View view = this.b;
        if (view != null) {
            view.layout(paddingLeft, paddingTop, paddingLeft2 + paddingLeft, paddingTop2 + paddingTop);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
        if (doubleColorBallAnimationView != null) {
            measuredWidth = doubleColorBallAnimationView.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.a;
        if (doubleColorBallAnimationView2 != null) {
            measuredHeight = doubleColorBallAnimationView2.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        int i5 = -measuredWidth;
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.a;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.layout(i5, 60, 0, measuredHeight + 60);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i5 == 0 && (doubleColorBallAnimationView = this.a) != null && i == 0 && i3 < 0) {
            requestDisallowInterceptTouchEvent(true);
            doubleColorBallAnimationView.setProgress(0.0f);
            int iMin = Math.min(Math.abs((int) (i3 * RangesKt___RangesKt.coerceAtLeast(0.05d, 1 - Math.pow(Math.abs(getScrollX() / this.e), 0.9d)))), this.e - Math.abs(getScrollX()));
            consumed[0] = consumed[0] + i3;
            scrollBy(-iMin, 0);
        }
    }
}
