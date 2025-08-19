package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class AlgorithmResourceFinder {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public AlgorithmResourceFinder() {
        this(DavinciResourceJniJNI.new_AlgorithmResourceFinder(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_AlgorithmResourceFinder(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(AlgorithmResourceFinder algorithmResourceFinder) {
        if (algorithmResourceFinder == null) {
            return 0L;
        }
        return algorithmResourceFinder.swigCPtr;
    }

    public static long swigRelease(AlgorithmResourceFinder algorithmResourceFinder) {
        if (algorithmResourceFinder != null) {
            if (algorithmResourceFinder.swigCMemOwn) {
                long j = algorithmResourceFinder.swigCPtr;
                algorithmResourceFinder.swigCMemOwn = false;
                algorithmResourceFinder.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public AlgorithmResourceFinder(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static String resourceFinder(SWIGTYPE_p_void sWIGTYPE_p_void, String str, String str2) {
        return DavinciResourceJniJNI.AlgorithmResourceFinder_resourceFinder(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), str, str2);
    }
}
