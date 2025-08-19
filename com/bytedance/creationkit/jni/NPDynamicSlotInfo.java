package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes32.dex */
public class NPDynamicSlotInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAlignMode() {
        return NLEPresetJNI.NPDynamicSlotInfo_alignMode_get(this.swigCPtr, this);
    }

    public String getDetectId() {
        return NLEPresetJNI.NPDynamicSlotInfo_detectId_get(this.swigCPtr, this);
    }

    public int getDetectType() {
        return NLEPresetJNI.NPDynamicSlotInfo_detectType_get(this.swigCPtr, this);
    }

    public float getDuration() {
        return NLEPresetJNI.NPDynamicSlotInfo_duration_get(this.swigCPtr, this);
    }

    public int getFillHeight() {
        return NLEPresetJNI.NPDynamicSlotInfo_fillHeight_get(this.swigCPtr, this);
    }

    public int getFillWidth() {
        return NLEPresetJNI.NPDynamicSlotInfo_fillWidth_get(this.swigCPtr, this);
    }

    public boolean getIsLivePhoto() {
        return NLEPresetJNI.NPDynamicSlotInfo_isLivePhoto_get(this.swigCPtr, this);
    }

    public String getLivePhotoID() {
        return NLEPresetJNI.NPDynamicSlotInfo_livePhotoID_get(this.swigCPtr, this);
    }

    public boolean getLoopDecode() {
        return NLEPresetJNI.NPDynamicSlotInfo_loopDecode_get(this.swigCPtr, this);
    }

    public String getMutableSlotId() {
        return NLEPresetJNI.NPDynamicSlotInfo_mutableSlotId_get(this.swigCPtr, this);
    }

    public boolean getNeedPreprocess() {
        return NLEPresetJNI.NPDynamicSlotInfo_needPreprocess_get(this.swigCPtr, this);
    }

    public ArrayList<String> getPreAIGCAsyncRequests() {
        return NLEPresetJNI.NPDynamicSlotInfo_getPreAIGCAsyncRequests(this.swigCPtr, this);
    }

    public ArrayList<String> getPreAIGCIds() {
        return NLEPresetJNI.NPDynamicSlotInfo_getPreAIGCIds(this.swigCPtr, this);
    }

    public ArrayList<String> getPreAIGCPaths() {
        return NLEPresetJNI.NPDynamicSlotInfo_getPreAIGCPaths(this.swigCPtr, this);
    }

    public HashSet<NPDynamicSlotPreprocessType> getPreprocessTypeList() {
        return NLEPresetJNI.NPDynamicSlotInfo_getPreprocessTypeList(this.swigCPtr, this);
    }

    public String getRecommendMaterialID() {
        return NLEPresetJNI.NPDynamicSlotInfo_recommendMaterialID_get(this.swigCPtr, this);
    }

    public String getReproductionId() {
        return NLEPresetJNI.NPDynamicSlotInfo_reproductionId_get(this.swigCPtr, this);
    }

    public long getResourceClipEnd() {
        return NLEPresetJNI.NPDynamicSlotInfo_resourceClipEnd_get(this.swigCPtr, this);
    }

    public long getResourceClipStart() {
        return NLEPresetJNI.NPDynamicSlotInfo_resourceClipStart_get(this.swigCPtr, this);
    }

    public long getResourceDuration() {
        return NLEPresetJNI.NPDynamicSlotInfo_resourceDuration_get(this.swigCPtr, this);
    }

    public int getResourceHeight() {
        return NLEPresetJNI.NPDynamicSlotInfo_resourceHeight_get(this.swigCPtr, this);
    }

    public String getResourcePath() {
        return NLEPresetJNI.NPDynamicSlotInfo_resourcePath_get(this.swigCPtr, this);
    }

    public int getResourceWidth() {
        return NLEPresetJNI.NPDynamicSlotInfo_resourceWidth_get(this.swigCPtr, this);
    }

    public long getSlotEndTime() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotEndTime_get(this.swigCPtr, this);
    }

    public int getSlotHeight() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotHeight_get(this.swigCPtr, this);
    }

    public String getSlotLivePhotoID() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotLivePhotoID_get(this.swigCPtr, this);
    }

    public long getSlotStartTime() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotStartTime_get(this.swigCPtr, this);
    }

    public int getSlotTypeHint() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotTypeHint_get(this.swigCPtr, this);
    }

    public String getSlotUUID() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotUUID_get(this.swigCPtr, this);
    }

    public int getSlotWidth() {
        return NLEPresetJNI.NPDynamicSlotInfo_slotWidth_get(this.swigCPtr, this);
    }

    public boolean getSwapMaterials() {
        return NLEPresetJNI.NPDynamicSlotInfo_swapMaterials_get(this.swigCPtr, this);
    }

    public String getUUID() {
        return NLEPresetJNI.NPDynamicSlotInfo_UUID_get(this.swigCPtr, this);
    }

    public boolean getUpdateResource() {
        return NLEPresetJNI.NPDynamicSlotInfo_updateResource_get(this.swigCPtr, this);
    }

    public NPDynamicSlotInfo() {
        this(NLEPresetJNI.new_NPDynamicSlotInfo(), true);
    }

    public NLELivePhotoType getLivePhotoType() {
        return NLELivePhotoType.swigToEnum(NLEPresetJNI.NPDynamicSlotInfo_livePhotoType_get(this.swigCPtr, this));
    }

    public NPDynamicSlotPreprocessType getPreprocessType() {
        return NPDynamicSlotPreprocessType.swigToEnum(NLEPresetJNI.NPDynamicSlotInfo_preprocessType_get(this.swigCPtr, this));
    }

    public NLEResType getResourceType() {
        return NLEResType.swigToEnum(NLEPresetJNI.NPDynamicSlotInfo_resourceType_get(this.swigCPtr, this));
    }

    public NPSlotExtraType getSlotExtraType() {
        return NPSlotExtraType.swigToEnum(NLEPresetJNI.NPDynamicSlotInfo_slotExtraType_get(this.swigCPtr, this));
    }

    public NPDynamicSlotType getSlotType() {
        return NPDynamicSlotType.swigToEnum(NLEPresetJNI.NPDynamicSlotInfo_slotType_get(this.swigCPtr, this));
    }

    public NPDynamicSlotInfo deepClone() {
        long jNPDynamicSlotInfo_deepClone = NLEPresetJNI.NPDynamicSlotInfo_deepClone(this.swigCPtr, this);
        if (jNPDynamicSlotInfo_deepClone == 0) {
            return null;
        }
        return new NPDynamicSlotInfo(jNPDynamicSlotInfo_deepClone, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPDynamicSlotInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEStyClip getClip() {
        long jNPDynamicSlotInfo_clip_get = NLEPresetJNI.NPDynamicSlotInfo_clip_get(this.swigCPtr, this);
        if (jNPDynamicSlotInfo_clip_get == 0) {
            return null;
        }
        return new NLEStyClip(jNPDynamicSlotInfo_clip_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPDynamicSlotInfo nPDynamicSlotInfo) {
        if (nPDynamicSlotInfo == null) {
            return 0L;
        }
        return nPDynamicSlotInfo.swigCPtr;
    }

    public void setAlignMode(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_alignMode_set(this.swigCPtr, this, str);
    }

    public void setDetectId(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_detectId_set(this.swigCPtr, this, str);
    }

    public void setDetectType(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_detectType_set(this.swigCPtr, this, i);
    }

    public void setDuration(float f) {
        NLEPresetJNI.NPDynamicSlotInfo_duration_set(this.swigCPtr, this, f);
    }

    public void setFillHeight(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_fillHeight_set(this.swigCPtr, this, i);
    }

    public void setFillWidth(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_fillWidth_set(this.swigCPtr, this, i);
    }

    public void setIsLivePhoto(boolean z) {
        NLEPresetJNI.NPDynamicSlotInfo_isLivePhoto_set(this.swigCPtr, this, z);
    }

    public void setLivePhotoID(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_livePhotoID_set(this.swigCPtr, this, str);
    }

    public void setLoopDecode(boolean z) {
        NLEPresetJNI.NPDynamicSlotInfo_loopDecode_set(this.swigCPtr, this, z);
    }

    public void setMutableSlotId(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_mutableSlotId_set(this.swigCPtr, this, str);
    }

    public void setNeedPreprocess(boolean z) {
        NLEPresetJNI.NPDynamicSlotInfo_needPreprocess_set(this.swigCPtr, this, z);
    }

    public void setPreAIGCAsyncRequests(ArrayList<String> arrayList) {
        NLEPresetJNI.NPDynamicSlotInfo_setPreAIGCAsyncRequests(this.swigCPtr, this, arrayList);
    }

    public void setPreAIGCIds(ArrayList<String> arrayList) {
        NLEPresetJNI.NPDynamicSlotInfo_setPreAIGCIds(this.swigCPtr, this, arrayList);
    }

    public void setPreAIGCPaths(ArrayList<String> arrayList) {
        NLEPresetJNI.NPDynamicSlotInfo_setPreAIGCPaths(this.swigCPtr, this, arrayList);
    }

    public void setPreprocessTypeList(HashSet<NPDynamicSlotPreprocessType> hashSet) {
        NLEPresetJNI.NPDynamicSlotInfo_setPreprocessTypeList(this.swigCPtr, this, hashSet);
    }

    public void setRecommendMaterialID(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_recommendMaterialID_set(this.swigCPtr, this, str);
    }

    public void setReproductionId(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_reproductionId_set(this.swigCPtr, this, str);
    }

    public void setResourceClipEnd(long j) {
        NLEPresetJNI.NPDynamicSlotInfo_resourceClipEnd_set(this.swigCPtr, this, j);
    }

    public void setResourceClipStart(long j) {
        NLEPresetJNI.NPDynamicSlotInfo_resourceClipStart_set(this.swigCPtr, this, j);
    }

    public void setResourceDuration(long j) {
        NLEPresetJNI.NPDynamicSlotInfo_resourceDuration_set(this.swigCPtr, this, j);
    }

    public void setResourceHeight(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_resourceHeight_set(this.swigCPtr, this, i);
    }

    public void setResourcePath(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_resourcePath_set(this.swigCPtr, this, str);
    }

    public void setResourceWidth(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_resourceWidth_set(this.swigCPtr, this, i);
    }

    public void setSlotEndTime(long j) {
        NLEPresetJNI.NPDynamicSlotInfo_slotEndTime_set(this.swigCPtr, this, j);
    }

    public void setSlotHeight(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_slotHeight_set(this.swigCPtr, this, i);
    }

    public void setSlotLivePhotoID(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_slotLivePhotoID_set(this.swigCPtr, this, str);
    }

    public void setSlotStartTime(long j) {
        NLEPresetJNI.NPDynamicSlotInfo_slotStartTime_set(this.swigCPtr, this, j);
    }

    public void setSlotTypeHint(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_slotTypeHint_set(this.swigCPtr, this, i);
    }

    public void setSlotUUID(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_slotUUID_set(this.swigCPtr, this, str);
    }

    public void setSlotWidth(int i) {
        NLEPresetJNI.NPDynamicSlotInfo_slotWidth_set(this.swigCPtr, this, i);
    }

    public void setSwapMaterials(boolean z) {
        NLEPresetJNI.NPDynamicSlotInfo_swapMaterials_set(this.swigCPtr, this, z);
    }

    public void setUUID(String str) {
        NLEPresetJNI.NPDynamicSlotInfo_UUID_set(this.swigCPtr, this, str);
    }

    public void setUpdateResource(boolean z) {
        NLEPresetJNI.NPDynamicSlotInfo_updateResource_set(this.swigCPtr, this, z);
    }

    public void setClip(NLEStyClip nLEStyClip) {
        NLEPresetJNI.NPDynamicSlotInfo_clip_set(this.swigCPtr, this, NLEStyClip.LIZ(nLEStyClip), nLEStyClip);
    }

    public void setLivePhotoType(NLELivePhotoType nLELivePhotoType) {
        NLEPresetJNI.NPDynamicSlotInfo_livePhotoType_set(this.swigCPtr, this, nLELivePhotoType.swigValue());
    }

    public void setPreprocessType(NPDynamicSlotPreprocessType nPDynamicSlotPreprocessType) {
        NLEPresetJNI.NPDynamicSlotInfo_preprocessType_set(this.swigCPtr, this, nPDynamicSlotPreprocessType.swigValue());
    }

    public void setResourceType(NLEResType nLEResType) {
        NLEPresetJNI.NPDynamicSlotInfo_resourceType_set(this.swigCPtr, this, nLEResType.swigValue());
    }

    public void setSlotExtraType(NPSlotExtraType nPSlotExtraType) {
        NLEPresetJNI.NPDynamicSlotInfo_slotExtraType_set(this.swigCPtr, this, nPSlotExtraType.swigValue());
    }

    public void setSlotType(NPDynamicSlotType nPDynamicSlotType) {
        NLEPresetJNI.NPDynamicSlotInfo_slotType_set(this.swigCPtr, this, nPDynamicSlotType.swigValue());
    }

    public NPDynamicSlotInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
