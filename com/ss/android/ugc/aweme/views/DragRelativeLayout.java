package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DragRelativeLayout extends RelativeLayout {
    public static final Companion Companion = new Companion();
    public int dockMarginBottom;
    public int dockMarginLeft;
    public int dockMarginRight;
    public int dockMarginTop;
    public int dockMode;
    public View dragView;
    public boolean intercepted;
    public ViewDragHelper viewDragHelper;

    public static final class Companion {
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_views_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_views_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final void initDragHelper() {
        this.viewDragHelper = ViewDragHelper.create(this, 1.0f, new ViewDragHelper.Callback() { // from class: com.ss.android.ugc.aweme.views.DragRelativeLayout.initDragHelper.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return DragRelativeLayout.this.getMeasuredWidth() - child.getMeasuredWidth();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return DragRelativeLayout.this.getMeasuredHeight() - child.getMeasuredHeight();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (view == DragRelativeLayout.this.dragView) {
                    return true;
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                if (i > DragRelativeLayout.this.getWidth() - child.getWidth()) {
                    return DragRelativeLayout.this.getWidth() - child.getWidth();
                }
                if (i < 0) {
                    return 0;
                }
                return i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                if (i > DragRelativeLayout.this.getHeight() - child.getHeight()) {
                    return DragRelativeLayout.this.getHeight() - child.getHeight();
                }
                if (i < 0) {
                    return 0;
                }
                return i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                DragRelativeLayout dragRelativeLayout = DragRelativeLayout.this;
                if (releasedChild != dragRelativeLayout.dragView || dragRelativeLayout.dockMode == 3) {
                    return;
                }
                int width = dragRelativeLayout.getWidth() - releasedChild.getWidth();
                int height = DragRelativeLayout.this.getHeight() - releasedChild.getHeight();
                int left = releasedChild.getLeft();
                int top = releasedChild.getTop();
                if (left < (DragRelativeLayout.this.getWidth() / 2) - (releasedChild.getWidth() / 2)) {
                    if (top < (DragRelativeLayout.this.getHeight() / 2) - (releasedChild.getWidth() / 2)) {
                        DragRelativeLayout dragRelativeLayout2 = DragRelativeLayout.this;
                        int i = top - dragRelativeLayout2.dockMarginTop;
                        int i2 = left - dragRelativeLayout2.dockMarginLeft;
                        int i3 = dragRelativeLayout2.dockMode;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    DragRelativeLayout.smoothViewTo$default(dragRelativeLayout2, releasedChild, -i2, 0, 4, null);
                                    return;
                                }
                                return;
                            }
                            DragRelativeLayout.smoothViewTo$default(dragRelativeLayout2, releasedChild, 0, -i, 2, null);
                            return;
                        }
                        if (left > top) {
                            DragRelativeLayout.smoothViewTo$default(dragRelativeLayout2, releasedChild, 0, -i, 2, null);
                            return;
                        } else {
                            DragRelativeLayout.smoothViewTo$default(dragRelativeLayout2, releasedChild, -i2, 0, 4, null);
                            return;
                        }
                    }
                    int i4 = height - top;
                    DragRelativeLayout dragRelativeLayout3 = DragRelativeLayout.this;
                    int i5 = i4 - dragRelativeLayout3.dockMarginBottom;
                    int i6 = left - dragRelativeLayout3.dockMarginLeft;
                    int i7 = dragRelativeLayout3.dockMode;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            if (i7 != 2) {
                                return;
                            }
                            DragRelativeLayout.smoothViewTo$default(dragRelativeLayout3, releasedChild, -i6, 0, 4, null);
                            return;
                        }
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout3, releasedChild, 0, i5, 2, null);
                        return;
                    }
                    if (left > i4) {
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout3, releasedChild, 0, i5, 2, null);
                        return;
                    } else {
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout3, releasedChild, -i6, 0, 4, null);
                        return;
                    }
                }
                if (top < (DragRelativeLayout.this.getHeight() / 2) - (releasedChild.getWidth() / 2)) {
                    DragRelativeLayout dragRelativeLayout4 = DragRelativeLayout.this;
                    int i8 = top - dragRelativeLayout4.dockMarginTop;
                    int i9 = width - left;
                    int i10 = i9 - dragRelativeLayout4.dockMarginRight;
                    int i11 = dragRelativeLayout4.dockMode;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                return;
                            }
                            DragRelativeLayout.smoothViewTo$default(dragRelativeLayout4, releasedChild, i10, 0, 4, null);
                            return;
                        }
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout4, releasedChild, 0, -i8, 2, null);
                        return;
                    }
                    if (i9 > top) {
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout4, releasedChild, 0, -i8, 2, null);
                        return;
                    } else {
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout4, releasedChild, i10, 0, 4, null);
                        return;
                    }
                }
                int i12 = height - top;
                DragRelativeLayout dragRelativeLayout5 = DragRelativeLayout.this;
                int i13 = i12 - dragRelativeLayout5.dockMarginBottom;
                int i14 = width - left;
                int i15 = i14 - dragRelativeLayout5.dockMarginRight;
                int i16 = dragRelativeLayout5.dockMode;
                if (i16 != 0) {
                    if (i16 != 1) {
                        if (i16 != 2) {
                            return;
                        }
                        DragRelativeLayout.smoothViewTo$default(dragRelativeLayout5, releasedChild, i15, 0, 4, null);
                        return;
                    }
                    DragRelativeLayout.smoothViewTo$default(dragRelativeLayout5, releasedChild, 0, i13, 2, null);
                    return;
                }
                if (i14 > i12) {
                    DragRelativeLayout.smoothViewTo$default(dragRelativeLayout5, releasedChild, 0, i13, 2, null);
                } else {
                    DragRelativeLayout.smoothViewTo$default(dragRelativeLayout5, releasedChild, i15, 0, 4, null);
                }
            }
        });
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.dragView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
    }

    public boolean com_ss_android_ugc_aweme_views_DragRelativeLayout__onInterceptTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsInside = isInside(event);
        this.intercepted = zIsInside;
        if (zIsInside) {
            ViewDragHelper viewDragHelper = this.viewDragHelper;
            if (viewDragHelper != null) {
                return viewDragHelper.shouldInterceptTouchEvent(event);
            }
            return false;
        }
        return super.onInterceptTouchEvent(event);
    }

    public boolean com_ss_android_ugc_aweme_views_DragRelativeLayout__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.intercepted) {
            try {
                getParent().requestDisallowInterceptTouchEvent(true);
                ViewDragHelper viewDragHelper = this.viewDragHelper;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(event);
                    return true;
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.dra65", "com_ss_android_ugc_aweme_views_DragRelativeLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return true;
        }
        return super.onTouchEvent(event);
    }

    private final void initializeAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.dock_margin_bottom, R.attr.dock_margin_left, R.attr.dock_margin_right, R.attr.dock_margin_top, R.attr.dock_mode});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.dockMode = typedArrayObtainStyledAttributes.getInt(4, R.id.drag_layout);
        this.dockMarginLeft = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.dockMarginRight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.dockMarginTop = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        this.dockMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final boolean isInside(MotionEvent motionEvent) {
        int left;
        int top;
        int right;
        int bottom;
        View view = this.dragView;
        if (view != null) {
            left = view.getLeft();
        } else {
            left = 0;
        }
        View view2 = this.dragView;
        if (view2 != null) {
            top = view2.getTop();
        } else {
            top = 0;
        }
        View view3 = this.dragView;
        if (view3 != null) {
            right = view3.getRight();
        } else {
            right = 0;
        }
        View view4 = this.dragView;
        if (view4 != null) {
            bottom = view4.getBottom();
        } else {
            bottom = 0;
        }
        if (motionEvent.getX() < left || motionEvent.getX() > right || motionEvent.getY() < top || motionEvent.getY() > bottom) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        initializeAttributes(attrs);
        initDragHelper();
    }

    public static boolean com_ss_android_ugc_aweme_views_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(DragRelativeLayout dragRelativeLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dragRelativeLayout.com_ss_android_ugc_aweme_views_DragRelativeLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, dragRelativeLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.dra65", "com_ss_android_ugc_aweme_views_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_ss_android_ugc_aweme_views_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DragRelativeLayout dragRelativeLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dragRelativeLayout.com_ss_android_ugc_aweme_views_DragRelativeLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dragRelativeLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.dra65", "com_ss_android_ugc_aweme_views_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void smoothViewTo(final View view, int i, int i2) {
        ValueAnimator valueAnimatorOfInt;
        final int left = view.getLeft();
        final int top = view.getTop();
        if (i != 0) {
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.views.DragRelativeLayout.smoothViewTo.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) animatedValue).intValue();
                    int width = view.getWidth();
                    int height = view.getHeight();
                    View view2 = view;
                    int i3 = left;
                    int i4 = top;
                    view2.layout(i3 + iIntValue, i4, i3 + iIntValue + width, height + i4);
                }
            });
        } else {
            if (i2 == 0) {
                return;
            }
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i2);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.views.DragRelativeLayout.smoothViewTo.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) animatedValue).intValue();
                    int width = view.getWidth();
                    int height = view.getHeight();
                    View view2 = view;
                    int i3 = left;
                    int i4 = top;
                    view2.layout(i3, i4 + iIntValue, width + i3, i4 + iIntValue + height);
                }
            });
        }
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.start();
    }

    public static /* synthetic */ void smoothViewTo$default(DragRelativeLayout dragRelativeLayout, View view, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        dragRelativeLayout.smoothViewTo(view, i, i2);
    }
}
