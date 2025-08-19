package com.bytedance.creationkit.jni;

import java.util.HashMap;

/* loaded from: classes32.dex */
public class NPMonitor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPMonitor() {
        this(NLEPresetJNI.new_NPMonitor(), true);
    }

    public static NPMonitor obtain() {
        long jNPMonitor_obtain = NLEPresetJNI.NPMonitor_obtain();
        if (jNPMonitor_obtain == 0) {
            return null;
        }
        return new NPMonitor(jNPMonitor_obtain, false);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPMonitor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPMonitor nPMonitor) {
        if (nPMonitor == null) {
            return 0L;
        }
        return nPMonitor.swigCPtr;
    }

    public void addListener(INPMonitor iNPMonitor) {
        NLEPresetJNI.NPMonitor_addListener(this.swigCPtr, this, INPMonitor.getCPtr(iNPMonitor), iNPMonitor);
    }

    public NPMonitor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onEvent(String str, long j) {
        NLEPresetJNI.NPMonitor_onEvent__SWIG_3(this.swigCPtr, this, str, j);
    }

    public void onEvent(String str, long j, int i) {
        NLEPresetJNI.NPMonitor_onEvent__SWIG_2(this.swigCPtr, this, str, j, i);
    }

    public void onEvent(String str, long j, int i, String str2) {
        NLEPresetJNI.NPMonitor_onEvent__SWIG_1(this.swigCPtr, this, str, j, i, str2);
    }

    public void onEvent(String str, long j, int i, String str2, HashMap<String, String> map) {
        NLEPresetJNI.NPMonitor_onEvent__SWIG_0(this.swigCPtr, this, str, j, i, str2, map);
    }
}
