package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class DataExtra {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getLogId() {
        return SmartScanJNI.DataExtra_logId_get(this.swigCPtr, this);
    }

    public DataExtra() {
        this(SmartScanJNI.new_DataExtra(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_DataExtra(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(DataExtra dataExtra) {
        if (dataExtra == null) {
            return 0L;
        }
        return dataExtra.swigCPtr;
    }

    public void setLogId(String str) {
        SmartScanJNI.DataExtra_logId_set(this.swigCPtr, this, str);
    }

    public DataExtra(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
