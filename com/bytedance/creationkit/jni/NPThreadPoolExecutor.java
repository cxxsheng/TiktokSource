package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPThreadPoolExecutor {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPThreadPoolExecutor() {
        this(NLEPresetJNI.new_NPThreadPoolExecutor(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPThreadPoolExecutor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPThreadPoolExecutor nPThreadPoolExecutor) {
        if (nPThreadPoolExecutor == null) {
            return 0L;
        }
        return nPThreadPoolExecutor.swigCPtr;
    }

    public static void setAndroidExecutor(NPAndroidExecutor nPAndroidExecutor) {
        NLEPresetJNI.NPThreadPoolExecutor_setAndroidExecutor(NPAndroidExecutor.getCPtr(nPAndroidExecutor), nPAndroidExecutor);
    }

    public NPThreadPoolExecutor(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
