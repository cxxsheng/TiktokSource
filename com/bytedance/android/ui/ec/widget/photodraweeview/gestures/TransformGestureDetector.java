package com.bytedance.android.ui.ec.widget.photodraweeview.gestures;

import X.C1HIB;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TransformGestureDetector implements GestureListener<MultiPointerGestureDetector> {
    public static final C1HIB Companion = new Object() { // from class: X.1HIB
    };
    public float deltaScale;
    public float deltaTranslationX;
    public float deltaTranslationY;
    public final MultiPointerGestureDetector detector;
    public int gestureIntent;
    public final ArrayList<Integer> ignoreGestureIntents;
    public boolean isGestureInProgress;
    public boolean isMultiPointer;
    public boolean isPointerCountChanged;
    public boolean isSinglePointer;
    public LinkedList<GestureListener<TransformGestureDetector>> listeners = new LinkedList<>();
    public float pivotX;
    public float pivotY;
    public float scale;
    public float translationX;
    public float translationY;

    public final float getDeltaScale() {
        return this.deltaScale;
    }

    public final float getDeltaTranslationX() {
        return this.deltaTranslationX;
    }

    public final float getDeltaTranslationY() {
        return this.deltaTranslationY;
    }

    public final int getGestureIntent() {
        return this.gestureIntent;
    }

    public final LinkedList<GestureListener<TransformGestureDetector>> getListeners() {
        return this.listeners;
    }

    public final float getPivotX() {
        return this.pivotX;
    }

    public final float getPivotY() {
        return this.pivotY;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    public final boolean isGestureInProgress() {
        return this.detector.isGestureInProgress();
    }

    public final boolean isMultiPointer() {
        if (this.detector.getCurPointerCount() > 1) {
            return true;
        }
        return false;
    }

    public final boolean isSinglePointer() {
        if (this.detector.getCurPointerCount() == 1) {
            return true;
        }
        return false;
    }

    private final void reset() {
        this.scale = 1.0f;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        this.pivotX = 0.0f;
        this.pivotY = 0.0f;
        this.deltaTranslationX = 0.0f;
        this.deltaTranslationY = 0.0f;
        this.deltaScale = 1.0f;
        this.gestureIntent = 0;
    }

    public final boolean isPointerCountChanged() {
        if (this.detector.getCurPointerCount() != this.detector.getLastPointCount()) {
            return true;
        }
        return false;
    }

    public TransformGestureDetector() {
        MultiPointerGestureDetector multiPointerGestureDetector = new MultiPointerGestureDetector();
        this.detector = multiPointerGestureDetector;
        this.ignoreGestureIntents = new ArrayList<>();
        this.scale = 1.0f;
        this.deltaScale = 1.0f;
        multiPointerGestureDetector.setListener(this);
    }

    public final void setListeners(LinkedList<GestureListener<TransformGestureDetector>> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        this.listeners = linkedList;
    }

    public final void addListener(GestureListener<TransformGestureDetector> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.detector.onTouchEvent(event);
    }

    public final void removeListener(GestureListener<TransformGestureDetector> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public final void ignoreInitGestureIntent(int i) {
        if (!this.ignoreGestureIntents.contains(Integer.valueOf(i))) {
            this.ignoreGestureIntents.add(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureBegin(MultiPointerGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        Iterator<GestureListener<TransformGestureDetector>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onGestureBegin(this);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureEnd(MultiPointerGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        Iterator<GestureListener<TransformGestureDetector>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onGestureEnd(this);
        }
        reset();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureUpdate(MultiPointerGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (!isSinglePointer()) {
            float f = detector.getStartX()[1] - detector.getStartX()[0];
            float f2 = detector.getStartY()[1] - detector.getStartY()[0];
            float f3 = detector.getCurrentX()[1] - detector.getCurrentX()[0];
            float f4 = detector.getCurrentY()[1] - detector.getCurrentY()[0];
            float fHypot = (float) Math.hypot(f, f2);
            float fHypot2 = (float) Math.hypot(f3, f4);
            float f5 = this.scale;
            float f6 = fHypot2 / fHypot;
            this.scale = f6;
            this.deltaScale = f6 / f5;
            this.pivotX = calcAverage(detector.getCurrentX(), detector.getCurPointerCount());
            this.pivotY = calcAverage(detector.getCurrentY(), detector.getCurPointerCount());
        } else {
            this.scale = 1.0f;
            this.deltaScale = 1.0f;
        }
        float fCalcAverage = calcAverage(detector.getCurrentX(), detector.getCurPointerCount()) - calcAverage(detector.getLastX(), detector.getCurPointerCount());
        this.deltaTranslationX = fCalcAverage;
        this.translationX += fCalcAverage;
        float fCalcAverage2 = calcAverage(detector.getCurrentY(), detector.getCurPointerCount()) - calcAverage(detector.getLastY(), detector.getCurPointerCount());
        this.deltaTranslationY = fCalcAverage2;
        this.translationY += fCalcAverage2;
        if (isSinglePointer()) {
            if (this.gestureIntent == 0) {
                if (Math.abs(this.translationX) - Math.abs(this.translationY) >= 0.0f) {
                    if (this.translationX < -10.0f && !this.ignoreGestureIntents.contains(1)) {
                        this.gestureIntent = 1;
                    }
                    if (this.translationX > 10.0f && !this.ignoreGestureIntents.contains(3)) {
                        this.gestureIntent = 3;
                    }
                } else {
                    if (this.translationY < -10.0f && !this.ignoreGestureIntents.contains(2)) {
                        this.gestureIntent = 2;
                    }
                    if (this.translationY > 10.0f && !this.ignoreGestureIntents.contains(4)) {
                        this.gestureIntent = 4;
                    }
                }
            }
        } else {
            this.gestureIntent = -1;
        }
        Iterator<GestureListener<TransformGestureDetector>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onGestureUpdate(this);
        }
    }

    private final float calcAverage(float[] fArr, int i) {
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f += fArr[i2];
        }
        if (i <= 0) {
            return 0.0f;
        }
        return f / i;
    }
}
