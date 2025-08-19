package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NELMappingAIType;

/* loaded from: classes32.dex */
public class NPAIGCRequestInfo extends NPRequestInfo {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPRequestInfo
    public void finalize() {
        delete();
    }

    public int getGroupSize() {
        return NLEPresetJNI.NPAIGCRequestInfo_getGroupSize(this.swigCPtr, this);
    }

    public NELMappingAIType getPreAIType() {
        return NELMappingAIType.swigToEnum(NLEPresetJNI.NPAIGCRequestInfo_getPreAIType(this.swigCPtr, this));
    }

    @Override // com.bytedance.creationkit.jni.NPRequestInfo
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPAIGCRequestInfo(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPAIGCRequestInfo nPAIGCRequestInfo) {
        if (nPAIGCRequestInfo == null) {
            return 0L;
        }
        return nPAIGCRequestInfo.swigCPtr;
    }

    public void setGroupSize(int i) {
        NLEPresetJNI.NPAIGCRequestInfo_setGroupSize(this.swigCPtr, this, i);
    }

    @Override // com.bytedance.creationkit.jni.NPRequestInfo
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setPreAIType(NELMappingAIType nELMappingAIType) {
        NLEPresetJNI.NPAIGCRequestInfo_setPreAIType(this.swigCPtr, this, nELMappingAIType.swigValue());
    }

    public NPAIGCRequestInfo(long j, boolean z) {
        super(NLEPresetJNI.NPAIGCRequestInfo_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPAIGCRequestInfo(String str, String str2, int i) {
        this(NLEPresetJNI.new_NPAIGCRequestInfo__SWIG_2(str, str2, i), true);
    }

    public NPAIGCRequestInfo(String str, String str2, int i, NPError nPError) {
        this(NLEPresetJNI.new_NPAIGCRequestInfo__SWIG_1(str, str2, i, NPError.getCPtr(nPError), nPError), true);
    }

    public NPAIGCRequestInfo(String str, String str2, int i, NPError nPError, NELMappingAIType nELMappingAIType) {
        this(NLEPresetJNI.new_NPAIGCRequestInfo__SWIG_0(str, str2, i, NPError.getCPtr(nPError), nPError, nELMappingAIType.swigValue()), true);
    }
}
