package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPRunnable {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NPRunnable() {
        this(NLEPresetJNI.new_NPRunnable(), true);
        NLEPresetJNI.NPRunnable_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.NPRunnable_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.NPRunnable_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPRunnable(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void run() {
        if (getClass() == NPRunnable.class) {
            NLEPresetJNI.NPRunnable_run(this.swigCPtr, this);
        } else {
            NLEPresetJNI.NPRunnable_runSwigExplicitNPRunnable(this.swigCPtr, this);
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPRunnable nPRunnable) {
        if (nPRunnable == null) {
            return 0L;
        }
        return nPRunnable.swigCPtr;
    }

    public NPRunnable(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
