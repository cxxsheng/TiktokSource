package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class SmartScanLoggerFunc {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public SmartScanLoggerFunc() {
        this(SmartScanJNI.new_SmartScanLoggerFunc(), true);
        SmartScanJNI.SmartScanLoggerFunc_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.SmartScanLoggerFunc_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.SmartScanLoggerFunc_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_SmartScanLoggerFunc(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SmartScanLoggerFunc smartScanLoggerFunc) {
        if (smartScanLoggerFunc == null) {
            return 0L;
        }
        return smartScanLoggerFunc.swigCPtr;
    }

    public SmartScanLoggerFunc(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onLog(SmartScanLogLevel smartScanLogLevel, String str, SWIGTYPE_p_va_list sWIGTYPE_p_va_list) {
        SmartScanJNI.SmartScanLoggerFunc_onLog(this.swigCPtr, this, smartScanLogLevel.swigValue(), str, SWIGTYPE_p_va_list.getCPtr(sWIGTYPE_p_va_list));
    }
}
