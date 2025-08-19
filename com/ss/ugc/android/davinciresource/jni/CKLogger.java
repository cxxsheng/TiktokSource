package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKLogger {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public CKLogger() {
        this(CKResourceJniJNI.new_CKLogger(), true);
    }

    public static CKLogger obtain() {
        long jCKLogger_obtain = CKResourceJniJNI.CKLogger_obtain();
        if (jCKLogger_obtain == 0) {
            return null;
        }
        return new CKLogger(jCKLogger_obtain, false);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKLogger(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(CKLogger cKLogger) {
        if (cKLogger == null) {
            return 0L;
        }
        return cKLogger.swigCPtr;
    }

    public void d(String str) {
        CKResourceJniJNI.CKLogger_d(this.swigCPtr, this, str);
    }

    public void e(String str) {
        CKResourceJniJNI.CKLogger_e(this.swigCPtr, this, str);
    }

    public void i(String str) {
        CKResourceJniJNI.CKLogger_i(this.swigCPtr, this, str);
    }

    public void v(String str) {
        CKResourceJniJNI.CKLogger_v(this.swigCPtr, this, str);
    }

    public void w(String str) {
        CKResourceJniJNI.CKLogger_w(this.swigCPtr, this, str);
    }

    public void setDelegate(ICKLogger iCKLogger) {
        CKResourceJniJNI.CKLogger_setDelegate(this.swigCPtr, this, ICKLogger.getCPtr(iCKLogger), iCKLogger);
    }

    public void setLogLevel(CKLogLevel cKLogLevel) {
        CKResourceJniJNI.CKLogger_setLogLevel(this.swigCPtr, this, cKLogLevel.swigValue());
    }

    public static long swigRelease(CKLogger cKLogger) {
        if (cKLogger != null) {
            if (cKLogger.swigCMemOwn) {
                long j = cKLogger.swigCPtr;
                cKLogger.swigCMemOwn = false;
                cKLogger.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public CKLogger(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
