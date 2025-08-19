package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class LoggerDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public LoggerDelegate() {
        this(ILAMaterialSDKJNI.new_LoggerDelegate(), true);
        ILAMaterialSDKJNI.LoggerDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.LoggerDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.LoggerDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_LoggerDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(LoggerDelegate loggerDelegate) {
        if (loggerDelegate == null) {
            return 0L;
        }
        return loggerDelegate.swigCPtr;
    }

    public LoggerDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void Log(int i, String str, String str2) {
        ILAMaterialSDKJNI.LoggerDelegate_Log(this.swigCPtr, this, i, str, str2);
    }
}
