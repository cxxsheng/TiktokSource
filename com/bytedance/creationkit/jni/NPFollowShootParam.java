package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLEStyClip;

/* loaded from: classes32.dex */
public class NPFollowShootParam {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void clearTimeAndClipInfo() {
        NLEPresetJNI.NPFollowShootParam_clearTimeAndClipInfo(this.swigCPtr, this);
    }

    public String getMutableSlotID() {
        return NLEPresetJNI.NPFollowShootParam_getMutableSlotID(this.swigCPtr, this);
    }

    public long getResourceDuration() {
        return NLEPresetJNI.NPFollowShootParam_getResourceDuration(this.swigCPtr, this);
    }

    public long getResourceHeight() {
        return NLEPresetJNI.NPFollowShootParam_getResourceHeight(this.swigCPtr, this);
    }

    public long getResourceWidth() {
        return NLEPresetJNI.NPFollowShootParam_getResourceWidth(this.swigCPtr, this);
    }

    public long getTimeClipEnd() {
        return NLEPresetJNI.NPFollowShootParam_getTimeClipEnd(this.swigCPtr, this);
    }

    public long getTimeClipStart() {
        return NLEPresetJNI.NPFollowShootParam_getTimeClipStart(this.swigCPtr, this);
    }

    public NPFollowShootParam() {
        this(NLEPresetJNI.new_NPFollowShootParam__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPFollowShootParam(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEStyClip getClip() {
        long jNPFollowShootParam_getClip = NLEPresetJNI.NPFollowShootParam_getClip(this.swigCPtr, this);
        if (jNPFollowShootParam_getClip == 0) {
            return null;
        }
        return new NLEStyClip(jNPFollowShootParam_getClip, true);
    }

    public NPFeatureInfo getFeatureInfo() {
        long jNPFollowShootParam_getFeatureInfo = NLEPresetJNI.NPFollowShootParam_getFeatureInfo(this.swigCPtr, this);
        if (jNPFollowShootParam_getFeatureInfo == 0) {
            return null;
        }
        return new NPFeatureInfo(jNPFollowShootParam_getFeatureInfo, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPFollowShootParam nPFollowShootParam) {
        if (nPFollowShootParam == null) {
            return 0L;
        }
        return nPFollowShootParam.swigCPtr;
    }

    public void setMutableSlotID(String str) {
        NLEPresetJNI.NPFollowShootParam_setMutableSlotID(this.swigCPtr, this, str);
    }

    public void setResourceDuration(long j) {
        NLEPresetJNI.NPFollowShootParam_setResourceDuration(this.swigCPtr, this, j);
    }

    public void setResourceHeight(long j) {
        NLEPresetJNI.NPFollowShootParam_setResourceHeight(this.swigCPtr, this, j);
    }

    public void setResourceWidth(long j) {
        NLEPresetJNI.NPFollowShootParam_setResourceWidth(this.swigCPtr, this, j);
    }

    public void setTimeClipEnd(long j) {
        NLEPresetJNI.NPFollowShootParam_setTimeClipEnd(this.swigCPtr, this, j);
    }

    public void setTimeClipStart(long j) {
        NLEPresetJNI.NPFollowShootParam_setTimeClipStart(this.swigCPtr, this, j);
    }

    public NPFollowShootParam(String str) {
        this(NLEPresetJNI.new_NPFollowShootParam__SWIG_1(str), true);
    }

    public void setClip(NLEStyClip nLEStyClip) {
        NLEPresetJNI.NPFollowShootParam_setClip(this.swigCPtr, this, NLEStyClip.LIZ(nLEStyClip), nLEStyClip);
    }

    public void setFeatureInfo(NPFeatureInfo nPFeatureInfo) {
        NLEPresetJNI.NPFollowShootParam_setFeatureInfo(this.swigCPtr, this, NPFeatureInfo.getCPtr(nPFeatureInfo), nPFeatureInfo);
    }

    public NPFollowShootParam(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
