package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPApplyTarget {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean enableLayoutMode() {
        return NLEPresetJNI.NPApplyTarget_enableLayoutMode(this.swigCPtr, this);
    }

    public String getAlign_mode() {
        return NLEPresetJNI.NPApplyTarget_align_mode_get(this.swigCPtr, this);
    }

    public boolean getEnableAIGCTask() {
        return NLEPresetJNI.NPApplyTarget_enableAIGCTask_get(this.swigCPtr, this);
    }

    public boolean getEnableCloneSlots() {
        return NLEPresetJNI.NPApplyTarget_enableCloneSlots_get(this.swigCPtr, this);
    }

    public boolean getEnableMattingSlotAdapt() {
        return NLEPresetJNI.NPApplyTarget_enableMattingSlotAdapt_get(this.swigCPtr, this);
    }

    public boolean getEnablePreMVPForAllImageTemplate() {
        return NLEPresetJNI.NPApplyTarget_enablePreMVPForAllImageTemplate_get(this.swigCPtr, this);
    }

    public boolean getEnablePreMVPForVideoTemplate() {
        return NLEPresetJNI.NPApplyTarget_enablePreMVPForVideoTemplate_get(this.swigCPtr, this);
    }

    public float getLayoutPosX() {
        return NLEPresetJNI.NPApplyTarget_layoutPosX_get(this.swigCPtr, this);
    }

    public float getLayoutPosY() {
        return NLEPresetJNI.NPApplyTarget_layoutPosY_get(this.swigCPtr, this);
    }

    public float getLayoutScale() {
        return NLEPresetJNI.NPApplyTarget_layoutScale_get(this.swigCPtr, this);
    }

    public boolean getLoopDecode() {
        return NLEPresetJNI.NPApplyTarget_loopDecode_get(this.swigCPtr, this);
    }

    public ArrayList<NPMaterial> getNpMaterials() {
        return NLEPresetJNI.NPApplyTarget_getNpMaterials(this.swigCPtr, this);
    }

    public ArrayList<TrackChangeInfo> getTrackChangeInfos() {
        return NLEPresetJNI.NPApplyTarget_getTrackChangeInfos(this.swigCPtr, this);
    }

    public boolean getUseTemplateCanvasRatio() {
        return NLEPresetJNI.NPApplyTarget_useTemplateCanvasRatio_get(this.swigCPtr, this);
    }

    public void resetNPFillMode() {
        NLEPresetJNI.NPApplyTarget_resetNPFillMode(this.swigCPtr, this);
    }

    public NPFILLMODE getNPFillMode() {
        return NPFILLMODE.swigToEnum(NLEPresetJNI.NPApplyTarget_getNPFillMode(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPApplyTarget(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEModel getDraft() {
        long jNPApplyTarget_draft_get = NLEPresetJNI.NPApplyTarget_draft_get(this.swigCPtr, this);
        if (jNPApplyTarget_draft_get == 0) {
            return null;
        }
        return new NLEModel(jNPApplyTarget_draft_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPApplyTarget nPApplyTarget) {
        if (nPApplyTarget == null) {
            return 0L;
        }
        return nPApplyTarget.swigCPtr;
    }

    public void setAlign_mode(String str) {
        NLEPresetJNI.NPApplyTarget_align_mode_set(this.swigCPtr, this, str);
    }

    public void setEnableAIGCTask(boolean z) {
        NLEPresetJNI.NPApplyTarget_enableAIGCTask_set(this.swigCPtr, this, z);
    }

    public void setEnableCloneSlots(boolean z) {
        NLEPresetJNI.NPApplyTarget_enableCloneSlots_set(this.swigCPtr, this, z);
    }

    public void setEnableMattingSlotAdapt(boolean z) {
        NLEPresetJNI.NPApplyTarget_enableMattingSlotAdapt_set(this.swigCPtr, this, z);
    }

    public void setEnablePreMVPForAllImageTemplate(boolean z) {
        NLEPresetJNI.NPApplyTarget_enablePreMVPForAllImageTemplate_set(this.swigCPtr, this, z);
    }

    public void setEnablePreMVPForVideoTemplate(boolean z) {
        NLEPresetJNI.NPApplyTarget_enablePreMVPForVideoTemplate_set(this.swigCPtr, this, z);
    }

    public void setLayoutPosX(float f) {
        NLEPresetJNI.NPApplyTarget_layoutPosX_set(this.swigCPtr, this, f);
    }

    public void setLayoutPosY(float f) {
        NLEPresetJNI.NPApplyTarget_layoutPosY_set(this.swigCPtr, this, f);
    }

    public void setLayoutScale(float f) {
        NLEPresetJNI.NPApplyTarget_layoutScale_set(this.swigCPtr, this, f);
    }

    public void setLoopDecode(boolean z) {
        NLEPresetJNI.NPApplyTarget_loopDecode_set(this.swigCPtr, this, z);
    }

    public void setNpMaterials(ArrayList<NPMaterial> arrayList) {
        NLEPresetJNI.NPApplyTarget_setNpMaterials(this.swigCPtr, this, arrayList);
    }

    public void setTrackChangeInfos(ArrayList<TrackChangeInfo> arrayList) {
        NLEPresetJNI.NPApplyTarget_setTrackChangeInfos(this.swigCPtr, this, arrayList);
    }

    public void setUseTemplateCanvasRatio(boolean z) {
        NLEPresetJNI.NPApplyTarget_useTemplateCanvasRatio_set(this.swigCPtr, this, z);
    }

    public NPApplyTarget(NLEModel nLEModel) {
        this(NLEPresetJNI.new_NPApplyTarget(NLEModel.LJJJJL(nLEModel), nLEModel), true);
    }

    public void setDraft(NLEModel nLEModel) {
        NLEPresetJNI.NPApplyTarget_draft_set(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel);
    }

    public void setNPFillMode(NPFILLMODE npfillmode) {
        NLEPresetJNI.NPApplyTarget_setNPFillMode(this.swigCPtr, this, npfillmode.swigValue());
    }

    public NPApplyTarget(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
