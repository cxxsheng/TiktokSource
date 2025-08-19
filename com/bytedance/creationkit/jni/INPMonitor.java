package com.bytedance.creationkit.jni;

import java.util.HashMap;

/* loaded from: classes32.dex */
public class INPMonitor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPMonitor() {
        this(NLEPresetJNI.new_INPMonitor(), true);
        NLEPresetJNI.INPMonitor_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPMonitor_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPMonitor_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPMonitor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPMonitor iNPMonitor) {
        if (iNPMonitor == null) {
            return 0L;
        }
        return iNPMonitor.swigCPtr;
    }

    public INPMonitor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onEvent(String str, int i, String str2, long j) {
        if (getClass() == INPMonitor.class) {
            NLEPresetJNI.INPMonitor_onEvent__SWIG_1(this.swigCPtr, this, str, i, str2, j);
        } else {
            NLEPresetJNI.INPMonitor_onEventSwigExplicitINPMonitor__SWIG_1(this.swigCPtr, this, str, i, str2, j);
        }
    }

    public void onEvent(String str, int i, String str2, long j, HashMap<String, String> map) {
        if (getClass() == INPMonitor.class) {
            NLEPresetJNI.INPMonitor_onEvent__SWIG_0(this.swigCPtr, this, str, i, str2, j, map);
        } else {
            NLEPresetJNI.INPMonitor_onEventSwigExplicitINPMonitor__SWIG_0(this.swigCPtr, this, str, i, str2, j, map);
        }
    }
}
