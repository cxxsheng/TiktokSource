package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPPreprocessParams {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getApplyFromAIGCAsyncRecovery() {
        return NLEPresetJNI.NPPreprocessParams_getApplyFromAIGCAsyncRecovery(this.swigCPtr, this);
    }

    public boolean getContinueApplyWithPreprocessFail() {
        return NLEPresetJNI.NPPreprocessParams_getContinueApplyWithPreprocessFail(this.swigCPtr, this);
    }

    public boolean getMEnableAIGCTask() {
        return NLEPresetJNI.NPPreprocessParams_mEnableAIGCTask_get(this.swigCPtr, this);
    }

    public boolean getMEnableMattingSlotAdapt() {
        return NLEPresetJNI.NPPreprocessParams_mEnableMattingSlotAdapt_get(this.swigCPtr, this);
    }

    public boolean getMUpdateMusicBeats() {
        return NLEPresetJNI.NPPreprocessParams_mUpdateMusicBeats_get(this.swigCPtr, this);
    }

    public boolean getNeedPreprocess() {
        return NLEPresetJNI.NPPreprocessParams_getNeedPreprocess(this.swigCPtr, this);
    }

    public String getPreprocessPath() {
        return NLEPresetJNI.NPPreprocessParams_getPreprocessPath(this.swigCPtr, this);
    }

    public String getTargetModelUuid() {
        return NLEPresetJNI.NPPreprocessParams_getTargetModelUuid(this.swigCPtr, this);
    }

    public String getTemplateWorkspace() {
        return NLEPresetJNI.NPPreprocessParams_getTemplateWorkspace(this.swigCPtr, this);
    }

    public NPPreprocessParams() {
        this(NLEPresetJNI.new_NPPreprocessParams__SWIG_0(), true);
    }

    public SWIGTYPE_p_std__weak_ptrT_nle__preset__INPDynamicTemplateDelegate_t getDynamicTemplateDelegate() {
        return new SWIGTYPE_p_std__weak_ptrT_nle__preset__INPDynamicTemplateDelegate_t(NLEPresetJNI.NPPreprocessParams_getDynamicTemplateDelegate(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPPreprocessParams(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NPGenericTemplatePreprocessMaterialCallback getCallback() {
        long jNPPreprocessParams_getCallback = NLEPresetJNI.NPPreprocessParams_getCallback(this.swigCPtr, this);
        if (jNPPreprocessParams_getCallback == 0) {
            return null;
        }
        return new NPGenericTemplatePreprocessMaterialCallback(jNPPreprocessParams_getCallback, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPPreprocessParams nPPreprocessParams) {
        if (nPPreprocessParams == null) {
            return 0L;
        }
        return nPPreprocessParams.swigCPtr;
    }

    public void setApplyFromAIGCAsyncRecovery(boolean z) {
        NLEPresetJNI.NPPreprocessParams_setApplyFromAIGCAsyncRecovery(this.swigCPtr, this, z);
    }

    public void setContinueApplyWithPreprocessFail(boolean z) {
        NLEPresetJNI.NPPreprocessParams_setContinueApplyWithPreprocessFail(this.swigCPtr, this, z);
    }

    public void setMEnableAIGCTask(boolean z) {
        NLEPresetJNI.NPPreprocessParams_mEnableAIGCTask_set(this.swigCPtr, this, z);
    }

    public void setMEnableMattingSlotAdapt(boolean z) {
        NLEPresetJNI.NPPreprocessParams_mEnableMattingSlotAdapt_set(this.swigCPtr, this, z);
    }

    public void setMUpdateMusicBeats(boolean z) {
        NLEPresetJNI.NPPreprocessParams_mUpdateMusicBeats_set(this.swigCPtr, this, z);
    }

    public void setNeedPreprocess(boolean z) {
        NLEPresetJNI.NPPreprocessParams_setNeedPreprocess(this.swigCPtr, this, z);
    }

    public void setPreprocessPath(String str) {
        NLEPresetJNI.NPPreprocessParams_setPreprocessPath(this.swigCPtr, this, str);
    }

    public void setTargetModelUuid(String str) {
        NLEPresetJNI.NPPreprocessParams_setTargetModelUuid(this.swigCPtr, this, str);
    }

    public void setTemplateWorkspace(String str) {
        NLEPresetJNI.NPPreprocessParams_setTemplateWorkspace(this.swigCPtr, this, str);
    }

    public void setAIGCPreprocessDelegate(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate) {
        NLEPresetJNI.NPPreprocessParams_setAIGCPreprocessDelegate(this.swigCPtr, this, INPPreprocessAIGCDelegate.getCPtr(iNPPreprocessAIGCDelegate), iNPPreprocessAIGCDelegate);
    }

    public void setCallback(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback) {
        NLEPresetJNI.NPPreprocessParams_setCallback(this.swigCPtr, this, NPGenericTemplatePreprocessMaterialCallback.getCPtr(nPGenericTemplatePreprocessMaterialCallback), nPGenericTemplatePreprocessMaterialCallback);
    }

    public void setCustomInfoPreprocessDelegate(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate) {
        NLEPresetJNI.NPPreprocessParams_setCustomInfoPreprocessDelegate(this.swigCPtr, this, INPPreprocessCustomInfoDelegate.getCPtr(iNPPreprocessCustomInfoDelegate), iNPPreprocessCustomInfoDelegate);
    }

    public void setDynamicTemplateDelegate(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate) {
        NLEPresetJNI.NPPreprocessParams_setDynamicTemplateDelegate(this.swigCPtr, this, INPDynamicTemplateDelegate.getCPtr(iNPDynamicTemplateDelegate), iNPDynamicTemplateDelegate);
    }

    public void setTTSDelegate(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate) {
        NLEPresetJNI.NPPreprocessParams_setTTSDelegate(this.swigCPtr, this, INPPreprocessTTSDelegate.getCPtr(iNPPreprocessTTSDelegate), iNPPreprocessTTSDelegate);
    }

    public NPPreprocessParams(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPPreprocessParams(boolean z, boolean z2, String str, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback) {
        this(NLEPresetJNI.new_NPPreprocessParams__SWIG_1(z, z2, str, NPGenericTemplatePreprocessMaterialCallback.getCPtr(nPGenericTemplatePreprocessMaterialCallback), nPGenericTemplatePreprocessMaterialCallback), true);
    }
}
