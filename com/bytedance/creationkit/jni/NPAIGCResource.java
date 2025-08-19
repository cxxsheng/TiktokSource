package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NELMappingAIType;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;

/* loaded from: classes32.dex */
public class NPAIGCResource {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPAIGCResource() {
        this(NLEPresetJNI.new_NPAIGCResource(), true);
    }

    public NELMappingAIType getAiType() {
        return NELMappingAIType.swigToEnum(NLEPresetJNI.NPAIGCResource_aiType_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPAIGCResource(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEPreprocessResource getAigcResource() {
        long jNPAIGCResource_aigcResource_get = NLEPresetJNI.NPAIGCResource_aigcResource_get(this.swigCPtr, this);
        if (jNPAIGCResource_aigcResource_get == 0) {
            return null;
        }
        return new NLEPreprocessResource(jNPAIGCResource_aigcResource_get, true);
    }

    public static long getCPtr(NPAIGCResource nPAIGCResource) {
        if (nPAIGCResource == null) {
            return 0L;
        }
        return nPAIGCResource.swigCPtr;
    }

    public void setAiType(NELMappingAIType nELMappingAIType) {
        NLEPresetJNI.NPAIGCResource_aiType_set(this.swigCPtr, this, nELMappingAIType.swigValue());
    }

    public void setAigcResource(NLEPreprocessResource nLEPreprocessResource) {
        NLEPresetJNI.NPAIGCResource_aigcResource_set(this.swigCPtr, this, NLEPreprocessResource.LIZ(nLEPreprocessResource), nLEPreprocessResource);
    }

    public NPAIGCResource(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
