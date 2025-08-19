package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class DAVResourceProtocol {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getSourceFrom() {
        return DavinciResourceJniJNI.DAVResourceProtocol_getSourceFrom(this.swigCPtr, this);
    }

    public String toResourceId() {
        return DavinciResourceJniJNI.DAVResourceProtocol_toResourceId(this.swigCPtr, this);
    }

    public MapStringString getParameters() {
        return new MapStringString(DavinciResourceJniJNI.DAVResourceProtocol_getParameters(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_DAVResourceProtocol(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(DAVResourceProtocol dAVResourceProtocol) {
        if (dAVResourceProtocol == null) {
            return 0L;
        }
        return dAVResourceProtocol.swigCPtr;
    }

    public static long swigRelease(DAVResourceProtocol dAVResourceProtocol) {
        if (dAVResourceProtocol != null) {
            if (dAVResourceProtocol.swigCMemOwn) {
                long j = dAVResourceProtocol.swigCPtr;
                dAVResourceProtocol.swigCMemOwn = false;
                dAVResourceProtocol.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public DAVResourceProtocol(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
