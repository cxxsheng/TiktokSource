package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NELMappingAIType;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPAIGCSlotInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAbsolutePreAIGCPath() {
        return NLEPresetJNI.NPAIGCSlotInfo_getAbsolutePreAIGCPath(this.swigCPtr, this);
    }

    public boolean getAsyncRequest() {
        return NLEPresetJNI.NPAIGCSlotInfo_getAsyncRequest(this.swigCPtr, this);
    }

    public String getDetectID() {
        return NLEPresetJNI.NPAIGCSlotInfo_getDetectID(this.swigCPtr, this);
    }

    public int getDetectType() {
        return NLEPresetJNI.NPAIGCSlotInfo_getDetectType(this.swigCPtr, this);
    }

    public String getKeyID() {
        return NLEPresetJNI.NPAIGCSlotInfo_getKeyID(this.swigCPtr, this);
    }

    public ArrayList<NPMaterial> getMaterials() {
        return NLEPresetJNI.NPAIGCSlotInfo_getMaterials(this.swigCPtr, this);
    }

    public boolean getNeedAIAvatar() {
        return NLEPresetJNI.NPAIGCSlotInfo_getNeedAIAvatar(this.swigCPtr, this);
    }

    public String getOriginFilePath() {
        return NLEPresetJNI.NPAIGCSlotInfo_getOriginFilePath(this.swigCPtr, this);
    }

    public String getPreAIGCID() {
        return NLEPresetJNI.NPAIGCSlotInfo_getPreAIGCID(this.swigCPtr, this);
    }

    public String getPreAIGCParPath() {
        return NLEPresetJNI.NPAIGCSlotInfo_getPreAIGCParPath(this.swigCPtr, this);
    }

    public String getPreAIGCParams() {
        return NLEPresetJNI.NPAIGCSlotInfo_getPreAIGCParams(this.swigCPtr, this);
    }

    public String getPreAIGCPath() {
        return NLEPresetJNI.NPAIGCSlotInfo_getPreAIGCPath(this.swigCPtr, this);
    }

    public String getPreAIGCWorkflow() {
        return NLEPresetJNI.NPAIGCSlotInfo_getPreAIGCWorkflow(this.swigCPtr, this);
    }

    public String getSlotID() {
        return NLEPresetJNI.NPAIGCSlotInfo_getSlotID(this.swigCPtr, this);
    }

    public NELMappingAIType getAIType() {
        return NELMappingAIType.swigToEnum(NLEPresetJNI.NPAIGCSlotInfo_getAIType(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPAIGCSlotInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPAIGCSlotInfo nPAIGCSlotInfo) {
        if (nPAIGCSlotInfo == null) {
            return 0L;
        }
        return nPAIGCSlotInfo.swigCPtr;
    }

    public void setAsyncRequest(boolean z) {
        NLEPresetJNI.NPAIGCSlotInfo_setAsyncRequest(this.swigCPtr, this, z);
    }

    public void setNeedAIAvatar(boolean z) {
        NLEPresetJNI.NPAIGCSlotInfo_setNeedAIAvatar(this.swigCPtr, this, z);
    }

    public void addMaterial(NPMaterial nPMaterial) {
        NLEPresetJNI.NPAIGCSlotInfo_addMaterial(this.swigCPtr, this, NPMaterial.getCPtr(nPMaterial), nPMaterial);
    }

    public void setAIType(NELMappingAIType nELMappingAIType) {
        NLEPresetJNI.NPAIGCSlotInfo_setAIType(this.swigCPtr, this, nELMappingAIType.swigValue());
    }

    public NPAIGCSlotInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPAIGCSlotInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this(NLEPresetJNI.new_NPAIGCSlotInfo(str, str2, str3, str4, str5, str6, str7, i), true);
    }
}
