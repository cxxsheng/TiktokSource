package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class SmartScanLoggerListener extends SmartScanLoggerFunc {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public void finalize() {
        delete();
    }

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public SmartScanLoggerListener() {
        this(SmartScanJNI.new_SmartScanLoggerListener(), true);
        SmartScanJNI.SmartScanLoggerListener_director_connect(this, this.swigCPtr, true, true);
    }

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.SmartScanLoggerListener_change_ownership(this, this.swigCPtr, false);
    }

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.SmartScanLoggerListener_change_ownership(this, this.swigCPtr, true);
    }

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                SmartScanJNI.delete_SmartScanLoggerListener(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(SmartScanLoggerListener smartScanLoggerListener) {
        if (smartScanLoggerListener == null) {
            return 0L;
        }
        return smartScanLoggerListener.swigCPtr;
    }

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void onLog(SmartScanLogLevel smartScanLogLevel, String str) {
        SmartScanJNI.SmartScanLoggerListener_onLog__SWIG_1(this.swigCPtr, this, smartScanLogLevel.swigValue(), str);
    }

    public SmartScanLoggerListener(long j, boolean z) {
        super(SmartScanJNI.SmartScanLoggerListener_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    @Override // com.ss.ugc.android.smartscan.jni.SmartScanLoggerFunc
    public void onLog(SmartScanLogLevel smartScanLogLevel, String str, SWIGTYPE_p_va_list sWIGTYPE_p_va_list) {
        if (getClass() == SmartScanLoggerListener.class) {
            SmartScanJNI.SmartScanLoggerListener_onLog__SWIG_0(this.swigCPtr, this, smartScanLogLevel.swigValue(), str, SWIGTYPE_p_va_list.getCPtr(sWIGTYPE_p_va_list));
        } else {
            SmartScanJNI.SmartScanLoggerListener_onLogSwigExplicitSmartScanLoggerListener__SWIG_0(this.swigCPtr, this, smartScanLogLevel.swigValue(), str, SWIGTYPE_p_va_list.getCPtr(sWIGTYPE_p_va_list));
        }
    }
}
