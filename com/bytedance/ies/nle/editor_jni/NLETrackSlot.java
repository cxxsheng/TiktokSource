package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLETrackSlot extends NLETimeSpaceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final void LJJJJIZL() {
        NLEEditorJniJNI.NLETrackSlot_clearFilter(this.swigCPtr, this);
    }

    public final void LJJJJJ() {
        NLEEditorJniJNI.NLETrackSlot_clearPreprocessRes(this.swigCPtr, this);
    }

    public final void LJJJJJL() {
        NLEEditorJniJNI.NLETrackSlot_clearVideoAnim(this.swigCPtr, this);
    }

    public final ArrayList<NLEChromaChannel> LJJJLIIL() {
        return NLEEditorJniJNI.NLETrackSlot_getChromaChannels(this.swigCPtr, this);
    }

    public final ArrayList<NLEFilter> LJJJLZIJ() {
        return NLEEditorJniJNI.NLETrackSlot_getFilters(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJJL() {
        return NLEEditorJniJNI.NLETrackSlot_getKeyframes(this.swigCPtr, this);
    }

    public final ArrayList<NLEMask> LJJLIIIJJI() {
        return NLEEditorJniJNI.NLETrackSlot_getMasks(this.swigCPtr, this);
    }

    public final ArrayList<NLEPreprocessResource> LJJLIIIJLJLI() {
        return NLEEditorJniJNI.NLETrackSlot_getPreprocessRess(this.swigCPtr, this);
    }

    public final ArrayList<NLERefactoredComposerFilter> LJJLIIIJLLLLLLLZ() {
        return NLEEditorJniJNI.NLETrackSlot_getRefactoredComposerFilters(this.swigCPtr, this);
    }

    public final ArrayList<NLEVideoAnimation> LJJLIL() {
        return NLEEditorJniJNI.NLETrackSlot_getVideoAnims(this.swigCPtr, this);
    }

    public final ArrayList<NLEVideoEffect> LJJLJ() {
        return NLEEditorJniJNI.NLETrackSlot_getVideoEffects(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLETrackSlot() {
        this(NLEEditorJniJNI.new_NLETrackSlot(), true);
    }

    public final NLEAIMatting LJJJJLI() {
        long jNLETrackSlot_getAIMatting = NLEEditorJniJNI.NLETrackSlot_getAIMatting(this.swigCPtr, this);
        if (jNLETrackSlot_getAIMatting == 0) {
            return null;
        }
        return new NLEAIMatting(jNLETrackSlot_getAIMatting, true);
    }

    public final NLEFilter LJJJJLL() {
        long jNLETrackSlot_getAudioFilter = NLEEditorJniJNI.NLETrackSlot_getAudioFilter(this.swigCPtr, this);
        if (jNLETrackSlot_getAudioFilter == 0) {
            return null;
        }
        return new NLEFilter(jNLETrackSlot_getAudioFilter, true);
    }

    public final NLEAutoFillFrame LJJJJZ() {
        long jNLETrackSlot_getAutoFillFrame = NLEEditorJniJNI.NLETrackSlot_getAutoFillFrame(this.swigCPtr, this);
        if (jNLETrackSlot_getAutoFillFrame == 0) {
            return null;
        }
        return new NLEAutoFillFrame(jNLETrackSlot_getAutoFillFrame, true);
    }

    public final NLESegmentTransition LJJJLL() {
        long jNLETrackSlot_getEndTransition = NLEEditorJniJNI.NLETrackSlot_getEndTransition(this.swigCPtr, this);
        if (jNLETrackSlot_getEndTransition == 0) {
            return null;
        }
        return new NLESegmentTransition(jNLETrackSlot_getEndTransition, true);
    }

    public final long LJJJZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Height");
        }
        return NLEEditorJniJNI.NLETrackSlot_old_getHeight(this.swigCPtr, this);
    }

    public final ArrayList<String> LJJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyVecStr("KeyframesUUIDList");
        }
        return NLEEditorJniJNI.NLETrackSlot_old_getKeyframesUUIDList(this.swigCPtr, this);
    }

    public final String LJJLIIIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("LivePhotoID");
        }
        return NLEEditorJniJNI.NLETrackSlot_old_getLivePhotoID(this.swigCPtr, this);
    }

    public final NLESegment LJJLIIIJILLIZJL() {
        long jNLETrackSlot_getMainSegment = NLEEditorJniJNI.NLETrackSlot_getMainSegment(this.swigCPtr, this);
        if (jNLETrackSlot_getMainSegment == 0) {
            return null;
        }
        return new NLESegment(jNLETrackSlot_getMainSegment, true);
    }

    public final NLEResourceNode LJJLIIIJJIZ() {
        long jNLETrackSlot_getPinAlgorithmFile = NLEEditorJniJNI.NLETrackSlot_getPinAlgorithmFile(this.swigCPtr, this);
        if (jNLETrackSlot_getPinAlgorithmFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLETrackSlot_getPinAlgorithmFile, true);
    }

    public final NLEPreMvp LJJLIIIJL() {
        long jNLETrackSlot_getPreMvp = NLEEditorJniJNI.NLETrackSlot_getPreMvp(this.swigCPtr, this);
        if (jNLETrackSlot_getPreMvp == 0) {
            return null;
        }
        return new NLEPreMvp(jNLETrackSlot_getPreMvp, true);
    }

    public final String LJJLIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ReproductionID");
        }
        return NLEEditorJniJNI.NLETrackSlot_old_getReproductionID(this.swigCPtr, this);
    }

    public final long LJJLJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Width");
        }
        return NLEEditorJniJNI.NLETrackSlot_old_getWidth(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETrackSlot_clone = NLEEditorJniJNI.NLETrackSlot_clone(this.swigCPtr, this);
        if (jNLETrackSlot_clone == 0) {
            return null;
        }
        return new NLENode(jNLETrackSlot_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLETrackSlot(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLELivePhotoType LJJLIIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLELivePhotoType.swigToEnum(getEnumProperty("LivePhotoType"));
        }
        return NLELivePhotoType.swigToEnum(NLEEditorJniJNI.NLETrackSlot_old_getLivePhotoType(this.swigCPtr, this));
    }

    public static long LJJJJZI(NLETrackSlot nLETrackSlot) {
        if (nLETrackSlot == null) {
            return 0L;
        }
        return nLETrackSlot.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void checkFeatureList(String str) {
        NLEEditorJniJNI.NLETrackSlot_checkFeatureList(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJI(NLEFilter nLEFilter) {
        NLEEditorJniJNI.NLETrackSlot_addFilter(this.swigCPtr, this, NLEFilter.LJJJIL(null), null);
    }

    public final void LJJJIL(NLEPreprocessResource nLEPreprocessResource) {
        NLEEditorJniJNI.NLETrackSlot_addPreprocessRes(this.swigCPtr, this, NLEPreprocessResource.LIZ(nLEPreprocessResource), nLEPreprocessResource);
    }

    public final void LJJJJ(NLERefactoredComposerFilter nLERefactoredComposerFilter) {
        NLEEditorJniJNI.NLETrackSlot_addRefactoredComposerFilter(this.swigCPtr, this, NLERefactoredComposerFilter.LJJJIL(nLERefactoredComposerFilter), nLERefactoredComposerFilter);
    }

    public final void LJJJJI(NLEVideoAnimation nLEVideoAnimation) {
        NLEEditorJniJNI.NLETrackSlot_addVideoAnim(this.swigCPtr, this, NLEVideoAnimation.LJJJI(nLEVideoAnimation), nLEVideoAnimation);
    }

    public final void LJJLL(NLERefactoredComposerFilter nLERefactoredComposerFilter) {
        NLEEditorJniJNI.NLETrackSlot_removeRefactoredComposerFilter(this.swigCPtr, this, NLERefactoredComposerFilter.LJJJIL(nLERefactoredComposerFilter), nLERefactoredComposerFilter);
    }

    public final void LJJZ(NLEAIMatting nLEAIMatting) {
        NLEEditorJniJNI.NLETrackSlot_setAIMatting(this.swigCPtr, this, NLEAIMatting.LJJJI(nLEAIMatting), nLEAIMatting);
    }

    public final void LJJZZI(NLEAutoFillFrame nLEAutoFillFrame) {
        NLEEditorJniJNI.NLETrackSlot_setAutoFillFrame(this.swigCPtr, this, NLEAutoFillFrame.LJJJI(nLEAutoFillFrame), nLEAutoFillFrame);
    }

    public final void LJJZZIII(NLESegmentTransition nLESegmentTransition) {
        NLEEditorJniJNI.NLETrackSlot_setEndTransition(this.swigCPtr, this, NLESegmentTransition.LIZ(nLESegmentTransition), nLESegmentTransition);
    }

    public final void LJLIIL(NLESegment nLESegment) {
        NLEEditorJniJNI.NLETrackSlot_setMainSegment(this.swigCPtr, this, NLESegment.getCPtr(nLESegment), nLESegment);
    }

    public final void LJLIL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLETrackSlot_setPinAlgorithmFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLETrackSlot LJJJJL(NLENode nLENode) {
        long jNLETrackSlot_dynamicCast = NLEEditorJniJNI.NLETrackSlot_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLETrackSlot_dynamicCast == 0) {
            return null;
        }
        return new NLETrackSlot(jNLETrackSlot_dynamicCast, true);
    }

    public final void LJL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Height", j);
        } else {
            NLEEditorJniJNI.NLETrackSlot_old_setHeight(this.swigCPtr, this, j);
        }
    }

    public final void LJLI(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("LivePhotoID", str);
        } else {
            NLEEditorJniJNI.NLETrackSlot_old_setLivePhotoID(this.swigCPtr, this, str);
        }
    }

    public final void LJLILLLLZI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Width", j);
        } else {
            NLEEditorJniJNI.NLETrackSlot_old_setWidth(this.swigCPtr, this, j);
        }
    }

    public final void LJLIIIL(NLELivePhotoType nLELivePhotoType) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("LivePhotoType", nLELivePhotoType.swigValue());
        } else {
            NLEEditorJniJNI.NLETrackSlot_old_setLivePhotoType(this.swigCPtr, this, nLELivePhotoType.swigValue());
        }
    }

    public NLETrackSlot(long j, boolean z) {
        super(NLEEditorJniJNI.NLETrackSlot_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
