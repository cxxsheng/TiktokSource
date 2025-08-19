package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class AndroidExecutor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public AndroidExecutor() {
        this(DavinciResourceJniJNI.new_AndroidExecutor(), true);
        DavinciResourceJniJNI.AndroidExecutor_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        DavinciResourceJniJNI.AndroidExecutor_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        DavinciResourceJniJNI.AndroidExecutor_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_AndroidExecutor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AndroidExecutor androidExecutor) {
        if (androidExecutor == null) {
            return 0L;
        }
        return androidExecutor.swigCPtr;
    }

    public void cancelById(long j) {
        DavinciResourceJniJNI.AndroidExecutor_cancelById(this.swigCPtr, this, j);
    }

    public AndroidExecutor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public long commit(String str, Runnable runnable) {
        return DavinciResourceJniJNI.AndroidExecutor_commit(this.swigCPtr, this, str, Runnable.getCPtr(runnable), runnable);
    }

    public long postDelayed(Runnable runnable, long j) {
        return DavinciResourceJniJNI.AndroidExecutor_postDelayed(this.swigCPtr, this, Runnable.getCPtr(runnable), runnable, j);
    }
}
