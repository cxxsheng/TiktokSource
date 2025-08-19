package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class ICKMonitor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ICKMonitor() {
        this(CKResourceJniJNI.new_ICKMonitor(), true);
        CKResourceJniJNI.ICKMonitor_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        CKResourceJniJNI.ICKMonitor_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        CKResourceJniJNI.ICKMonitor_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_ICKMonitor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ICKMonitor iCKMonitor) {
        if (iCKMonitor == null) {
            return 0L;
        }
        return iCKMonitor.swigCPtr;
    }

    public ICKMonitor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onEvent(String str, int i, String str2, CKMonitorParams cKMonitorParams) {
        if (getClass() == ICKMonitor.class) {
            CKResourceJniJNI.ICKMonitor_onEvent(this.swigCPtr, this, str, i, str2, CKMonitorParams.getCPtr(cKMonitorParams), cKMonitorParams);
        } else {
            CKResourceJniJNI.ICKMonitor_onEventSwigExplicitICKMonitor(this.swigCPtr, this, str, i, str2, CKMonitorParams.getCPtr(cKMonitorParams), cKMonitorParams);
        }
    }
}
