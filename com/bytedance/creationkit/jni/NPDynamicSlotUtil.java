package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPDynamicSlotUtil {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPDynamicSlotUtil() {
        this(NLEPresetJNI.new_NPDynamicSlotUtil(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPDynamicSlotUtil(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPDynamicSlotUtil nPDynamicSlotUtil) {
        if (nPDynamicSlotUtil == null) {
            return 0L;
        }
        return nPDynamicSlotUtil.swigCPtr;
    }

    public static ArrayList<NPDynamicSlotInfo> getDynamicSlotInfosFromLVExtra(String str) {
        return NLEPresetJNI.NPDynamicSlotUtil_getDynamicSlotInfosFromLVExtra(str);
    }

    public static boolean isContainedDynamicElement(String str) {
        return NLEPresetJNI.NPDynamicSlotUtil_isContainedDynamicElement(str);
    }

    public static ArrayList<NPDynamicSlotInfo> getDynamicSlotInfosFromSummary(String str) {
        return NLEPresetJNI.NPDynamicSlotUtil_getDynamicSlotInfosFromSummary__SWIG_1(str);
    }

    public static void updateDynamicSlotFollowShootParams(ArrayList<NPDynamicSlotInfo> arrayList, ArrayList<NPFollowShootParam> arrayList2) {
        NLEPresetJNI.NPDynamicSlotUtil_updateDynamicSlotFollowShootParams(arrayList, arrayList2);
    }

    public NPDynamicSlotUtil(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static ArrayList<NPDynamicSlotInfo> getDynamicSlotInfosFromSummary(String str, int i, boolean z) {
        return NLEPresetJNI.NPDynamicSlotUtil_getDynamicSlotInfosFromSummary__SWIG_2(str, i, z);
    }

    public static ArrayList<NPDynamicSlotInfo> getNPDynamicSlotInfoWithLiveInfo(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, String str) {
        return NLEPresetJNI.NPDynamicSlotUtil_getNPDynamicSlotInfoWithLiveInfo(NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, str);
    }

    public static ArrayList<NPDynamicSlotInfo> getNonRecommendDynamicSlotInfosFromSummary(String str, NPTemplateInfoContext nPTemplateInfoContext, NPSlotExtraType nPSlotExtraType) {
        return NLEPresetJNI.NPDynamicSlotUtil_getNonRecommendDynamicSlotInfosFromSummary(str, NPTemplateInfoContext.getCPtr(nPTemplateInfoContext), nPTemplateInfoContext, nPSlotExtraType.swigValue());
    }

    public static ArrayList<NPDynamicSlotInfo> getDynamicSlotInfosFromSummary(String str, String str2, NPApplyTarget nPApplyTarget) {
        return NLEPresetJNI.NPDynamicSlotUtil_getDynamicSlotInfosFromSummary__SWIG_0(str, str2, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget);
    }
}
