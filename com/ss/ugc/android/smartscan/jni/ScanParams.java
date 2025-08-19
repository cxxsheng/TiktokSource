package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ScanParams {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getLoopTimes() {
        return SmartScanJNI.ScanParams_loopTimes_get(this.swigCPtr, this);
    }

    public int getScanInterval() {
        return SmartScanJNI.ScanParams_scanInterval_get(this.swigCPtr, this);
    }

    public ScanParams() {
        this(SmartScanJNI.new_ScanParams(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ScanParams(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public MapStringString getExtras() {
        long jScanParams_extras_get = SmartScanJNI.ScanParams_extras_get(this.swigCPtr, this);
        if (jScanParams_extras_get == 0) {
            return null;
        }
        return new MapStringString(jScanParams_extras_get, false);
    }

    public VecAlgorithmType getProcessors() {
        long jScanParams_processors_get = SmartScanJNI.ScanParams_processors_get(this.swigCPtr, this);
        if (jScanParams_processors_get == 0) {
            return null;
        }
        return new VecAlgorithmType(jScanParams_processors_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanParams scanParams) {
        if (scanParams == null) {
            return 0L;
        }
        return scanParams.swigCPtr;
    }

    public void setLoopTimes(int i) {
        SmartScanJNI.ScanParams_loopTimes_set(this.swigCPtr, this, i);
    }

    public void setScanInterval(int i) {
        SmartScanJNI.ScanParams_scanInterval_set(this.swigCPtr, this, i);
    }

    public void setExtras(MapStringString mapStringString) {
        SmartScanJNI.ScanParams_extras_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public void setProcessors(VecAlgorithmType vecAlgorithmType) {
        SmartScanJNI.ScanParams_processors_set(this.swigCPtr, this, VecAlgorithmType.getCPtr(vecAlgorithmType), vecAlgorithmType);
    }

    public ScanParams(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
