package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPAndroidExecutor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NPAndroidExecutor() {
        this(NLEPresetJNI.new_NPAndroidExecutor(), true);
        NLEPresetJNI.NPAndroidExecutor_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.NPAndroidExecutor_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.NPAndroidExecutor_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPAndroidExecutor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPAndroidExecutor nPAndroidExecutor) {
        if (nPAndroidExecutor == null) {
            return 0L;
        }
        return nPAndroidExecutor.swigCPtr;
    }

    public void cancelById(long j) {
        NLEPresetJNI.NPAndroidExecutor_cancelById(this.swigCPtr, this, j);
    }

    public NPAndroidExecutor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public long commit(String str, NPRunnable nPRunnable) {
        return NLEPresetJNI.NPAndroidExecutor_commit(this.swigCPtr, this, str, NPRunnable.getCPtr(nPRunnable), nPRunnable);
    }

    public long postDelayed(NPRunnable nPRunnable, long j) {
        return NLEPresetJNI.NPAndroidExecutor_postDelayed(this.swigCPtr, this, NPRunnable.getCPtr(nPRunnable), nPRunnable, j);
    }
}
