package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class PairStringString {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getFirst() {
        return CKResourceJniJNI.PairStringString_first_get(this.swigCPtr, this);
    }

    public String getSecond() {
        return CKResourceJniJNI.PairStringString_second_get(this.swigCPtr, this);
    }

    public PairStringString() {
        this(CKResourceJniJNI.new_PairStringString__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_PairStringString(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(PairStringString pairStringString) {
        if (pairStringString == null) {
            return 0L;
        }
        return pairStringString.swigCPtr;
    }

    public void setFirst(String str) {
        CKResourceJniJNI.PairStringString_first_set(this.swigCPtr, this, str);
    }

    public void setSecond(String str) {
        CKResourceJniJNI.PairStringString_second_set(this.swigCPtr, this, str);
    }

    public static long swigRelease(PairStringString pairStringString) {
        if (pairStringString != null) {
            if (pairStringString.swigCMemOwn) {
                long j = pairStringString.swigCPtr;
                pairStringString.swigCMemOwn = false;
                pairStringString.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public PairStringString(PairStringString pairStringString) {
        this(CKResourceJniJNI.new_PairStringString__SWIG_2(getCPtr(pairStringString), pairStringString), true);
    }

    public PairStringString(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public PairStringString(String str, String str2) {
        this(CKResourceJniJNI.new_PairStringString__SWIG_1(str, str2), true);
    }
}
