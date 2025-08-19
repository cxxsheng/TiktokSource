package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEModel extends NLETimeSpaceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode
    public final long LJJIFFI() {
        return NLEEditorJniJNI.NLEModel_old_getStartTime(this.swigCPtr, this);
    }

    public final void LJJJIL() {
        NLEEditorJniJNI.NLEModel_clearTrack(this.swigCPtr, this);
    }

    public final ArrayList<NLEResourceNode> LJJJJJL() {
        return NLEEditorJniJNI.NLEModel_getAllResources(this.swigCPtr, this);
    }

    public final int LJJJJZI() {
        return NLEEditorJniJNI.NLEModel_getLayerMax(this.swigCPtr, this);
    }

    public final long LJJJLZIJ() {
        return NLEEditorJniJNI.NLEModel_getMaxTargetEnd__SWIG_1(this.swigCPtr, this);
    }

    public final ArrayList<NLETrack> LJJLIIIJ() {
        return NLEEditorJniJNI.NLEModel_getSortedTracks(this.swigCPtr, this);
    }

    public final ArrayList<NLETrack> LJJLIIIJL() {
        return NLEEditorJniJNI.NLEModel_getTracks(this.swigCPtr, this);
    }

    public final String LJJZ() {
        return NLEEditorJniJNI.NLEModel_toNLEJson(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void copyValueNotMappedToStage() {
        NLEEditorJniJNI.NLEModel_copyValueNotMappedToStage(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode
    public final long getDuration() {
        return NLEEditorJniJNI.NLEModel_getDuration(this.swigCPtr, this);
    }

    public NLEModel() {
        this(NLEEditorJniJNI.new_NLEModel(), true);
    }

    public final String LJJJJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("AlignMode");
        }
        return NLEEditorJniJNI.NLEModel_old_getAlignMode(this.swigCPtr, this);
    }

    public final float LJJJJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("CanvasRatio");
        }
        return NLEEditorJniJNI.NLEModel_old_getCanvasRatio(this.swigCPtr, this);
    }

    public final NLEVideoFrameModel LJJJJLL() {
        long jNLEModel_getCover = NLEEditorJniJNI.NLEModel_getCover(this.swigCPtr, this);
        if (jNLEModel_getCover == 0) {
            return null;
        }
        return new NLEVideoFrameModel(jNLEModel_getCover, true);
    }

    public final NLETrack LJJJJZ() {
        long jNLEModel_getFirstMainTrack = NLEEditorJniJNI.NLEModel_getFirstMainTrack(this.swigCPtr, this);
        if (jNLEModel_getFirstMainTrack == 0) {
            return null;
        }
        return new NLETrack(jNLEModel_getFirstMainTrack, true);
    }

    public final NLETrack LJJJLIIL() {
        long jNLEModel_getMainTrack__SWIG_0 = NLEEditorJniJNI.NLEModel_getMainTrack__SWIG_0(this.swigCPtr, this, true);
        if (jNLEModel_getMainTrack__SWIG_0 == 0) {
            return null;
        }
        return new NLETrack(jNLEModel_getMainTrack__SWIG_0, true);
    }

    public final NLETrack LJJJLL() {
        long jNLEModel_getMainTrack__SWIG_1 = NLEEditorJniJNI.NLEModel_getMainTrack__SWIG_1(this.swigCPtr, this);
        if (jNLEModel_getMainTrack__SWIG_1 == 0) {
            return null;
        }
        return new NLETrack(jNLEModel_getMainTrack__SWIG_1, true);
    }

    public final NLERenderSetting LJJLI() {
        long jNLEModel_getRenderSetting = NLEEditorJniJNI.NLEModel_getRenderSetting(this.swigCPtr, this);
        if (jNLEModel_getRenderSetting == 0) {
            return null;
        }
        return new NLERenderSetting(jNLEModel_getRenderSetting, true);
    }

    public final long LJJLIIIJILLIZJL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("ThousandFps");
        }
        return NLEEditorJniJNI.NLEModel_old_getThousandFps(this.swigCPtr, this);
    }

    public final boolean LJJLIIIJLJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("CanvasRatio");
        }
        return NLEEditorJniJNI.NLEModel_old_hasCanvasRatio(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLEModel_clone = NLEEditorJniJNI.NLEModel_clone(this.swigCPtr, this);
        if (jNLEModel_clone == 0) {
            return null;
        }
        return new NLENode(jNLEModel_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEModel(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLETrackDurationType LJJLIIIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLETrackDurationType.swigToEnum(getEnumProperty("SequenceDurationType"));
        }
        return NLETrackDurationType.swigToEnum(NLEEditorJniJNI.NLEModel_old_getSequenceDurationType(this.swigCPtr, this));
    }

    public static long LJJJJL(NLEModel nLEModel) {
        if (nLEModel == null) {
            return 0L;
        }
        return nLEModel.swigCPtr;
    }

    public final long LJJJZ(ArrayList<NLETrackType> arrayList) {
        return NLEEditorJniJNI.NLEModel_getMaxTargetEnd__SWIG_0(this.swigCPtr, this, arrayList);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJI(NLETrack nLETrack) {
        NLEEditorJniJNI.NLEModel_addTrack(this.swigCPtr, this, NLETrack.LJJJJZI(nLETrack), nLETrack);
    }

    public final void LJJLIIIJLLLLLLLZ(NLETrack nLETrack) {
        NLEEditorJniJNI.NLEModel_removeTrack(this.swigCPtr, this, NLETrack.LJJJJZI(nLETrack), nLETrack);
    }

    public final void LJJLIL(NLEVideoFrameModel nLEVideoFrameModel) {
        NLEEditorJniJNI.NLEModel_setCover(this.swigCPtr, this, NLEVideoFrameModel.LJJJIL(nLEVideoFrameModel), nLEVideoFrameModel);
    }

    public final void LJJLJ(NLERenderSetting nLERenderSetting) {
        NLEEditorJniJNI.NLEModel_setRenderSetting(this.swigCPtr, this, NLERenderSetting.LIZ(nLERenderSetting), nLERenderSetting);
    }

    public static NLEModel LJJJJ(NLENode nLENode) {
        long jNLEModel_dynamicCast = NLEEditorJniJNI.NLEModel_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLEModel_dynamicCast == 0) {
            return null;
        }
        return new NLEModel(jNLEModel_dynamicCast, true);
    }

    public static NLEModel LJJJJIZL(String str) {
        long jNLEModel_fromNLEJson = NLEEditorJniJNI.NLEModel_fromNLEJson(str);
        if (jNLEModel_fromNLEJson == 0) {
            return null;
        }
        return new NLEModel(jNLEModel_fromNLEJson, true);
    }

    public final NLEMatrix LJJL(NLETimeSpaceNode nLETimeSpaceNode) {
        long jNLEModel_getRawNLEMatrix = NLEEditorJniJNI.NLEModel_getRawNLEMatrix(this.swigCPtr, this, NLETimeSpaceNode.LIZ(nLETimeSpaceNode), nLETimeSpaceNode);
        if (jNLEModel_getRawNLEMatrix == 0) {
            return null;
        }
        return new NLEMatrix(jNLEModel_getRawNLEMatrix, true);
    }

    public final NLETrack LJJLIIIJJI(NLETrackSlot nLETrackSlot) {
        long jNLEModel_getTrackBySlot = NLEEditorJniJNI.NLEModel_getTrackBySlot(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
        if (jNLEModel_getTrackBySlot == 0) {
            return null;
        }
        return new NLETrack(jNLEModel_getTrackBySlot, true);
    }

    public final NLETrack LJJLIIIJJIZ(String str) {
        long jNLEModel_getTrackByUUID = NLEEditorJniJNI.NLEModel_getTrackByUUID(this.swigCPtr, this, str);
        if (jNLEModel_getTrackByUUID == 0) {
            return null;
        }
        return new NLETrack(jNLEModel_getTrackByUUID, true);
    }

    public final void LJJLIIJ(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("CanvasRatio", f);
        } else {
            NLEEditorJniJNI.NLEModel_old_setCanvasRatio(this.swigCPtr, this, f);
        }
    }

    public final void LJJLL(NLETrackDurationType nLETrackDurationType) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("SequenceDurationType", nLETrackDurationType.swigValue());
        } else {
            NLEEditorJniJNI.NLEModel_old_setSequenceDurationType(this.swigCPtr, this, nLETrackDurationType.swigValue());
        }
    }

    public final void LJJLJLI(ArrayList arrayList, boolean z) {
        NLEEditorJniJNI.NLEModel_setRewind(this.swigCPtr, this, z, arrayList);
    }

    public NLEModel(long j, boolean z) {
        super(NLEEditorJniJNI.NLEModel_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }

    public final NLETrack LJJJJI(String str, String str2) {
        long jNLEModel_findTrackByExtra = NLEEditorJniJNI.NLEModel_findTrackByExtra(this.swigCPtr, this, str, str2);
        if (jNLEModel_findTrackByExtra == 0) {
            return null;
        }
        return new NLETrack(jNLEModel_findTrackByExtra, true);
    }
}
