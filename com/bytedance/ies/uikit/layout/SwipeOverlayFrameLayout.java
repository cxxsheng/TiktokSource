package com.bytedance.ies.uikit.layout;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class SwipeOverlayFrameLayout extends FrameLayout {
    public GestureDetector mDetector;
    public boolean mDisallowIntercept;
    public boolean mDisallowInterceptEnabled;
    public OnSwipeListener mListener;
    public float mMinFlingDistance;
    public boolean mSwipeEnabled;
    public float mThresholdY;

    public interface OnSwipeListener {
        boolean onSwipeLeft();

        boolean onSwipeRight();
    }

    public boolean com_bytedance_ies_uikit_layout_SwipeOverlayFrameLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_layout_SwipeOverlayFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setDisllowInterceptEnabled(boolean z) {
        this.mDisallowInterceptEnabled = z;
    }

    public void setOnSwipeListener(OnSwipeListener onSwipeListener) {
        this.mListener = onSwipeListener;
    }

    public void setSwipeEnabled(boolean z) {
        this.mSwipeEnabled = z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.mDisallowIntercept = z;
    }

    public SwipeOverlayFrameLayout(Context context) {
        super(context);
        this.mSwipeEnabled = true;
        init(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        try {
            boolean z = false;
            if (motionEvent.getAction() == 0) {
                this.mDisallowIntercept = false;
            }
            if (this.mDisallowIntercept && this.mDisallowInterceptEnabled) {
                z = true;
            }
            if (this.mSwipeEnabled && (gestureDetector = this.mDetector) != null && !z && gestureDetector.onTouchEvent(motionEvent)) {
                motionEvent.setAction(3);
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.SwipeOverlayFrameLayout", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public void init(Context context) {
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.ies.uikit.layout.SwipeOverlayFrameLayout.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return SwipeOverlayFrameLayout.this.onSwipeViewFling(motionEvent, motionEvent2, f, f2);
            }
        };
        this.mThresholdY = UIUtils.dip2Px(context, 45.0f);
        this.mMinFlingDistance = UIUtils.dip2Px(context, 65.0f);
        GestureDetector gestureDetector = new GestureDetector(context.getApplicationContext(), simpleOnGestureListener);
        this.mDetector = gestureDetector;
        gestureDetector.setOnDoubleTapListener(null);
        this.mDetector.setIsLongpressEnabled(false);
    }

    public SwipeOverlayFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSwipeEnabled = true;
        init(context);
    }

    public static boolean com_bytedance_ies_uikit_layout_SwipeOverlayFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeOverlayFrameLayout swipeOverlayFrameLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeOverlayFrameLayout.com_bytedance_ies_uikit_layout_SwipeOverlayFrameLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeOverlayFrameLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.SwipeOverlayFrameLayout", "com_bytedance_ies_uikit_layout_SwipeOverlayFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SwipeOverlayFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSwipeEnabled = true;
        init(context);
    }

    public boolean onSwipeViewFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.mListener == null || Math.abs(motionEvent2.getY() - motionEvent.getY()) > this.mThresholdY) {
            return false;
        }
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        float fAbs3 = Math.abs(motionEvent2.getX() - motionEvent.getX());
        float fAbs4 = Math.abs(motionEvent2.getY() - motionEvent.getY());
        if (fAbs2 >= fAbs || fAbs4 >= fAbs3 || fAbs3 <= this.mMinFlingDistance) {
            return false;
        }
        if (f > 0.0f) {
            return this.mListener.onSwipeRight();
        }
        if (f >= 0.0f) {
            return false;
        }
        return this.mListener.onSwipeLeft();
    }
}
