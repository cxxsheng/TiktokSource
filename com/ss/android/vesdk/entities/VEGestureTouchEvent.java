package com.ss.android.vesdk.entities;

import X.C1762310vqs;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.entities.VETouchEvent;

/* loaded from: classes30.dex */
public final class VEGestureTouchEvent extends VETouchEvent {
    public float LIZJ;
    public float LIZLLL;
    public GestureEventType LJ;
    public GestureType LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;

    public enum GestureEventType {
        TOUCH,
        TOUCH_DOWN,
        TOUCH_UP,
        TOUCH_LONG,
        PAN,
        SCALE,
        ROTATE,
        DB_CLICK,
        CANCELLED
    }

    public enum GestureType {
        UNKNOWN,
        TAP,
        PAN,
        ROTATE,
        SCALE,
        LONG_PRESS
    }

    public final VETouchEvent.TouchEventType LIZJ() {
        return VETouchEvent.TouchEventType.GestureTouchEvent;
    }

    @Override // com.ss.android.vesdk.entities.VETouchEvent
    public final TEBundle LIZIZ() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TouchEventType", LIZJ().ordinal());
        tEBundleObtain.setInt("processGestureEventType", this.LJ.ordinal());
        switch (C1762310vqs.LIZ[this.LJ.ordinal()]) {
            case 1:
            case 2:
            case 3:
                tEBundleObtain.setFloat("x", this.LIZ);
                tEBundleObtain.setFloat("y", this.LIZIZ);
                break;
            case 4:
            case 5:
                tEBundleObtain.setFloat("x", this.LIZ);
                tEBundleObtain.setFloat("y", this.LIZIZ);
                tEBundleObtain.setInt("gestureType", this.LJFF.ordinal());
                break;
            case 6:
                tEBundleObtain.setFloat("x", this.LIZ);
                tEBundleObtain.setFloat("y", this.LIZIZ);
                tEBundleObtain.setFloat("dx", this.LIZJ);
                tEBundleObtain.setFloat("dy", this.LIZLLL);
                tEBundleObtain.setFloat("factor", this.LJII);
                break;
            case 7:
                tEBundleObtain.setFloat("scale", this.LJI);
                tEBundleObtain.setFloat("factor", this.LJII);
                break;
            case 8:
                tEBundleObtain.setFloat("rotation", this.LJIIIIZZ);
                tEBundleObtain.setFloat("factor", this.LJII);
                break;
        }
        return tEBundleObtain;
    }
}
