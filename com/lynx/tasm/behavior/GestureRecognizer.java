package com.lynx.tasm.behavior;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes46.dex */
public class GestureRecognizer {
    public static int LONGPRESS_TIMEOUT = ViewConfiguration.getLongPressTimeout();
    public static final int TAP_TIMEOUT = ViewConfiguration.getTapTimeout();
    public boolean mAlwaysInBiggerTapRegion;
    public boolean mAlwaysInTapRegion;
    public MotionEvent mCurrentDownEvent;
    public OnDoubleTapListener mDoubleTapListener;
    public final Handler mHandler;
    public boolean mIgnoreMultitouch;
    public boolean mInLongPress;
    public boolean mIsDoubleTapping;
    public boolean mIsLongpressEnabled;
    public float mLastMotionX;
    public float mLastMotionY;
    public final OnGestureListener mListener;
    public MotionEvent mPreviousUpEvent;
    public boolean mStillDown;
    public int mTouchSlopSquare;

    public interface OnDoubleTapListener {
        boolean onDoubleTap(MotionEvent motionEvent);

        boolean onDoubleTapEvent(MotionEvent motionEvent);

        boolean onSingleTapConfirmed(MotionEvent motionEvent);
    }

    public interface OnGestureListener {
        boolean onDown(MotionEvent motionEvent);

        boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

        void onLongPress(MotionEvent motionEvent);

        boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

        void onShowPress(MotionEvent motionEvent);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public static class SimpleOnGestureListener implements OnGestureListener, OnDoubleTapListener {
        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public boolean isLongpressEnabled() {
        return this.mIsLongpressEnabled;
    }

    private void cancel() {
        QmiHandler.removeMessages2(this.mHandler, 1);
        QmiHandler.removeMessages2(this.mHandler, 2);
        QmiHandler.removeMessages2(this.mHandler, 3);
        this.mStillDown = false;
        this.mAlwaysInTapRegion = false;
        this.mAlwaysInBiggerTapRegion = false;
        if (this.mInLongPress) {
            this.mInLongPress = false;
        }
    }

    public void dispatchLongPress() {
        QmiHandler.removeMessages2(this.mHandler, 3);
        this.mInLongPress = true;
        this.mListener.onLongPress(this.mCurrentDownEvent);
    }

    public void setIsLongpressEnabled(boolean z) {
        this.mIsLongpressEnabled = z;
    }

    public void setLongPressTimeout(int i) {
        LONGPRESS_TIMEOUT = i;
    }

    public void setOnDoubleTapListener(OnDoubleTapListener onDoubleTapListener) {
        this.mDoubleTapListener = onDoubleTapListener;
    }

    public class GestureHandler extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_lynx_tasm_behavior_GestureRecognizer$GestureHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public GestureHandler() {
        }

        public void com_lynx_tasm_behavior_GestureRecognizer$GestureHandler_fork_by_async_handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        GestureRecognizer gestureRecognizer = GestureRecognizer.this;
                        OnDoubleTapListener onDoubleTapListener = gestureRecognizer.mDoubleTapListener;
                        if (onDoubleTapListener != null && !gestureRecognizer.mStillDown) {
                            onDoubleTapListener.onSingleTapConfirmed(gestureRecognizer.mCurrentDownEvent);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown message ");
                    sb.append(message);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
                GestureRecognizer.this.dispatchLongPress();
                return;
            }
            GestureRecognizer gestureRecognizer2 = GestureRecognizer.this;
            gestureRecognizer2.mListener.onShowPress(gestureRecognizer2.mCurrentDownEvent);
        }

        public GestureHandler(Handler handler) {
            super(handler.getLooper());
        }
    }

    public GestureRecognizer(OnGestureListener onGestureListener) {
        this(null, onGestureListener, null);
    }

