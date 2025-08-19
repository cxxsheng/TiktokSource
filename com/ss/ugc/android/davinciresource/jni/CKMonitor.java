package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKMonitor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKMonitor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static void addListener(ICKMonitor iCKMonitor) {
        CKResourceJniJNI.CKMonitor_addListener(ICKMonitor.getCPtr(iCKMonitor), iCKMonitor);
    }

    public static long getCPtr(CKMonitor cKMonitor) {
        if (cKMonitor == null) {
            return 0L;
        }
        return cKMonitor.swigCPtr;
    }

    public static long swigRelease(CKMonitor cKMonitor) {
        if (cKMonitor != null) {
            if (cKMonitor.swigCMemOwn) {
                long j = cKMonitor.swigCPtr;
                cKMonitor.swigCMemOwn = false;
                cKMonitor.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public CKMonitor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static void onEvent(String str, int i) {
        CKResourceJniJNI.CKMonitor_onEvent__SWIG_2(str, i);
    }

    public static void onEvent(String str, int i, String str2) {
        CKResourceJniJNI.CKMonitor_onEvent__SWIG_1(str, i, str2);
    }

    public static void onEvent(String str, int i, String str2, CKMonitorParams cKMonitorParams) {
        CKResourceJniJNI.CKMonitor_onEvent__SWIG_0(str, i, str2, CKMonitorParams.getCPtr(cKMonitorParams), cKMonitorParams);
    }
}
