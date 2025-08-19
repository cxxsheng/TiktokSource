package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLESize;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes32.dex */
public class NPMaterial {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getEnable() {
        return NLEPresetJNI.NPMaterial_getEnable(this.swigCPtr, this);
    }

    public ArrayList<String> getExtraKeys() {
        return NLEPresetJNI.NPMaterial_getExtraKeys(this.swigCPtr, this);
    }

    public String getFilePath() {
        return NLEPresetJNI.NPMaterial_getFilePath(this.swigCPtr, this);
    }

    public long getFollowShootStart() {
        return NLEPresetJNI.NPMaterial_getFollowShootStart(this.swigCPtr, this);
    }

    public String getLivePhotoID() {
        return NLEPresetJNI.NPMaterial_getLivePhotoID(this.swigCPtr, this);
    }

    public String getMaterialID() {
        return NLEPresetJNI.NPMaterial_getMaterialID(this.swigCPtr, this);
    }

    public String getMaterialInfo() {
        return NLEPresetJNI.NPMaterial_getMaterialInfo(this.swigCPtr, this);
    }

    public ArrayList<NPMaterialFace> getNPMaterialFaces() {
        return NLEPresetJNI.NPMaterial_getNPMaterialFaces(this.swigCPtr, this);
    }

    public String getOriginFilePath() {
        return NLEPresetJNI.NPMaterial_getOriginFilePath(this.swigCPtr, this);
    }

    public String getSlotID() {
        return NLEPresetJNI.NPMaterial_getSlotID(this.swigCPtr, this);
    }

    public NLELivePhotoType getLivePhotoType() {
        return NLELivePhotoType.swigToEnum(NLEPresetJNI.NPMaterial_getLivePhotoType(this.swigCPtr, this));
    }

    public NLESize getSize() {
        return new NLESize(NLEPresetJNI.NPMaterial_getSize(this.swigCPtr, this), true);
    }

    public NPMaterial deepClone() {
        long jNPMaterial_deepClone = NLEPresetJNI.NPMaterial_deepClone(this.swigCPtr, this);
        if (jNPMaterial_deepClone == 0) {
            return null;
        }
        return new NPMaterial(jNPMaterial_deepClone, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPMaterial(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEStyClip getClip() {
        long jNPMaterial_getClip = NLEPresetJNI.NPMaterial_getClip(this.swigCPtr, this);
        if (jNPMaterial_getClip == 0) {
            return null;
        }
        return new NLEStyClip(jNPMaterial_getClip, true);
    }

    public NPMaterial getLivePhotoVideo() {
        long jNPMaterial_getLivePhotoVideo = NLEPresetJNI.NPMaterial_getLivePhotoVideo(this.swigCPtr, this);
        if (jNPMaterial_getLivePhotoVideo == 0) {
            return null;
        }
        return new NPMaterial(jNPMaterial_getLivePhotoVideo, true);
    }

    public NPPreprocessInfo getPreprocessInfo() {
        long jNPMaterial_getPreprocessInfo = NLEPresetJNI.NPMaterial_getPreprocessInfo(this.swigCPtr, this);
        if (jNPMaterial_getPreprocessInfo == 0) {
            return null;
        }
        return new NPPreprocessInfo(jNPMaterial_getPreprocessInfo, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPMaterial nPMaterial) {
        if (nPMaterial == null) {
            return 0L;
        }
        return nPMaterial.swigCPtr;
    }

    public String getExtraInfo(String str) {
        return NLEPresetJNI.NPMaterial_getExtraInfo(this.swigCPtr, this, str);
    }

    public void setEnable(boolean z) {
        NLEPresetJNI.NPMaterial_setEnable(this.swigCPtr, this, z);
    }

    public void setExtraInfo(HashMap<String, String> map) {
        NLEPresetJNI.NPMaterial_setExtraInfo__SWIG_1(this.swigCPtr, this, map);
    }

    public void setFilePath(String str) {
        NLEPresetJNI.NPMaterial_setFilePath(this.swigCPtr, this, str);
    }

    public void setFollowShootStart(long j) {
        NLEPresetJNI.NPMaterial_setFollowShootStart(this.swigCPtr, this, j);
    }

    public void setLivePhotoID(String str) {
        NLEPresetJNI.NPMaterial_setLivePhotoID(this.swigCPtr, this, str);
    }

    public void setMaterialID(String str) {
        NLEPresetJNI.NPMaterial_setMaterialID(this.swigCPtr, this, str);
    }

    public void setMaterialInfo(String str) {
        NLEPresetJNI.NPMaterial_setMaterialInfo(this.swigCPtr, this, str);
    }

    public void setNPMaterialFaces(ArrayList<NPMaterialFace> arrayList) {
        NLEPresetJNI.NPMaterial_setNPMaterialFaces(this.swigCPtr, this, arrayList);
    }

    public void setOriginFilePath(String str) {
        NLEPresetJNI.NPMaterial_setOriginFilePath(this.swigCPtr, this, str);
    }

    public void setSlotID(String str) {
        NLEPresetJNI.NPMaterial_setSlotID(this.swigCPtr, this, str);
    }

    public void setClip(NLEStyClip nLEStyClip) {
        NLEPresetJNI.NPMaterial_setClip(this.swigCPtr, this, NLEStyClip.LIZ(nLEStyClip), nLEStyClip);
    }

    public void setLivePhotoType(NLELivePhotoType nLELivePhotoType) {
        NLEPresetJNI.NPMaterial_setLivePhotoType(this.swigCPtr, this, nLELivePhotoType.swigValue());
    }

    public void setLivePhotoVideo(NPMaterial nPMaterial) {
        NLEPresetJNI.NPMaterial_setLivePhotoVideo(this.swigCPtr, this, getCPtr(nPMaterial), nPMaterial);
    }

    public void setPreprocessInfo(NPPreprocessInfo nPPreprocessInfo) {
        NLEPresetJNI.NPMaterial_setPreprocessInfo(this.swigCPtr, this, NPPreprocessInfo.getCPtr(nPPreprocessInfo), nPPreprocessInfo);
    }

    public NPMaterial(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void setSize(double d, double d2) {
        NLEPresetJNI.NPMaterial_setSize(this.swigCPtr, this, d, d2);
    }

    public void setExtraInfo(String str, String str2) {
        NLEPresetJNI.NPMaterial_setExtraInfo__SWIG_0(this.swigCPtr, this, str, str2);
    }

    public NPMaterial(String str, String str2) {
        this(NLEPresetJNI.new_NPMaterial__SWIG_0(str, str2), true);
    }

    public NPMaterial(String str, String str2, double d, double d2) {
        this(NLEPresetJNI.new_NPMaterial__SWIG_1(str, str2, d, d2), true);
    }
}
