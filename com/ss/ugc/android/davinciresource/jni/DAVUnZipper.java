package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class DAVUnZipper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public DAVUnZipper() {
        this(DavinciResourceJniJNI.new_DAVUnZipper(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_DAVUnZipper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(DAVUnZipper dAVUnZipper) {
        if (dAVUnZipper == null) {
            return 0L;
        }
        return dAVUnZipper.swigCPtr;
    }

    public static void setUnZipper(DAVUnZipFunc dAVUnZipFunc) {
        DavinciResourceJniJNI.DAVUnZipper_setUnZipper(DAVUnZipFunc.getCPtr(dAVUnZipFunc), dAVUnZipFunc);
    }

    public static long swigRelease(DAVUnZipper dAVUnZipper) {
        if (dAVUnZipper != null) {
            if (dAVUnZipper.swigCMemOwn) {
                long j = dAVUnZipper.swigCPtr;
                dAVUnZipper.swigCMemOwn = false;
                dAVUnZipper.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public DAVUnZipper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
