package com.bytedance.creationkit.jni;

import com.bytedance.creationkit.jni.NPGenericTemplateInfo;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPPreset {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean containCornerBorderFilter() {
        return NLEPresetJNI.NPPreset_containCornerBorderFilter(this.swigCPtr, this);
    }

    public boolean containKeyFrameSlot() {
        return NLEPresetJNI.NPPreset_containKeyFrameSlot(this.swigCPtr, this);
    }

    public boolean containMultiEffectFilter() {
        return NLEPresetJNI.NPPreset_containMultiEffectFilter(this.swigCPtr, this);
    }

    public String getAlign_mode() {
        return NLEPresetJNI.NPPreset_align_mode_get(this.swigCPtr, this);
    }

    public String getAllExtra() {
        return NLEPresetJNI.NPPreset_getAllExtra(this.swigCPtr, this);
    }

    public ArrayList<String> getExtraKeys() {
        return NLEPresetJNI.NPPreset_getExtraKeys(this.swigCPtr, this);
    }

    public boolean getIsImageTemplate() {
        return NLEPresetJNI.NPPreset_isImageTemplate_get(this.swigCPtr, this);
    }

    public boolean getIsLivephotoTemplate() {
        return NLEPresetJNI.NPPreset_isLivephotoTemplate_get(this.swigCPtr, this);
    }

    public boolean getIsWithRecommendInfo() {
        return NLEPresetJNI.NPPreset_isWithRecommendInfo_get(this.swigCPtr, this);
    }

    public String getPresetID() {
        return NLEPresetJNI.NPPreset_getPresetID(this.swigCPtr, this);
    }

    public String getTemplateID() {
        return NLEPresetJNI.NPPreset_templateID_get(this.swigCPtr, this);
    }

    public boolean isDynamicTemplate() {
        return NLEPresetJNI.NPPreset_isDynamicTemplate(this.swigCPtr, this);
    }

    public boolean isMusicBeatsTemplate() {
        return NLEPresetJNI.NPPreset_isMusicBeatsTemplate(this.swigCPtr, this);
    }

    public boolean isVideoTemplate() {
        return NLEPresetJNI.NPPreset_isVideoTemplate(this.swigCPtr, this);
    }

    public boolean isVideoTemplateAlignCanvas() {
        return NLEPresetJNI.NPPreset_isVideoTemplateAlignCanvas(this.swigCPtr, this);
    }

    public NPGenericTemplateInfo.NPGenericTemplateSubType getTemplateSubType() {
        return NPGenericTemplateInfo.NPGenericTemplateSubType.swigToEnum(NLEPresetJNI.NPPreset_templateSubType_get(this.swigCPtr, this));
    }

    public NPGenericTemplateInfo.NPGenericTemplateType getTemplateType() {
        return NPGenericTemplateInfo.NPGenericTemplateType.swigToEnum(NLEPresetJNI.NPPreset_templateType_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPPreset(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEModel getContentModel() {
        long jNPPreset_getContentModel = NLEPresetJNI.NPPreset_getContentModel(this.swigCPtr, this);
        if (jNPPreset_getContentModel == 0) {
            return null;
        }
        return new NLEModel(jNPPreset_getContentModel, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPPreset nPPreset) {
        if (nPPreset == null) {
            return 0L;
        }
        return nPPreset.swigCPtr;
    }

    public String getExtra(String str) {
        return NLEPresetJNI.NPPreset_getExtra(this.swigCPtr, this, str);
    }

    public void removeExtraWithKey(String str) {
        NLEPresetJNI.NPPreset_removeExtraWithKey(this.swigCPtr, this, str);
    }

    public void setAlign_mode(String str) {
        NLEPresetJNI.NPPreset_align_mode_set(this.swigCPtr, this, str);
    }

    public void setAllExtra(String str) {
        NLEPresetJNI.NPPreset_setAllExtra(this.swigCPtr, this, str);
    }

    public void setIsImageTemplate(boolean z) {
        NLEPresetJNI.NPPreset_isImageTemplate_set(this.swigCPtr, this, z);
    }

    public void setIsLivephotoTemplate(boolean z) {
        NLEPresetJNI.NPPreset_isLivephotoTemplate_set(this.swigCPtr, this, z);
    }

    public void setIsWithRecommendInfo(boolean z) {
        NLEPresetJNI.NPPreset_isWithRecommendInfo_set(this.swigCPtr, this, z);
    }

    public void setTemplateID(String str) {
        NLEPresetJNI.NPPreset_templateID_set(this.swigCPtr, this, str);
    }

    public void setContentModel(NLEModel nLEModel) {
        NLEPresetJNI.NPPreset_setContentModel(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel);
    }

    public void setTemplateSubType(NPGenericTemplateInfo.NPGenericTemplateSubType nPGenericTemplateSubType) {
        NLEPresetJNI.NPPreset_templateSubType_set(this.swigCPtr, this, nPGenericTemplateSubType.swigValue());
    }

    public void setTemplateType(NPGenericTemplateInfo.NPGenericTemplateType nPGenericTemplateType) {
        NLEPresetJNI.NPPreset_templateType_set(this.swigCPtr, this, nPGenericTemplateType.swigValue());
    }

    public NPPreset(String str) {
        this(NLEPresetJNI.new_NPPreset__SWIG_0(str), true);
    }

    public NPPreset(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void setExtra(String str, String str2) {
        NLEPresetJNI.NPPreset_setExtra(this.swigCPtr, this, str, str2);
    }

    public NPPreset(String str, NLEModel nLEModel) {
        this(NLEPresetJNI.new_NPPreset__SWIG_1(str, NLEModel.LJJJJL(nLEModel), nLEModel), true);
    }
}
