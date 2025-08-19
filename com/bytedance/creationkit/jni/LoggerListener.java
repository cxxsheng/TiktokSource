package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class LoggerListener extends LoggerDelegate {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.LoggerDelegate
    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public LoggerListener() {
        this(NLEPresetJNI.new_LoggerListener(), true);
        NLEPresetJNI.LoggerListener_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.LoggerListener_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.LoggerListener_change_ownership(this, this.swigCPtr, true);
    }

    @Override // com.bytedance.creationkit.jni.LoggerDelegate
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_LoggerListener(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(LoggerListener loggerListener) {
        if (loggerListener == null) {
            return 0L;
        }
        return loggerListener.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.LoggerDelegate
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void onLog(LogLevel logLevel, String str) {
        NLEPresetJNI.LoggerListener_onLog(this.swigCPtr, this, logLevel.swigValue(), str);
    }

    public LoggerListener(long j, boolean z) {
        super(NLEPresetJNI.LoggerListener_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
