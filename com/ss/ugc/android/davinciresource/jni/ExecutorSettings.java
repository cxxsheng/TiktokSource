package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class ExecutorSettings {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public ExecutorSettings() {
        this(DavinciResourceJniJNI.new_ExecutorSettings(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_ExecutorSettings(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ExecutorSettings executorSettings) {
        if (executorSettings == null) {
            return 0L;
        }
        return executorSettings.swigCPtr;
    }

    public static void setExecutor(AndroidExecutor androidExecutor) {
        DavinciResourceJniJNI.ExecutorSettings_setExecutor(AndroidExecutor.getCPtr(androidExecutor), androidExecutor);
    }

    public static long swigRelease(ExecutorSettings executorSettings) {
        if (executorSettings != null) {
            if (executorSettings.swigCMemOwn) {
                long j = executorSettings.swigCPtr;
                executorSettings.swigCMemOwn = false;
                executorSettings.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public ExecutorSettings(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
