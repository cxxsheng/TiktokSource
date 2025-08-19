package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPSlotMappingInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPSlotMappingInfo() {
        this(NLEPresetJNI.new_NPSlotMappingInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPSlotMappingInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPSlotMappingInfo nPSlotMappingInfo) {
        if (nPSlotMappingInfo == null) {
            return 0L;
        }
        return nPSlotMappingInfo.swigCPtr;
    }

    public static boolean containsRecommendInfo(NPPreset nPPreset) {
        return NLEPresetJNI.NPSlotMappingInfo_containsRecommendInfo(NPPreset.getCPtr(nPPreset), nPPreset);
    }

    public NPSlotMappingInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static ArrayList<NLETrackSlot> getSlotsByMaterialID(ArrayList<NLETrackSlot> arrayList, String str) {
        return NLEPresetJNI.NPSlotMappingInfo_getSlotsByMaterialID__SWIG_2(arrayList, str);
    }

    public static ArrayList<NLETrackSlot> getSlotsBySegmentUUID(ArrayList<NLETrackSlot> arrayList, String str) {
        return NLEPresetJNI.NPSlotMappingInfo_getSlotsBySegmentUUID__SWIG_1(arrayList, str);
    }

    public static boolean isRepoductionSlot(NLEModel nLEModel, NLETrackSlot nLETrackSlot) {
        return NLEPresetJNI.NPSlotMappingInfo_isRepoductionSlot(NLEModel.LJJJJL(nLEModel), nLEModel, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public static ArrayList<NLETrackSlot> getSlotsByMaterialID(NLEModel nLEModel, String str) {
        return NLEPresetJNI.NPSlotMappingInfo_getSlotsByMaterialID__SWIG_0(NLEModel.LJJJJL(nLEModel), nLEModel, str);
    }

    public static ArrayList<NLETrackSlot> getSlotsByMaterialID(ArrayList<NLETrackSlot> arrayList, String str, boolean z) {
        return NLEPresetJNI.NPSlotMappingInfo_getSlotsByMaterialID__SWIG_1(arrayList, str, z);
    }

    public static ArrayList<NLETrackSlot> getSlotsBySegmentUUID(ArrayList<NLETrackSlot> arrayList, String str, boolean z) {
        return NLEPresetJNI.NPSlotMappingInfo_getSlotsBySegmentUUID__SWIG_0(arrayList, str, z);
    }

    public static boolean adaptRecommendForFollowShoot(NPPreset nPPreset, NPApplyTarget nPApplyTarget, ArrayList<NPFollowShootParam> arrayList) {
        return NLEPresetJNI.NPSlotMappingInfo_adaptRecommendForFollowShoot(NPPreset.getCPtr(nPPreset), nPPreset, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, arrayList);
    }
}
