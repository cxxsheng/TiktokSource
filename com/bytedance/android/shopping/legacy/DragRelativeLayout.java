package com.bytedance.android.shopping.legacy;

import X.C0XNL;
import Y.AUListenerS1S0102000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.legacy.DragRelativeLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class DragRelativeLayout extends RelativeLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public ViewDragHelper f;
    public View g;
    public boolean h;
    public Function0<Unit> i;
    public boolean j;
    public Pair<Integer, Integer> k;

    public final boolean getEnableKeepLayout() {
        return this.j;
    }

    public final Function0<Unit> getOnViewPositionChanged() {
        return this.i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.g = getChildAt(0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        View view;
        super.requestLayout();
        if (this.j && (view = this.g) != null && view.getWidth() != 0 && view.getHeight() != 0) {
            this.k = new Pair<>(Integer.valueOf(view.getTop()), Integer.valueOf(view.getLeft()));
        }
    }

    public final void setDockMode(int i) {
        this.a = i;
    }

    public final void setEnableKeepLayout(boolean z) {
        this.j = z;
    }

    public final void setOnViewPositionChanged(Function0<Unit> function0) {
        this.i = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DragRelativeLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.h) {
            try {
                ViewDragHelper viewDragHelper = this.f;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(event);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.leg.dra65", "com_bytedance_android_shopping_legacy_DragRelativeLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.leg.dra65", "com_bytedance_android_shopping_legacy_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        int left;
        int top;
        int right;
        int bottom;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.g;
        boolean zOnInterceptTouchEvent = false;
        if (view != null) {
            left = view.getLeft();
        } else {
            left = 0;
        }
        View view2 = this.g;
        if (view2 != null) {
            top = view2.getTop();
        } else {
            top = 0;
        }
        View view3 = this.g;
        if (view3 != null) {
            right = view3.getRight();
        } else {
            right = 0;
        }
        View view4 = this.g;
        if (view4 != null) {
            bottom = view4.getBottom();
        } else {
            bottom = 0;
        }
        if (event.getX() >= left && event.getX() <= right && event.getY() >= top && event.getY() <= bottom) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (z) {
            ViewDragHelper viewDragHelper = this.f;
            if (viewDragHelper != null) {
                zOnInterceptTouchEvent = viewDragHelper.shouldInterceptTouchEvent(event);
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.leg.dra65", "com_bytedance_android_shopping_legacy_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.dock_margin_bottom, R.attr.dock_margin_left, R.attr.dock_margin_right, R.attr.dock_margin_top, R.attr.dock_mode});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getInt(4, R.id.drag_layout);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
            this.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f = ViewDragHelper.create(this, 1.0f, new ViewDragHelper.Callback() { // from class: X.0D5W
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return this.LIZ.getMeasuredWidth() - child.getMeasuredWidth();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return this.LIZ.getMeasuredHeight() - child.getMeasuredHeight();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (view == this.LIZ.g) {
                    return true;
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                if (i > this.LIZ.getWidth() - child.getWidth()) {
                    return this.LIZ.getWidth() - child.getWidth();
                }
                if (i < 0) {
                    return 0;
                }
                return i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                if (i > this.LIZ.getHeight() - child.getHeight()) {
                    return this.LIZ.getHeight() - child.getHeight();
                }
                if (i < 0) {
                    return 0;
                }
                return i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                DragRelativeLayout dragRelativeLayout = this.LIZ;
                if (releasedChild != dragRelativeLayout.g || dragRelativeLayout.a == 3) {
                    return;
                }
                int width = dragRelativeLayout.getWidth() - releasedChild.getWidth();
                int height = this.LIZ.getHeight() - releasedChild.getHeight();
                int left = releasedChild.getLeft();
                int top = releasedChild.getTop();
                if (left < (this.LIZ.getWidth() / 2) - (releasedChild.getWidth() / 2)) {
                    if (top < (this.LIZ.getHeight() / 2) - (releasedChild.getWidth() / 2)) {
                        DragRelativeLayout dragRelativeLayout2 = this.LIZ;
                        int i = top - dragRelativeLayout2.d;
                        int i2 = left - dragRelativeLayout2.b;
                        int i3 = dragRelativeLayout2.a;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    DragRelativeLayout.LIZ(dragRelativeLayout2, releasedChild, -i2, 0, 4);
                                    return;
                                }
                                return;
                            }
                            DragRelativeLayout.LIZ(dragRelativeLayout2, releasedChild, 0, -i, 2);
                            return;
                        }
                        if (left > top) {
                            DragRelativeLayout.LIZ(dragRelativeLayout2, releasedChild, 0, -i, 2);
                            return;
                        } else {
                            DragRelativeLayout.LIZ(dragRelativeLayout2, releasedChild, -i2, 0, 4);
                            return;
                        }
                    }
                    int i4 = height - top;
                    DragRelativeLayout dragRelativeLayout3 = this.LIZ;
                    int i5 = i4 - dragRelativeLayout3.e;
                    int i6 = left - dragRelativeLayout3.b;
                    int i7 = dragRelativeLayout3.a;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            if (i7 != 2) {
                                return;
                            }
                            DragRelativeLayout.LIZ(dragRelativeLayout3, releasedChild, -i6, 0, 4);
                            return;
                        }
                        DragRelativeLayout.LIZ(dragRelativeLayout3, releasedChild, 0, i5, 2);
                        return;
                    }
                    if (left > i4) {
                        DragRelativeLayout.LIZ(dragRelativeLayout3, releasedChild, 0, i5, 2);
                        return;
                    } else {
                        DragRelativeLayout.LIZ(dragRelativeLayout3, releasedChild, -i6, 0, 4);
                        return;
                    }
                }
                if (top < (this.LIZ.getHeight() / 2) - (releasedChild.getWidth() / 2)) {
                    DragRelativeLayout dragRelativeLayout4 = this.LIZ;
                    int i8 = top - dragRelativeLayout4.d;
                    int i9 = width - left;
                    int i10 = i9 - dragRelativeLayout4.c;
                    int i11 = dragRelativeLayout4.a;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                return;
                            }
                            DragRelativeLayout.LIZ(dragRelativeLayout4, releasedChild, i10, 0, 4);
                            return;
                        }
                        DragRelativeLayout.LIZ(dragRelativeLayout4, releasedChild, 0, -i8, 2);
                        return;
                    }
                    if (i9 > top) {
                        DragRelativeLayout.LIZ(dragRelativeLayout4, releasedChild, 0, -i8, 2);
                        return;
                    } else {
                        DragRelativeLayout.LIZ(dragRelativeLayout4, releasedChild, i10, 0, 4);
                        return;
                    }
                }
                int i12 = height - top;
                DragRelativeLayout dragRelativeLayout5 = this.LIZ;
                int i13 = i12 - dragRelativeLayout5.e;
                int i14 = width - left;
                int i15 = i14 - dragRelativeLayout5.c;
                int i16 = dragRelativeLayout5.a;
                if (i16 != 0) {
                    if (i16 != 1) {
                        if (i16 != 2) {
                            return;
                        }
                        DragRelativeLayout.LIZ(dragRelativeLayout5, releasedChild, i15, 0, 4);
                        return;
                    }
                    DragRelativeLayout.LIZ(dragRelativeLayout5, releasedChild, 0, i13, 2);
                    return;
                }
                if (i14 > i12) {
                    DragRelativeLayout.LIZ(dragRelativeLayout5, releasedChild, 0, i13, 2);
                } else {
                    DragRelativeLayout.LIZ(dragRelativeLayout5, releasedChild, i15, 0, 4);
                }
            }
        });
    }

    public static void LIZ(final DragRelativeLayout dragRelativeLayout, View view, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfInt;
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        dragRelativeLayout.getClass();
        int left = view.getLeft();
        int top = view.getTop();
        if (i != 0) {
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS1S0102000_1(left, top, (Object) view, 19));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0D5X
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onViewPositionChanged = this.a.getOnViewPositionChanged();
                    if (onViewPositionChanged != null) {
                        onViewPositionChanged.invoke();
                    }
                }
            });
        } else if (i2 != 0) {
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i2);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS1S0102000_1(left, top, (Object) view, 20));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0D5Y
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onViewPositionChanged = this.a.getOnViewPositionChanged();
                    if (onViewPositionChanged != null) {
                        onViewPositionChanged.invoke();
                    }
                }
            });
        } else {
            Function0<Unit> function0 = dragRelativeLayout.i;
            if (function0 == null) {
                return;
            }
            function0.invoke();
            return;
        }
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.start();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.g;
        Pair<Integer, Integer> pair = this.k;
        if (view != null && pair != null) {
            view.layout(pair.getSecond().intValue(), pair.getFirst().intValue(), pair.getSecond().intValue() + view.getWidth(), pair.getFirst().intValue() + view.getHeight());
        }
    }
}
