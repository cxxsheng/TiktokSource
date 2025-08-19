package com.ss.android.ugc.aweme.ad;

import X.C0XNL;
import X.InterfaceC291540BOb;
import Y.AUListenerS1S0102000_1;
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
import com.ss.android.ugc.aweme.ad.DragRelativeLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DragRelativeLayout extends RelativeLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public ViewDragHelper f;
    public View g;
    public boolean h;
    public InterfaceC291540BOb i;

    public final InterfaceC291540BOb getCallback() {
        return this.i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
    }

    public final void setCallback(InterfaceC291540BOb interfaceC291540BOb) {
        this.i = interfaceC291540BOb;
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        int left;
        int top;
        int right;
        int bottom;
        View view = this.g;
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
        if (motionEvent.getX() < left || motionEvent.getX() > right || motionEvent.getY() < top || motionEvent.getY() > bottom) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        this.h = LIZ(event);
        InterfaceC291540BOb interfaceC291540BOb = this.i;
        if (interfaceC291540BOb != null) {
            interfaceC291540BOb.LIZ(LIZ(event));
        }
        if (this.h) {
            ViewDragHelper viewDragHelper = this.f;
            if (viewDragHelper != null) {
                zOnInterceptTouchEvent = viewDragHelper.shouldInterceptTouchEvent(event);
            } else {
                zOnInterceptTouchEvent = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.dra65", "com_ss_android_ugc_aweme_ad_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.dra65", "com_ss_android_ugc_aweme_ad_DragRelativeLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.dra65", "com_ss_android_ugc_aweme_ad_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, new int[]{R.attr.dock_margin_bottom, R.attr.dock_margin_left, R.attr.dock_margin_right, R.attr.dock_margin_top, R.attr.dock_mode});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInt(4, R.id.drag_layout);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f = ViewDragHelper.create(this, 1.0f, new ViewDragHelper.Callback() { // from class: X.0BOa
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
                                    DragRelativeLayout.LIZIZ(dragRelativeLayout2, releasedChild, -i2, 0, 4);
                                    return;
                                }
                                return;
                            }
                            DragRelativeLayout.LIZIZ(dragRelativeLayout2, releasedChild, 0, -i, 2);
                            return;
                        }
                        if (left > top) {
                            DragRelativeLayout.LIZIZ(dragRelativeLayout2, releasedChild, 0, -i, 2);
                            return;
                        } else {
                            DragRelativeLayout.LIZIZ(dragRelativeLayout2, releasedChild, -i2, 0, 4);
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
                            DragRelativeLayout.LIZIZ(dragRelativeLayout3, releasedChild, -i6, 0, 4);
                            return;
                        }
                        DragRelativeLayout.LIZIZ(dragRelativeLayout3, releasedChild, 0, i5, 2);
                        return;
                    }
                    if (left > i4) {
                        DragRelativeLayout.LIZIZ(dragRelativeLayout3, releasedChild, 0, i5, 2);
                        return;
                    } else {
                        DragRelativeLayout.LIZIZ(dragRelativeLayout3, releasedChild, -i6, 0, 4);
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
                            DragRelativeLayout.LIZIZ(dragRelativeLayout4, releasedChild, i10, 0, 4);
                            return;
                        }
                        DragRelativeLayout.LIZIZ(dragRelativeLayout4, releasedChild, 0, -i8, 2);
                        return;
                    }
                    if (i9 > top) {
                        DragRelativeLayout.LIZIZ(dragRelativeLayout4, releasedChild, 0, -i8, 2);
                        return;
                    } else {
                        DragRelativeLayout.LIZIZ(dragRelativeLayout4, releasedChild, i10, 0, 4);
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
                        DragRelativeLayout.LIZIZ(dragRelativeLayout5, releasedChild, i15, 0, 4);
                        return;
                    }
                    DragRelativeLayout.LIZIZ(dragRelativeLayout5, releasedChild, 0, i13, 2);
                    return;
                }
                if (i14 > i12) {
                    DragRelativeLayout.LIZIZ(dragRelativeLayout5, releasedChild, 0, i13, 2);
                } else {
                    DragRelativeLayout.LIZIZ(dragRelativeLayout5, releasedChild, i15, 0, 4);
                }
            }
        });
    }

    public static void LIZIZ(DragRelativeLayout dragRelativeLayout, View view, int i, int i2, int i3) {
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
            valueAnimatorOfInt.addUpdateListener(new AUListenerS1S0102000_1(left, top, (Object) view, 5));
        } else {
            if (i2 == 0) {
                return;
            }
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i2);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS1S0102000_1(left, top, (Object) view, 6));
        }
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.start();
    }
}
