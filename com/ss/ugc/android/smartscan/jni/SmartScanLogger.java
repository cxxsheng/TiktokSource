package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class SmartScanLogger {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public SmartScanLogger() {
        this(SmartScanJNI.new_SmartScanLogger(), true);
    }

    public static SmartScanLogger obtain() {
        long jSmartScanLogger_obtain = SmartScanJNI.SmartScanLogger_obtain();
        if (jSmartScanLogger_obtain == 0) {
            return null;
        }
        return new SmartScanLogger(jSmartScanLogger_obtain, false);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_SmartScanLogger(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SmartScanLogger smartScanLogger) {
        if (smartScanLogger == null) {
            return 0L;
        }
        return smartScanLogger.swigCPtr;
    }

    public void d(String str) {
        SmartScanJNI.SmartScanLogger_d(this.swigCPtr, this, str);
    }

    public void e(String str) {
        SmartScanJNI.SmartScanLogger_e(this.swigCPtr, this, str);
    }

    public void i(String str) {
        SmartScanJNI.SmartScanLogger_i(this.swigCPtr, this, str);
    }

    public void v(String str) {
        SmartScanJNI.SmartScanLogger_v(this.swigCPtr, this, str);
    }

    public void w(String str) {
        SmartScanJNI.SmartScanLogger_w(this.swigCPtr, this, str);
    }

    public void setDelegate(SmartScanLoggerFunc smartScanLoggerFunc) {
        SmartScanJNI.SmartScanLogger_setDelegate(this.swigCPtr, this, SmartScanLoggerFunc.getCPtr(smartScanLoggerFunc), smartScanLoggerFunc);
    }

    public void setLogLevel(SmartScanLogLevel smartScanLogLevel) {
        SmartScanJNI.SmartScanLogger_setLogLevel(this.swigCPtr, this, smartScanLogLevel.swigValue());
    }

    public SmartScanLogger(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
