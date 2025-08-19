package com.relax;

import X.C1I06;
import X.C1I0F;
import X.C1I0G;
import X.C1I0J;
import X.C1I0L;
import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public final class RelaxJNI {
    public C1I0J LIZ;
    public TimingTracker LIZIZ;
    public C1I0L LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final BackendWorkerJNI LJFF;

    private native ByteBuffer nativeGetAllTimingInfo(long j);

    private native long nativeGetRawEngine(long j);

    private native long nativeGetRawWorker(long j);

    private native long nativeInitRelaxEngine(RelaxJNI relaxJNI, BackendWorkerJNI backendWorkerJNI);

    private native void nativeOnEnterBackground(long j);

    private native void nativeOnEnterForeground(long j);

    private native double[] nativeOnMeasure(long j, double d, double d2);

    private native void nativeSetTiming(long j, String str, String str2, long j2);

    private native void nativeUpdateViewport(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, float f2, boolean z);

    public final ByteBuffer LIZ() {
        return nativeGetAllTimingInfo(this.LIZLLL);
    }

    public final long LIZIZ() {
        return nativeGetRawWorker(this.LIZLLL);
    }

    public final void LIZJ() {
        nativeOnEnterBackground(this.LIZLLL);
    }

    public final void LIZLLL() {
        nativeOnEnterForeground(this.LIZLLL);
    }

    public void onReportFMP() {
        TimingTracker timingTracker = this.LIZIZ;
        if (timingTracker != null) {
            timingTracker.onFirstFMP();
        }
    }

    public void onRequestFrame() {
        C1I0L c1i0l = this.LIZJ;
        if (c1i0l != null) {
            ((C1I0F) c1i0l).LIZ.requestLayout();
        }
    }

    public RelaxJNI() {
        BackendWorkerJNI backendWorkerJNI = new BackendWorkerJNI(0);
        this.LJFF = backendWorkerJNI;
        long jNativeInitRelaxEngine = nativeInitRelaxEngine(this, backendWorkerJNI);
        this.LIZLLL = jNativeInitRelaxEngine;
        this.LJ = nativeGetRawEngine(jNativeInitRelaxEngine);
        backendWorkerJNI.LIZIZ(jNativeInitRelaxEngine);
    }

    public void onReportTimingSetup(ByteBuffer byteBuffer) {
        TimingTracker timingTracker = this.LIZIZ;
        if (timingTracker != null) {
            timingTracker.onReportTimingSetup(byteBuffer);
        }
    }

    public final void LJI(C1I06 c1i06) {
        boolean z;
        long j = this.LIZLLL;
        int i = c1i06.LIZ;
        int i2 = c1i06.LIZIZ;
        int i3 = c1i06.LJI;
        int i4 = c1i06.LJIIIIZZ;
        int i5 = c1i06.LJII;
        int i6 = c1i06.LJIIIZ;
        int i7 = c1i06.LJFF;
        float f = c1i06.LJ;
        float f2 = c1i06.LIZJ;
        if ((c1i06.LIZLLL & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        nativeUpdateViewport(j, i, i2, i3, i4, i5, i6, i7, f, f2, z);
    }

    public final double[] LJ(double d, double d2) {
        return nativeOnMeasure(this.LIZLLL, d, d2);
    }

    public void onRootSizeChanged(int i, int i2) {
        C1I0J c1i0j = this.LIZ;
        if (c1i0j != null) {
            RelaxView relaxView = ((C1I0G) c1i0j).LIZ;
            if (relaxView.p == i && relaxView.o == i2) {
                return;
            }
            relaxView.p = i;
            relaxView.o = i2;
        }
    }

    public void onReportTimingUpdate(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, String str) {
        TimingTracker timingTracker = this.LIZIZ;
        if (timingTracker != null) {
            timingTracker.onReportTimingUpdate(byteBuffer, byteBuffer2, str);
        }
    }

    public final void LJFF(long j, String str, String str2) {
        nativeSetTiming(this.LIZLLL, str, str2, j);
    }
}
