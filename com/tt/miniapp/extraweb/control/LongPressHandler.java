package com.tt.miniapp.extraweb.control;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;

/* loaded from: classes4.dex */
public class LongPressHandler implements View.OnTouchListener {
    public OnPressListener mLongPressListener;
    public final long mPressTimeThreshold;
    public DoublePoint mTouchEndPoint;
    public final float mTouchSlop;
    public DoublePoint mTouchStartPoint;
    public long mTouchStartTime;

    public interface OnPressListener {
        boolean onDown(MotionEvent motionEvent);

        boolean onMove(MotionEvent motionEvent);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public static class DoublePoint {
        public double x;
        public double y;

        public DoublePoint() {
        }
    }

    public void setOnPressListener(OnPressListener onPressListener) {
        this.mLongPressListener = onPressListener;
    }

    public LongPressHandler(View view) {
        this.mTouchStartPoint = new DoublePoint();
        this.mTouchEndPoint = new DoublePoint();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, this);
        this.mTouchSlop = ViewConfiguration.get(view.getContext()).getScaledEdgeSlop();
        this.mPressTimeThreshold = ViewConfiguration.getLongPressTimeout();
    }

    private double calculateDistanceBetween(DoublePoint doublePoint, DoublePoint doublePoint2) {
        return Math.sqrt(Math.pow(doublePoint.x - doublePoint2.x, 2.0d) + Math.pow(doublePoint.y - doublePoint2.y, 2.0d));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        OnPressListener onPressListener;
        OnPressListener onPressListener2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (onPressListener2 = this.mLongPressListener) != null) {
                    return onPressListener2.onMove(motionEvent);
                }
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mTouchStartTime;
            this.mTouchEndPoint.x = motionEvent.getRawX();
            this.mTouchEndPoint.y = motionEvent.getRawY();
            if (calculateDistanceBetween(this.mTouchStartPoint, this.mTouchEndPoint) <= this.mTouchSlop && jCurrentTimeMillis <= this.mPressTimeThreshold && (onPressListener = this.mLongPressListener) != null) {
                return onPressListener.onSingleTapUp(motionEvent);
            }
            return false;
        }
        this.mTouchStartPoint.x = motionEvent.getRawX();
        this.mTouchStartPoint.y = motionEvent.getRawY();
        this.mTouchStartTime = System.currentTimeMillis();
        OnPressListener onPressListener3 = this.mLongPressListener;
        if (onPressListener3 != null) {
            return onPressListener3.onDown(motionEvent);
        }
        return false;
    }
}
