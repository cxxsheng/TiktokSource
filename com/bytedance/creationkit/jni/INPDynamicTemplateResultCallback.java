package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class INPDynamicTemplateResultCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPDynamicTemplateResultCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback) {
        if (iNPDynamicTemplateResultCallback == null) {
            return 0L;
        }
        return iNPDynamicTemplateResultCallback.swigCPtr;
    }

    public INPDynamicTemplateResultCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onProgress(String str, String str2, float f) {
        NLEPresetJNI.INPDynamicTemplateResultCallback_onProgress(this.swigCPtr, this, str, str2, f);
    }

    public void onFailure(String str, String str2, NPError nPError) {
        NLEPresetJNI.INPDynamicTemplateResultCallback_onFailure(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
    }

    public void onSuccess(String str, String str2, NPDynamicResult nPDynamicResult) {
        NLEPresetJNI.INPDynamicTemplateResultCallback_onSuccess(this.swigCPtr, this, str, str2, NPDynamicResult.getCPtr(nPDynamicResult), nPDynamicResult);
    }

    public INPDynamicTemplateResultCallback(SWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPDynamicResult_t_constF_t sWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPDynamicResult_t_constF_t, SWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_float_constF_t sWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_float_constF_t, SWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPError_t_const_RF_t sWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPError_t_const_RF_t) {
        this(NLEPresetJNI.new_INPDynamicTemplateResultCallback(SWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPDynamicResult_t_constF_t.getCPtr(sWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPDynamicResult_t_constF_t), SWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_float_constF_t.getCPtr(sWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_float_constF_t), SWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPError_t_const_RF_t.getCPtr(sWIGTYPE_p_std__functionT_void_fstd__string_const_std__string_const_std__shared_ptrT_nle__preset__NPError_t_const_RF_t)), true);
    }
}
