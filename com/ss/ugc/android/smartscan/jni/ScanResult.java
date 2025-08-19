package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes49.dex */
public class ScanResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getClarityScore() {
        return SmartScanJNI.ScanResult_clarityScore_get(this.swigCPtr, this);
    }

    public ScanResult() {
        this(SmartScanJNI.new_ScanResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ScanResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public MapStringFloat getRecognitionResult() {
        long jScanResult_recognitionResult_get = SmartScanJNI.ScanResult_recognitionResult_get(this.swigCPtr, this);
        if (jScanResult_recognitionResult_get == 0) {
            return null;
        }
        return new MapStringFloat(jScanResult_recognitionResult_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanResult scanResult) {
        if (scanResult == null) {
            return 0L;
        }
        return scanResult.swigCPtr;
    }

    public void setClarityScore(float f) {
        SmartScanJNI.ScanResult_clarityScore_set(this.swigCPtr, this, f);
    }

    public void setRecognitionResult(MapStringFloat mapStringFloat) {
        SmartScanJNI.ScanResult_recognitionResult_set(this.swigCPtr, this, MapStringFloat.getCPtr(mapStringFloat), mapStringFloat);
    }

    public ScanResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
