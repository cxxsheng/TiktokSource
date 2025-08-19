package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class DAVDBManagerWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public DAVDBManagerWrapper() {
        this(CKResourceJniJNI.new_DAVDBManagerWrapper(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_DAVDBManagerWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(DAVDBManagerWrapper dAVDBManagerWrapper) {
        if (dAVDBManagerWrapper == null) {
            return 0L;
        }
        return dAVDBManagerWrapper.swigCPtr;
    }

    public static void setDBManagerFactory(DAVDBManagerFactory dAVDBManagerFactory) {
        CKResourceJniJNI.DAVDBManagerWrapper_setDBManagerFactory(DAVDBManagerFactory.getCPtr(dAVDBManagerFactory), dAVDBManagerFactory);
    }

    public static long swigRelease(DAVDBManagerWrapper dAVDBManagerWrapper) {
        if (dAVDBManagerWrapper != null) {
            if (dAVDBManagerWrapper.swigCMemOwn) {
                long j = dAVDBManagerWrapper.swigCPtr;
                dAVDBManagerWrapper.swigCMemOwn = false;
                dAVDBManagerWrapper.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public DAVDBManagerWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
