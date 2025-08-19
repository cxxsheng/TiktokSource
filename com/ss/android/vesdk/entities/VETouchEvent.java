package com.ss.android.vesdk.entities;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.entities.VENormalTouchEvent;

/* loaded from: classes30.dex */
public abstract class VETouchEvent {
    public float LIZ;
    public float LIZIZ;

    public enum TouchEventType {
        NormalTouchEvent,
        GestureTouchEvent
    }

    public abstract TEBundle LIZIZ();

    public static VENormalTouchEvent LIZ(int i, VENormalTouchEvent.NormalTouchEventType normalTouchEventType, float f, float f2, float f3, float f4, int i2) {
        VENormalTouchEvent vENormalTouchEvent = new VENormalTouchEvent();
        vENormalTouchEvent.LIZJ = i;
        vENormalTouchEvent.LIZLLL = i2;
        vENormalTouchEvent.LJ = normalTouchEventType;
        vENormalTouchEvent.LIZ = f;
        vENormalTouchEvent.LIZIZ = f2;
        vENormalTouchEvent.LJFF = f3;
        vENormalTouchEvent.LJI = f4;
        return vENormalTouchEvent;
    }
}
