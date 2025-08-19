package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLESize;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;

/* loaded from: classes32.dex */
public class TemplatePackInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getCapabilitiesJson() {
        return NLEPresetJNI.TemplatePackInfo_capabilitiesJson_get(this.swigCPtr, this);
    }

    public String getExtraResourcePath() {
        return NLEPresetJNI.TemplatePackInfo_extraResourcePath_get(this.swigCPtr, this);
    }

    public boolean getReferenceOriginBitRate() {
        return NLEPresetJNI.TemplatePackInfo_referenceOriginBitRate_get(this.swigCPtr, this);
    }

    public String getResourceWorkspace() {
        return NLEPresetJNI.TemplatePackInfo_resourceWorkspace_get(this.swigCPtr, this);
    }

    public int getVideoBitRate() {
        return NLEPresetJNI.TemplatePackInfo_videoBitRate_get(this.swigCPtr, this);
    }

    public boolean getVideoOnlyIfNeed() {
        return NLEPresetJNI.TemplatePackInfo_videoOnlyIfNeed_get(this.swigCPtr, this);
    }

    public String getZipFolder() {
        return NLEPresetJNI.TemplatePackInfo_zipFolder_get(this.swigCPtr, this);
    }

    public TemplatePackInfo() {
        this(NLEPresetJNI.new_TemplatePackInfo(), true);
    }

    public NLESize getLimitMaxSize() {
        return new NLESize(NLEPresetJNI.TemplatePackInfo_limitMaxSize_get(this.swigCPtr, this), true);
    }

    public static TemplatePackInfo createTemplatePackInfo() {
        long jTemplatePackInfo_createTemplatePackInfo = NLEPresetJNI.TemplatePackInfo_createTemplatePackInfo();
        if (jTemplatePackInfo_createTemplatePackInfo == 0) {
            return null;
        }
        return new TemplatePackInfo(jTemplatePackInfo_createTemplatePackInfo, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_TemplatePackInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLETemplateModel getTemplateModel() {
        long jTemplatePackInfo_templateModel_get = NLEPresetJNI.TemplatePackInfo_templateModel_get(this.swigCPtr, this);
        if (jTemplatePackInfo_templateModel_get == 0) {
            return null;
        }
        return new NLETemplateModel(jTemplatePackInfo_templateModel_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(TemplatePackInfo templatePackInfo) {
        if (templatePackInfo == null) {
            return 0L;
        }
        return templatePackInfo.swigCPtr;
    }

    public void setCapabilitiesJson(String str) {
        NLEPresetJNI.TemplatePackInfo_capabilitiesJson_set(this.swigCPtr, this, str);
    }

    public void setExtraResourcePath(String str) {
        NLEPresetJNI.TemplatePackInfo_extraResourcePath_set(this.swigCPtr, this, str);
    }

    public void setReferenceOriginBitRate(boolean z) {
        NLEPresetJNI.TemplatePackInfo_referenceOriginBitRate_set(this.swigCPtr, this, z);
    }

    public void setResourceWorkspace(String str) {
        NLEPresetJNI.TemplatePackInfo_resourceWorkspace_set(this.swigCPtr, this, str);
    }

    public void setVideoBitRate(int i) {
        NLEPresetJNI.TemplatePackInfo_videoBitRate_set(this.swigCPtr, this, i);
    }

    public void setVideoOnlyIfNeed(boolean z) {
        NLEPresetJNI.TemplatePackInfo_videoOnlyIfNeed_set(this.swigCPtr, this, z);
    }

    public void setZipFolder(String str) {
        NLEPresetJNI.TemplatePackInfo_zipFolder_set(this.swigCPtr, this, str);
    }

    public void setLimitMaxSize(NLESize nLESize) {
        NLEPresetJNI.TemplatePackInfo_limitMaxSize_set(this.swigCPtr, this, NLESize.LIZ(nLESize), nLESize);
    }

    public void setTemplateModel(NLETemplateModel nLETemplateModel) {
        NLEPresetJNI.TemplatePackInfo_templateModel_set(this.swigCPtr, this, NLETemplateModel.LJL(nLETemplateModel), nLETemplateModel);
    }

    public TemplatePackInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
