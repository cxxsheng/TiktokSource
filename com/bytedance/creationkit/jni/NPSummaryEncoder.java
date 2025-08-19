package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLETemplateModel;

/* loaded from: classes32.dex */
public class NPSummaryEncoder {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPSummaryEncoder() {
        this(NLEPresetJNI.new_NPSummaryEncoder(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPSummaryEncoder(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPSummaryEncoder nPSummaryEncoder) {
        if (nPSummaryEncoder == null) {
            return 0L;
        }
        return nPSummaryEncoder.swigCPtr;
    }

    public String encodeFromPreset(NPPreset nPPreset) {
        return NLEPresetJNI.NPSummaryEncoder_encodeFromPreset(this.swigCPtr, this, NPPreset.getCPtr(nPPreset), nPPreset);
    }

    public String encodeFromTemplateModel(NLETemplateModel nLETemplateModel) {
        return NLEPresetJNI.NPSummaryEncoder_encodeFromTemplateModel(this.swigCPtr, this, NLETemplateModel.LJL(nLETemplateModel), nLETemplateModel);
    }

    public NPSummaryEncoder(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
