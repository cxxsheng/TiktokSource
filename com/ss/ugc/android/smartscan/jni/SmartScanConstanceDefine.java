package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class SmartScanConstanceDefine {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static String MODEL_ENV_ONLINE() {
        return SmartScanJNI.SmartScanConstanceDefine_MODEL_ENV_ONLINE();
    }

    public static String MODEL_ENV_TEST() {
        return SmartScanJNI.SmartScanConstanceDefine_MODEL_ENV_TEST();
    }

    public SmartScanConstanceDefine() {
        this(SmartScanJNI.new_SmartScanConstanceDefine(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_SmartScanConstanceDefine(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SmartScanConstanceDefine smartScanConstanceDefine) {
        if (smartScanConstanceDefine == null) {
            return 0L;
        }
        return smartScanConstanceDefine.swigCPtr;
    }

    public SmartScanConstanceDefine(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