    public void updateTouchSlop(Context context) {
        int scaledTouchSlop;
        if (context == null) {
            scaledTouchSlop = ViewConfiguration.getTouchSlop();
        } else {
            scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        }
        this.mTouchSlopSquare = scaledTouchSlop * scaledTouchSlop;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        float x = motionEvent.getX();
        int i = action & 255;
        int i2 = 1;
        boolean zOnSingleTapUp = false;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i == 6 && this.mIgnoreMultitouch && motionEvent.getPointerCount() == 2) {
                                if (((action & 65280) >> 8) != 0) {
                                    i2 = 0;
                                }
                                this.mLastMotionX = motionEvent.getX(i2);
                                this.mLastMotionY = motionEvent.getY(i2);
                            }
                        } else if (this.mIgnoreMultitouch) {
                            cancel();
                            return false;
                        }
                    } else {
                        cancel();
                        return false;
                    }
                } else {
                    if (this.mInLongPress || (this.mIgnoreMultitouch && motionEvent.getPointerCount() > 1)) {
                        return false;
                    }
                    float f = this.mLastMotionX - x;
                    float f2 = this.mLastMotionY - y;
                    if (!this.mIsDoubleTapping) {
                        if (this.mAlwaysInTapRegion) {
                            int x2 = (int) (x - this.mCurrentDownEvent.getX());
                            int y2 = (int) (y - this.mCurrentDownEvent.getY());
                            if ((x2 * x2) + (y2 * y2) > this.mTouchSlopSquare) {
                                boolean zOnScroll = this.mListener.onScroll(this.mCurrentDownEvent, motionEvent, f, f2);
                                this.mLastMotionX = x;
                                this.mLastMotionY = y;
                                this.mAlwaysInTapRegion = false;
                                QmiHandler.removeMessages2(this.mHandler, 3);
                                QmiHandler.removeMessages2(this.mHandler, 1);
                                QmiHandler.removeMessages2(this.mHandler, 2);
                                return zOnScroll;
                            }
                        } else if (Math.abs(f) >= 1.0f || Math.abs(f2) >= 1.0f) {
                            boolean zOnScroll2 = this.mListener.onScroll(this.mCurrentDownEvent, motionEvent, f, f2);
                            this.mLastMotionX = x;
                            this.mLastMotionY = y;
                            return zOnScroll2;
                        }
                    }
                }
                return false;
            }
            this.mStillDown = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (!this.mIsDoubleTapping) {
                if (this.mInLongPress) {
                    QmiHandler.removeMessages2(this.mHandler, 3);
                    this.mInLongPress = false;
                } else if (this.mAlwaysInTapRegion) {
                    zOnSingleTapUp = this.mListener.onSingleTapUp(motionEvent);
                }
            }
            MotionEvent motionEvent2 = this.mPreviousUpEvent;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.mPreviousUpEvent = motionEventObtain;
            QmiHandler.removeMessages2(this.mHandler, 1);
            QmiHandler.removeMessages2(this.mHandler, 2);
            return zOnSingleTapUp;
        }
        this.mLastMotionX = x;
        this.mLastMotionY = y;
        MotionEvent motionEvent3 = this.mCurrentDownEvent;
        if (motionEvent3 != null) {
            motionEvent3.recycle();
        }
        this.mCurrentDownEvent = MotionEvent.obtain(motionEvent);
        this.mAlwaysInTapRegion = true;
        this.mAlwaysInBiggerTapRegion = true;
        this.mStillDown = true;
        this.mInLongPress = false;
        if (this.mIsLongpressEnabled) {
            QmiHandler.removeMessages2(this.mHandler, 2);
            this.mHandler.sendEmptyMessageAtTime(2, this.mCurrentDownEvent.getDownTime() + TAP_TIMEOUT + LONGPRESS_TIMEOUT);
        }
        this.mHandler.sendEmptyMessageAtTime(1, this.mCurrentDownEvent.getDownTime() + TAP_TIMEOUT);
        return false | this.mListener.onDown(motionEvent);
    }

    public GestureRecognizer(OnGestureListener onGestureListener, Handler handler) {
        this(null, onGestureListener, handler);
    }

    public GestureRecognizer(Context context, OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    private void init(Context context, boolean z) {
        if (this.mListener != null) {
            this.mIsLongpressEnabled = true;
            this.mIgnoreMultitouch = z;
            updateTouchSlop(context);
            return;
        }
        throw new NullPointerException("OnGestureListener must not be null");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GestureRecognizer(Context context, OnGestureListener onGestureListener, Handler handler) {
        boolean z;
        if (context != null && context.getApplicationInfo().targetSdkVersion >= 8) {
            z = true;
        } else {
            z = false;
        }
        this(context, onGestureListener, handler, z);
    }

    public GestureRecognizer(Context context, OnGestureListener onGestureListener, Handler handler, boolean z) {
        if (handler != null) {
            GestureHandler gestureHandler = new GestureHandler(handler);
            QmiHandler.setName2(gestureHandler, "GestureRecognizer_<init>_mHandler");
            this.mHandler = gestureHandler;
        } else {
            GestureHandler gestureHandler2 = new GestureHandler();
            QmiHandler.setName2(gestureHandler2, "GestureRecognizer_<init>_mHandler");
            this.mHandler = gestureHandler2;
        }
        this.mListener = onGestureListener;
        if (onGestureListener instanceof OnDoubleTapListener) {
            setOnDoubleTapListener((OnDoubleTapListener) onGestureListener);
        }
        init(context, z);
    }
}
