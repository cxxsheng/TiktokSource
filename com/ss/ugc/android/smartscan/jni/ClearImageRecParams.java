package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ClearImageRecParams {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getFailureThreshold() {
        return SmartScanJNI.ClearImageRecParams_failureThreshold_get(this.swigCPtr, this);
    }

    public float getIdealThreshold() {
        return SmartScanJNI.ClearImageRecParams_idealThreshold_get(this.swigCPtr, this);
    }

    public int getMaxLoopTimes() {
        return SmartScanJNI.ClearImageRecParams_maxLoopTimes_get(this.swigCPtr, this);
    }

    public ClearImageRecParams() {
        this(SmartScanJNI.new_ClearImageRecParams(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ClearImageRecParams(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ClearImageRecParams clearImageRecParams) {
        if (clearImageRecParams == null) {
            return 0L;
        }
        return clearImageRecParams.swigCPtr;
    }

    public void setFailureThreshold(float f) {
        SmartScanJNI.ClearImageRecParams_failureThreshold_set(this.swigCPtr, this, f);
    }

    public void setIdealThreshold(float f) {
        SmartScanJNI.ClearImageRecParams_idealThreshold_set(this.swigCPtr, this, f);
    }

    public void setMaxLoopTimes(int i) {
        SmartScanJNI.ClearImageRecParams_maxLoopTimes_set(this.swigCPtr, this, i);
    }

    public ClearImageRecParams(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
