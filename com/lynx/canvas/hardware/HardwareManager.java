package com.lynx.canvas.hardware;

import X.AbstractC1775400wBz;
import X.InterfaceC1775420wC1;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class HardwareManager implements InterfaceC1775420wC1 {
    public static final ArrayList<Integer> LIZLLL;
    public final AbstractC1775400wBz LIZ;
    public final long LIZIZ;
    public boolean LIZJ;

    public static native void nativeNotifyGyroscopeData(long j, float f, float f2, float f3, long j2);

    public static native void nativeNotifyOrientationData(long j, float f, float f2, float f3, long j2);

    private void stopMonitorGyroscope() {
        AbstractC1775400wBz abstractC1775400wBz = this.LIZ;
        if (abstractC1775400wBz != null) {
            abstractC1775400wBz.LIZJ();
        }
    }

    static {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(new Integer(4));
        arrayList.add(new Integer(15));
        LIZLLL = arrayList;
    }

    private void release() {
        stopMonitorGyroscope();
        synchronized (this) {
            this.LIZJ = true;
            AbstractC1775400wBz abstractC1775400wBz = this.LIZ;
            if (abstractC1775400wBz != null) {
                abstractC1775400wBz.LIZ(null);
            }
        }
    }

    private void startMonitorGyroscope(int i) {
        AbstractC1775400wBz abstractC1775400wBz = this.LIZ;
        if (abstractC1775400wBz == null) {
            KryptonLLog.e("KryptonHardwareManager", "startMonitorGyroscope error: no sensor service");
        } else {
            abstractC1775400wBz.LIZIZ(i, LIZLLL);
        }
    }

    public static HardwareManager createInstance(long j, KryptonApp kryptonApp) {
        return new HardwareManager(j, kryptonApp);
    }

    public HardwareManager(long j, KryptonApp kryptonApp) {
        this.LIZIZ = j;
        AbstractC1775400wBz abstractC1775400wBz = (AbstractC1775400wBz) kryptonApp.LIZIZ(AbstractC1775400wBz.class);
        this.LIZ = abstractC1775400wBz;
        if (abstractC1775400wBz != null) {
            abstractC1775400wBz.LIZ(this);
        } else {
            KryptonLLog.e("KryptonHardwareManager", "no sensor service found");
        }
    }

    public final void LIZ(float f, float f2, float f3, long j) {
        synchronized (this) {
            if (!this.LIZJ) {
                nativeNotifyGyroscopeData(this.LIZIZ, f, f2, f3, j);
            }
        }
    }

    public final void LIZIZ(float f, float f2, float f3, long j) {
        synchronized (this) {
            if (!this.LIZJ) {
                nativeNotifyOrientationData(this.LIZIZ, f, f2, f3, j);
            }
        }
    }
}
