package com.tt.miniapp.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class DraggableLinearLayout extends LinearLayout {
    public float mInitialMotionX;
    public float mInitialMotionY;
    public float mLastMotionX;
    public float mLastMotionY;

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_DraggableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableLinearLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean processDown(MotionEvent motionEvent) {
        this.mLastMotionX = 0.0f;
        this.mLastMotionY = 0.0f;
        this.mInitialMotionX = motionEvent.getRawX();
        this.mInitialMotionY = motionEvent.getRawY();
        return true;
    }

    public boolean com_tt_miniapp_view_DraggableLinearLayout__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3 && action != 4) {
                        return super.onTouchEvent(event);
                    }
                } else {
                    return processMove(event);
                }
            }
            return true;
        }
        return processDown(event);
    }

    private final boolean processMove(MotionEvent motionEvent) {
        View view;
        int left;
        int right;
        int top;
        int bottom;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Object parent2 = getParent();
        if (parent2 != null) {
            view = (View) parent2;
        } else {
            view = null;
        }
        if (view != null) {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        } else {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        }
        float f = this.mLastMotionX;
        if (f == 0.0f) {
            f = this.mInitialMotionX;
        }
        float f2 = this.mLastMotionY;
        if (f2 == 0.0f) {
            f2 = this.mInitialMotionY;
        }
        float rawX = motionEvent.getRawX() - f;
        float rawY = motionEvent.getRawY() - f2;
        this.mLastMotionX = motionEvent.getRawX();
        this.mLastMotionY = motionEvent.getRawY();
        float x = getX() + rawX;
        float f3 = left;
        if (x < f3) {
            x = f3;
        }
        if (x > right - getMeasuredWidth()) {
            x = right - getMeasuredWidth();
        }
        float y = getY() + rawY;
        if (y < getMeasuredHeight() + top) {
            y = top + getMeasuredHeight();
        }
        if (y > bottom - getMeasuredHeight()) {
            y = bottom - getMeasuredHeight();
        }
        setX(x);
        setY(y);
        return true;
    }

    public static boolean com_tt_miniapp_view_DraggableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DraggableLinearLayout draggableLinearLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(draggableLinearLayout.com_tt_miniapp_view_DraggableLinearLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, draggableLinearLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.DraggableLinearLayout", "com_tt_miniapp_view_DraggableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
