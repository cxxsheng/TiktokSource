package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPFeatureInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public ArrayList<NPFaceFeatureInfo> getM_faceFeatureInfos() {
        return NLEPresetJNI.NPFeatureInfo_getM_faceFeatureInfos(this.swigCPtr, this);
    }

    public ArrayList<NPScoreFeatureInfo> getM_scoreFeatureInfos() {
        return NLEPresetJNI.NPFeatureInfo_getM_scoreFeatureInfos(this.swigCPtr, this);
    }

    public NPFeatureInfo() {
        this(NLEPresetJNI.new_NPFeatureInfo__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPFeatureInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPFeatureInfo nPFeatureInfo) {
        if (nPFeatureInfo == null) {
            return 0L;
        }
        return nPFeatureInfo.swigCPtr;
    }

    public void setM_faceFeatureInfos(ArrayList<NPFaceFeatureInfo> arrayList) {
        NLEPresetJNI.NPFeatureInfo_setM_faceFeatureInfos(this.swigCPtr, this, arrayList);
    }

    public void setM_scoreFeatureInfos(ArrayList<NPScoreFeatureInfo> arrayList) {
        NLEPresetJNI.NPFeatureInfo_setM_scoreFeatureInfos(this.swigCPtr, this, arrayList);
    }

    public NPFeatureInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPFeatureInfo(ArrayList<NPFaceFeatureInfo> arrayList, ArrayList<NPScoreFeatureInfo> arrayList2) {
        this(NLEPresetJNI.new_NPFeatureInfo__SWIG_1(arrayList, arrayList2), true);
    }
}
