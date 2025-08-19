package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPTTSRequestInfo extends NPRequestInfo {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPRequestInfo
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPRequestInfo
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPTTSRequestInfo(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPTTSRequestInfo nPTTSRequestInfo) {
        if (nPTTSRequestInfo == null) {
            return 0L;
        }
        return nPTTSRequestInfo.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPRequestInfo
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPTTSRequestInfo(long j, boolean z) {
        super(NLEPresetJNI.NPTTSRequestInfo_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPTTSRequestInfo(String str, String str2) {
        this(NLEPresetJNI.new_NPTTSRequestInfo__SWIG_1(str, str2), true);
    }

    public NPTTSRequestInfo(String str, String str2, NPError nPError) {
        this(NLEPresetJNI.new_NPTTSRequestInfo__SWIG_0(str, str2, NPError.getCPtr(nPError), nPError), true);
    }
}
