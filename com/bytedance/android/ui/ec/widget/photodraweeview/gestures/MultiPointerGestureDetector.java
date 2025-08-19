package com.bytedance.android.ui.ec.widget.photodraweeview.gestures;

import X.C1HIA;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MultiPointerGestureDetector {
    public static final C1HIA Companion = new Object() { // from class: X.1HIA
    };
    public int curPointerCount;
    public boolean isGestureInProgress;
    public int lastPointCount;
    public GestureListener<MultiPointerGestureDetector> listener;
    public final int[] mId = new int[2];
    public final float[] startX = new float[2];
    public final float[] startY = new float[2];
    public final float[] currentX = new float[2];
    public final float[] currentY = new float[2];
    public final float[] lastX = new float[2];
    public final float[] lastY = new float[2];

    public final int getCurPointerCount() {
        return this.curPointerCount;
    }

    public final float[] getCurrentX() {
        return this.currentX;
    }

    public final float[] getCurrentY() {
        return this.currentY;
    }

    public final int getLastPointCount() {
        return this.lastPointCount;
    }

    public final float[] getLastX() {
        return this.lastX;
    }

    public final float[] getLastY() {
        return this.lastY;
    }

    public final GestureListener<MultiPointerGestureDetector> getListener() {
        return this.listener;
    }

    public final float[] getStartX() {
        return this.startX;
    }

    public final float[] getStartY() {
        return this.startY;
    }

    public final boolean isGestureInProgress() {
        return this.isGestureInProgress;
    }

    private final void updateGesture() {
        GestureListener<MultiPointerGestureDetector> gestureListener = this.listener;
        if (gestureListener != null) {
            gestureListener.onGestureUpdate(this);
        }
    }

    private final void startGesture() {
        this.isGestureInProgress = true;
        GestureListener<MultiPointerGestureDetector> gestureListener = this.listener;
        if (gestureListener != null) {
            gestureListener.onGestureBegin(this);
        }
    }

    private final void stopGesture() {
        GestureListener<MultiPointerGestureDetector> gestureListener = this.listener;
        if (gestureListener != null) {
            gestureListener.onGestureEnd(this);
        }
        reset();
    }

    private final void reset() {
        int i = 0;
        this.isGestureInProgress = false;
        this.curPointerCount = 0;
        this.lastPointCount = 0;
        do {
            this.mId[i] = -1;
            this.startX[i] = 0.0f;
            this.startY[i] = 0.0f;
            this.currentX[i] = 0.0f;
            this.currentY[i] = 0.0f;
            this.lastX[i] = 0.0f;
            this.lastY[i] = 0.0f;
            i++;
        } while (i < 2);
    }

    public final void setListener(GestureListener<MultiPointerGestureDetector> gestureListener) {
        this.listener = gestureListener;
    }

    private final void updatePointersOnMove(MotionEvent motionEvent) {
        this.lastPointCount = this.curPointerCount;
        int i = 0;
        do {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mId[i]);
            if (iFindPointerIndex != -1) {
                float[] fArr = this.lastX;
                float[] fArr2 = this.currentX;
                fArr[i] = fArr2[i];
                this.lastY[i] = this.currentY[i];
                fArr2[i] = motionEvent.getX(iFindPointerIndex);
                this.currentY[i] = motionEvent.getY(iFindPointerIndex);
            }
            i++;
        } while (i < 2);
    }

    private final void updatePointersOnTap(MotionEvent motionEvent) {
        motionEvent.getAction();
        this.lastPointCount = this.curPointerCount;
        int i = 0;
        this.curPointerCount = 0;
        do {
            int pressedPointerIndex = getPressedPointerIndex(motionEvent, i);
            if (pressedPointerIndex == -1) {
                this.mId[i] = -1;
            } else {
                this.mId[i] = motionEvent.getPointerId(pressedPointerIndex);
                this.lastX[i] = motionEvent.getX(pressedPointerIndex);
                float[] fArr = this.startX;
                float f = this.lastX[i];
                fArr[i] = f;
                this.currentX[i] = f;
                this.lastY[i] = motionEvent.getY(pressedPointerIndex);
                float[] fArr2 = this.startY;
                float f2 = this.lastY[i];
                fArr2[i] = f2;
                this.currentY[i] = f2;
                this.curPointerCount++;
            }
            i++;
        } while (i < 2);
    }

    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                updatePointersOnTap(event);
                                if (this.curPointerCount == 0) {
                                    stopGesture();
                                } else {
                                    updateGesture();
                                    return true;
                                }
                            }
                        } else {
                            updatePointersOnTap(event);
                            updateGesture();
                            return true;
                        }
                    } else {
                        stopGesture();
                        return true;
                    }
                } else {
                    updatePointersOnMove(event);
                    GestureListener<MultiPointerGestureDetector> gestureListener = this.listener;
                    if (gestureListener != null) {
                        gestureListener.onGestureUpdate(this);
                        return true;
                    }
                }
                return true;
            }
            updatePointersOnTap(event);
            if (this.curPointerCount == 0) {
                stopGesture();
                return true;
            }
            updateGesture();
            return true;
        }
        startGesture();
        updatePointersOnTap(event);
        return true;
    }

    private final int getPressedPointerIndex(MotionEvent motionEvent, int i) {
        int pointerCount = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if ((actionMasked == 1 || actionMasked == 6) && i >= actionIndex) {
            i++;
        }
        if (i >= pointerCount) {
            return -1;
        }
        return i;
    }
}
