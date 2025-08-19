package com.google.android.material.appbar;

import X.C550890LcK;
import X.C550900LcL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.Field;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class SlidesDetailAppbarBehavior extends AppBarLayout.Behavior {
    public static final Companion Companion = new Companion(null);
    public int activePointerId;
    public float horizontalDegreeFraction;
    public boolean isBeingDragged;
    public boolean isFlinging;
    public int lastMotionX;
    public int lastMotionY;
    public ValueAnimator offsetAnimator;
    public boolean shouldBlockNestedScroll;
    public C550890LcK sizeVM;
    public int touchSlop;
    public VelocityTracker velocityTracker;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public SlidesDetailAppbarBehavior() {
        this.activePointerId = -1;
        this.horizontalDegreeFraction = -1.0f;
    }

    private final int getAppBarUpOffsetDev() {
        C550890LcK c550890LcK = this.sizeVM;
        if (c550890LcK == null) {
            return 0;
        }
        return RangesKt___RangesKt.coerceAtLeast((c550890LcK.a - c550890LcK.c) - c550890LcK.d, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Field getFlingRunnableField() throws NoSuchFieldException {
        Class superclass;
        Class superclass2;
        Class superclass3;
        Field declaredField = null;
        try {
            Class superclass4 = SlidesDetailAppbarBehavior.class.getSuperclass();
            if (superclass4 != null) {
                superclass3 = superclass4.getSuperclass();
            } else {
                superclass3 = null;
            }
            if (superclass3 == null) {
                return null;
            }
            declaredField = superclass3.getDeclaredField("mFlingRunnable");
            return declaredField;
        } catch (NoSuchFieldException unused) {
            Class superclass5 = SlidesDetailAppbarBehavior.class.getSuperclass();
            if (superclass5 != null && (superclass2 = superclass5.getSuperclass()) != null) {
                superclass = superclass2.getSuperclass();
            } else {
                superclass = declaredField;
            }
            if (superclass != 0) {
                return superclass.getDeclaredField("flingRunnable");
            }
            return declaredField;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Field getScrollerField() throws NoSuchFieldException {
        Class superclass;
        Class superclass2;
        Class superclass3;
        Field declaredField = null;
        try {
            Class superclass4 = SlidesDetailAppbarBehavior.class.getSuperclass();
            if (superclass4 != null) {
                superclass3 = superclass4.getSuperclass();
            } else {
                superclass3 = null;
            }
            if (superclass3 == null) {
                return null;
            }
            declaredField = superclass3.getDeclaredField("mScroller");
            return declaredField;
        } catch (NoSuchFieldException unused) {
            Class superclass5 = SlidesDetailAppbarBehavior.class.getSuperclass();
            if (superclass5 != null && (superclass2 = superclass5.getSuperclass()) != null) {
                superclass = superclass2.getSuperclass();
            } else {
                superclass = declaredField;
            }
            if (superclass != 0) {
                return superclass.getDeclaredField("scroller");
            }
            return declaredField;
        }
    }

    public final void setHorizontalDegreeFraction(float f) {
        this.horizontalDegreeFraction = f;
    }

    public final void stopAppbarLayoutFling(AppBarLayout appBarLayout) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field scrollerField;
        if (appBarLayout == null) {
            return;
        }
        try {
            Field flingRunnableField = getFlingRunnableField();
            if (flingRunnableField == null || (scrollerField = getScrollerField()) == null) {
                return;
            }
            flingRunnableField.setAccessible(true);
            scrollerField.setAccessible(true);
            Runnable runnable = (Runnable) flingRunnableField.get(this);
            OverScroller overScroller = (OverScroller) scrollerField.get(this);
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(appBarLayout, runnable);
                flingRunnableField.set(this, null);
            }
            if (overScroller != null && !overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    private final long getDuration(int i, AppBarLayout appBarLayout) {
        int i2;
        float fAbs = Math.abs(i) / appBarLayout.getHeight();
        float f = 1 + fAbs;
        if (fAbs > 0.5f) {
            i2 = 180;
        } else {
            i2 = 150;
        }
        return (long) (f * i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesDetailAppbarBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.activePointerId = -1;
        this.horizontalDegreeFraction = -1.0f;
        this.sizeVM = C550900LcL.LIZ(context);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final void adjustAppBarOffset(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
        int topBottomOffsetForScrollingSibling;
        int iMin;
        if (coordinatorLayout != null && appBarLayout != null && (topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling()) < (iMin = Math.min(-appBarLayout.getUpNestedPreScrollRange(), 0))) {
            animateOffsetWithDuration$default(this, coordinatorLayout, appBarLayout, iMin, getDuration(iMin - topBottomOffsetForScrollingSibling, appBarLayout), null, 16, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r9, com.google.android.material.appbar.AppBarLayout r10, android.view.MotionEvent r11) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.SlidesDetailAppbarBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r18, com.google.android.material.appbar.AppBarLayout r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.SlidesDetailAppbarBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.MotionEvent):boolean");
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(coordinatorLayout, abl, target, i);
        this.isFlinging = false;
        this.shouldBlockNestedScroll = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, android.animation.ValueAnimator] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.animation.ValueAnimator] */
    private final void animateOffsetWithDuration(final CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout, int i, long j, final Animator.AnimatorListener animatorListener) {
        int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
        if (topBottomOffsetForScrollingSibling == i) {
            ValueAnimator valueAnimator = this.offsetAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
                return;
            }
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.offsetAnimator;
        objectRef.element = r0;
        if (r0 != 0) {
            r0.cancel();
        } else {
            ?? valueAnimator2 = new ValueAnimator();
            objectRef.element = valueAnimator2;
            valueAnimator2.setInterpolator(new DecelerateInterpolator());
            ((ValueAnimator) objectRef.element).addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.SlidesDetailAppbarBehavior.animateOffsetWithDuration.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    SlidesDetailAppbarBehavior slidesDetailAppbarBehavior = SlidesDetailAppbarBehavior.this;
                    CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                    AppBarLayout appBarLayout2 = appBarLayout;
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    slidesDetailAppbarBehavior.setHeaderTopBottomOffset(coordinatorLayout2, appBarLayout2, ((Integer) animatedValue).intValue());
                }
            });
            this.offsetAnimator = (ValueAnimator) objectRef.element;
        }
        ((ValueAnimator) objectRef.element).setDuration(RangesKt___RangesKt.coerceAtMost(j, 400L));
        ((ValueAnimator) objectRef.element).setIntValues(topBottomOffsetForScrollingSibling, i);
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener((Animator) objectRef.element, new AnimatorListenerAdapter() { // from class: com.google.android.material.appbar.SlidesDetailAppbarBehavior.animateOffsetWithDuration.3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorListener.onAnimationStart(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TimonTransmit.android_animation_Animator_removeListener(objectRef.element, animatorListener);
                    animatorListener.onAnimationCancel(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TimonTransmit.android_animation_Animator_removeListener(objectRef.element, animatorListener);
                    animatorListener.onAnimationEnd(animation);
                }
            });
        }
        ((ValueAnimator) objectRef.element).start();
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int i, int i2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        stopAppbarLayoutFling(child);
        return super.onStartNestedScroll(parent, child, directTargetChild, target, i, i2);
    }

    public final void scrollUpTo(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, boolean z, Long l, Animator.AnimatorListener animatorListener) {
        int iMin;
        long duration;
        if (coordinatorLayout != null && appBarLayout != null) {
            if (z) {
                iMin = Math.min(i, 0);
            } else {
                iMin = Math.min(Math.max(i, Math.min(-appBarLayout.getUpNestedPreScrollRange(), 0)), 0);
            }
            if (l != null) {
                duration = l.longValue();
            } else {
                duration = getDuration(iMin, appBarLayout);
            }
            animateOffsetWithDuration(coordinatorLayout, appBarLayout, iMin, duration, animatorListener);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, iArr, i3);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 1) {
            this.isFlinging = true;
        }
        if (this.shouldBlockNestedScroll) {
            return;
        }
        if (Math.abs(getTopAndBottomOffset()) > child.getTotalScrollRange()) {
            setTopAndBottomOffset(-child.getTotalScrollRange());
        }
        super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
        onNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, i3, i4, i5);
    }

    public static /* synthetic */ void animateOffsetWithDuration$default(SlidesDetailAppbarBehavior slidesDetailAppbarBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, long j, Animator.AnimatorListener animatorListener, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            animatorListener = null;
        }
        slidesDetailAppbarBehavior.animateOffsetWithDuration(coordinatorLayout, appBarLayout, i, j, animatorListener);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.shouldBlockNestedScroll) {
            return;
        }
        super.onNestedScroll(coordinatorLayout, child, target, i, i2, i3, i4, i5);
    }

    public static /* synthetic */ void scrollUpTo$default(SlidesDetailAppbarBehavior slidesDetailAppbarBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, boolean z, Long l, Animator.AnimatorListener animatorListener, int i2, Object obj) {
        Long l2 = l;
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        Animator.AnimatorListener animatorListener2 = null;
        if ((i2 & 16) != 0) {
            l2 = null;
        }
        if ((i2 & 32) == 0) {
            animatorListener2 = animatorListener;
        }
        slidesDetailAppbarBehavior.scrollUpTo(coordinatorLayout, appBarLayout, i, z2, l2, animatorListener2);
    }
}
