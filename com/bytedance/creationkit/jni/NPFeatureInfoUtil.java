package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPFeatureInfoUtil {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPFeatureInfoUtil() {
        this(NLEPresetJNI.new_NPFeatureInfoUtil(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPFeatureInfoUtil(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPFeatureInfoUtil nPFeatureInfoUtil) {
        if (nPFeatureInfoUtil == null) {
            return 0L;
        }
        return nPFeatureInfoUtil.swigCPtr;
    }

    public NPFeatureInfoUtil(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static boolean updateFollowShootParamWithFeatureInfo(NPFollowShootParam nPFollowShootParam, NPDynamicSlotInfo nPDynamicSlotInfo) {
        return NLEPresetJNI.NPFeatureInfoUtil_updateFollowShootParamWithFeatureInfo(NPFollowShootParam.getCPtr(nPFollowShootParam), nPFollowShootParam, NPDynamicSlotInfo.getCPtr(nPDynamicSlotInfo), nPDynamicSlotInfo);
    }
}
