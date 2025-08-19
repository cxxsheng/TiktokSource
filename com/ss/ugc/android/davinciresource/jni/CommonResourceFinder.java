package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CommonResourceFinder {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static String RESOURCE_NOT_FOUND() {
        return DavinciResourceJniJNI.CommonResourceFinder_RESOURCE_NOT_FOUND();
    }

    public static String getCommonResourceDir() {
        return DavinciResourceJniJNI.CommonResourceFinder_getCommonResourceDir();
    }

    public CommonResourceFinder() {
        this(DavinciResourceJniJNI.new_CommonResourceFinder(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_CommonResourceFinder(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static String commonResourceFinder(String str) {
        return DavinciResourceJniJNI.CommonResourceFinder_commonResourceFinder(str);
    }

    public static long getCPtr(CommonResourceFinder commonResourceFinder) {
        if (commonResourceFinder == null) {
            return 0L;
        }
        return commonResourceFinder.swigCPtr;
    }

    public CommonResourceFinder(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
