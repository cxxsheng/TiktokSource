package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;

/* loaded from: classes32.dex */
public class NPDynamicResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getEffectURS() {
        return NLEPresetJNI.NPDynamicResult_getEffectURS(this.swigCPtr, this);
    }

    public long getMusicClipEndTime() {
        return NLEPresetJNI.NPDynamicResult_getMusicClipEndTime(this.swigCPtr, this);
    }

    public long getMusicClipStartTime() {
        return NLEPresetJNI.NPDynamicResult_getMusicClipStartTime(this.swigCPtr, this);
    }

    public String getMusicPath() {
        return NLEPresetJNI.NPDynamicResult_getMusicPath(this.swigCPtr, this);
    }

    public String getRequestID() {
        return NLEPresetJNI.NPDynamicResult_getRequestID(this.swigCPtr, this);
    }

    public String getTemplateID() {
        return NLEPresetJNI.NPDynamicResult_getTemplateID(this.swigCPtr, this);
    }

    public NPDynamicResultType getType() {
        return NPDynamicResultType.swigToEnum(NLEPresetJNI.NPDynamicResult_type_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPDynamicResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEAlgorithmPath getBeatsPath() {
        long jNPDynamicResult_getBeatsPath = NLEPresetJNI.NPDynamicResult_getBeatsPath(this.swigCPtr, this);
        if (jNPDynamicResult_getBeatsPath == 0) {
            return null;
        }
        return new NLEAlgorithmPath(jNPDynamicResult_getBeatsPath, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPDynamicResult nPDynamicResult) {
        if (nPDynamicResult == null) {
            return 0L;
        }
        return nPDynamicResult.swigCPtr;
    }

    public void setEffectURS(String str) {
        NLEPresetJNI.NPDynamicResult_setEffectURS(this.swigCPtr, this, str);
    }

    public void setMusicClipEndTime(long j) {
        NLEPresetJNI.NPDynamicResult_setMusicClipEndTime(this.swigCPtr, this, j);
    }

    public void setMusicClipStartTime(long j) {
        NLEPresetJNI.NPDynamicResult_setMusicClipStartTime(this.swigCPtr, this, j);
    }

    public void setMusicPath(String str) {
        NLEPresetJNI.NPDynamicResult_setMusicPath(this.swigCPtr, this, str);
    }

    public void setRequestID(String str) {
        NLEPresetJNI.NPDynamicResult_setRequestID(this.swigCPtr, this, str);
    }

    public void setTemplateID(String str) {
        NLEPresetJNI.NPDynamicResult_setTemplateID(this.swigCPtr, this, str);
    }

    public NPDynamicResult(NPDynamicResultType nPDynamicResultType) {
        this(NLEPresetJNI.new_NPDynamicResult(nPDynamicResultType.swigValue()), true);
    }

    public void setBeatsPath(NLEAlgorithmPath nLEAlgorithmPath) {
        NLEPresetJNI.NPDynamicResult_setBeatsPath(this.swigCPtr, this, NLEAlgorithmPath.LIZIZ(nLEAlgorithmPath), nLEAlgorithmPath);
    }

    public void setType(NPDynamicResultType nPDynamicResultType) {
        NLEPresetJNI.NPDynamicResult_type_set(this.swigCPtr, this, nPDynamicResultType.swigValue());
    }

    public NPDynamicResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
