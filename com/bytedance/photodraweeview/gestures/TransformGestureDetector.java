package com.bytedance.photodraweeview.gestures;

import X.C1HI3;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TransformGestureDetector implements GestureListener<C1HI3> {
    public final LinkedList<GestureListener<TransformGestureDetector>> a = new LinkedList<>();
    public final C1HI3 b;
    public final ArrayList<Integer> c;
    public float d;
    public float e;
    public float f;
    public float g;
    public int gestureIntent;
    public float h;
    public float i;
    public float j;
    public float k;

    public final int getGestureIntent() {
        return this.gestureIntent;
    }

    public final boolean isMultiPointer() {
        if (this.b.LIZ > 1) {
            return true;
        }
        return false;
    }

    public TransformGestureDetector() {
        C1HI3 c1hi3 = new C1HI3();
        this.b = c1hi3;
        this.c = new ArrayList<>();
        this.d = 1.0f;
        this.k = 1.0f;
        c1hi3.LJIIIZ = this;
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public final void onGestureBegin(C1HI3 detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        Iterator<GestureListener<TransformGestureDetector>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onGestureBegin(this);
        }
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public final void onGestureEnd(C1HI3 detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        Iterator<GestureListener<TransformGestureDetector>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onGestureEnd(this);
        }
        this.d = 1.0f;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 1.0f;
        this.gestureIntent = 0;
    }

    public final boolean LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1HI3 c1hi3 = this.b;
        c1hi3.getClass();
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                c1hi3.LIZIZ(event);
                                if (c1hi3.LIZ == 0) {
                                    c1hi3.LIZ();
                                } else {
                                    GestureListener<C1HI3> gestureListener = c1hi3.LJIIIZ;
                                    if (gestureListener != null) {
                                        gestureListener.onGestureUpdate(c1hi3);
                                        return true;
                                    }
                                }
                            }
                        } else {
                            c1hi3.LIZIZ(event);
                            GestureListener<C1HI3> gestureListener2 = c1hi3.LJIIIZ;
                            if (gestureListener2 != null) {
                                gestureListener2.onGestureUpdate(c1hi3);
                                return true;
                            }
                        }
                    } else {
                        c1hi3.LIZ();
                        return true;
                    }
                } else {
                    c1hi3.LIZIZ = c1hi3.LIZ;
                    int i = 0;
                    do {
                        int iFindPointerIndex = event.findPointerIndex(c1hi3.LIZJ[i]);
                        if (iFindPointerIndex != -1) {
                            float[] fArr = c1hi3.LJII;
                            float[] fArr2 = c1hi3.LJFF;
                            fArr[i] = fArr2[i];
                            c1hi3.LJIIIIZZ[i] = c1hi3.LJI[i];
                            fArr2[i] = event.getX(iFindPointerIndex);
                            c1hi3.LJI[i] = event.getY(iFindPointerIndex);
                        }
                        i++;
                    } while (i < 2);
                    GestureListener<C1HI3> gestureListener3 = c1hi3.LJIIIZ;
                    if (gestureListener3 != null) {
                        gestureListener3.onGestureUpdate(c1hi3);
                        return true;
                    }
                }
            } else {
                c1hi3.LIZIZ(event);
                if (c1hi3.LIZ == 0) {
                    c1hi3.LIZ();
                    return true;
                }
                GestureListener<C1HI3> gestureListener4 = c1hi3.LJIIIZ;
                if (gestureListener4 != null) {
                    gestureListener4.onGestureUpdate(c1hi3);
                    return true;
                }
            }
            return true;
        }
        GestureListener<C1HI3> gestureListener5 = c1hi3.LJIIIZ;
        if (gestureListener5 != null) {
            gestureListener5.onGestureBegin(c1hi3);
        }
        c1hi3.LIZIZ(event);
        return true;
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public final void onGestureUpdate(C1HI3 c1hi3) {
        C1HI3 detector = c1hi3;
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (this.b.LIZ == 1) {
            this.d = 1.0f;
            this.k = 1.0f;
        } else {
            float[] fArr = detector.LIZLLL;
            float f = fArr[1] - fArr[0];
            float[] fArr2 = detector.LJ;
            float f2 = fArr2[1] - fArr2[0];
            float[] fArr3 = detector.LJFF;
            float f3 = fArr3[1] - fArr3[0];
            float[] fArr4 = detector.LJI;
            float f4 = fArr4[1] - fArr4[0];
            float fHypot = (float) Math.hypot(f, f2);
            float fHypot2 = (float) Math.hypot(f3, f4);
            float f5 = this.d;
            float f6 = fHypot2 / fHypot;
            this.d = f6;
            this.k = f6 / f5;
            this.g = LIZ(detector.LJFF, detector.LIZ);
            this.h = LIZ(detector.LJI, detector.LIZ);
        }
        float fLIZ = LIZ(detector.LJFF, detector.LIZ) - LIZ(detector.LJII, detector.LIZ);
        this.i = fLIZ;
        this.e += fLIZ;
        float fLIZ2 = LIZ(detector.LJI, detector.LIZ) - LIZ(detector.LJIIIIZZ, detector.LIZ);
        this.j = fLIZ2;
        this.f += fLIZ2;
        if (this.b.LIZ == 1) {
            if (this.gestureIntent == 0) {
                if (Math.abs(this.e) - Math.abs(this.f) >= 0) {
                    if (this.e < -10 && !this.c.contains(1)) {
                        this.gestureIntent = 1;
                    }
                    if (this.e > 10 && !this.c.contains(3)) {
                        this.gestureIntent = 3;
                    }
                } else {
                    if (this.f < -10 && !this.c.contains(2)) {
                        this.gestureIntent = 2;
                    }
                    if (this.f > 10 && !this.c.contains(4)) {
                        this.gestureIntent = 4;
                    }
                }
            }
        } else {
            this.gestureIntent = -1;
        }
        Iterator<GestureListener<TransformGestureDetector>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onGestureUpdate(this);
        }
    }

    public final float LIZ(float[] fArr, int i) {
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
