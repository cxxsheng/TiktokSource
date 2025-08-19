package com.ss.android.vesdk.entities;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.entities.VETouchEvent;

/* loaded from: classes30.dex */
public final class VENormalTouchEvent extends VETouchEvent {
    public int LIZJ;
    public int LIZLLL;
    public NormalTouchEventType LJ;
    public float LJFF;
    public float LJI;

    public enum NormalTouchEventType {
        BEGAN,
        MOVED,
        STATIONARY,
        ENDED,
        CANCELED
    }

    public final VETouchEvent.TouchEventType LIZJ() {
        return VETouchEvent.TouchEventType.NormalTouchEvent;
    }

    @Override // com.ss.android.vesdk.entities.VETouchEvent
    public final TEBundle LIZIZ() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TouchEventType", LIZJ().ordinal());
        tEBundleObtain.setInt("ProcessTouchEventType", this.LJ.ordinal());
        tEBundleObtain.setInt("PointerID", this.LIZJ);
        tEBundleObtain.setFloat("x", this.LIZ);
        tEBundleObtain.setFloat("y", this.LIZIZ);
        tEBundleObtain.setFloat("force", this.LJFF);
        tEBundleObtain.setFloat("majorRadius", this.LJI);
        tEBundleObtain.setInt("pointerCount", this.LIZLLL);
        return tEBundleObtain;
    }
}
