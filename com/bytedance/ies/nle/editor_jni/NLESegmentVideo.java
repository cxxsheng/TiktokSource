package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentVideo extends NLESegmentAudio {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentAudio, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentAudio, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public float old_getAlpha() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getAlpha(this.swigCPtr, this);
    }

    public int old_getClipViewIndex() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getClipViewIndex(this.swigCPtr, this);
    }

    public boolean old_getEnableAudio() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getEnableAudio(this.swigCPtr, this);
    }

    public boolean old_getIsWithEffect() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getIsWithEffect(this.swigCPtr, this);
    }

    public boolean old_getLoopDecode() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getLoopDecode(this.swigCPtr, this);
    }

    public int old_getQualityScoreType() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getQualityScoreType(this.swigCPtr, this);
    }

    public String old_getScoreSequenceId() {
        return NLEEditorJniJNI.NLESegmentVideo_old_getScoreSequenceId(this.swigCPtr, this);
    }

    public boolean old_hasAlpha() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasAlpha(this.swigCPtr, this);
    }

    public boolean old_hasClipViewIndex() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasClipViewIndex(this.swigCPtr, this);
    }

    public boolean old_hasEnableAudio() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasEnableAudio(this.swigCPtr, this);
    }

    public boolean old_hasIsWithEffect() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasIsWithEffect(this.swigCPtr, this);
    }

    public boolean old_hasLoopDecode() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasLoopDecode(this.swigCPtr, this);
    }

    public boolean old_hasQualityScoreType() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasQualityScoreType(this.swigCPtr, this);
    }

    public boolean old_hasScoreSequenceId() {
        return NLEEditorJniJNI.NLESegmentVideo_old_hasScoreSequenceId(this.swigCPtr, this);
    }

    public NLESegmentVideo() {
        this(NLEEditorJniJNI.new_NLESegmentVideo(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentAudio, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegmentVideo_clone = NLEEditorJniJNI.NLESegmentVideo_clone(this.swigCPtr, this);
        if (jNLESegmentVideo_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentVideo_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentAudio, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEEditorJniJNI.delete_NLESegmentVideo(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public float getAlpha() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Alpha");
        }
        return old_getAlpha();
    }

    public NLEResourceNode getBlendFile() {
        long jNLESegmentVideo_getBlendFile = NLEEditorJniJNI.NLESegmentVideo_getBlendFile(this.swigCPtr, this);
        if (jNLESegmentVideo_getBlendFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentVideo_getBlendFile, true);
    }

    public NLEStyCanvas getCanvasStyle() {
        long jNLESegmentVideo_getCanvasStyle = NLEEditorJniJNI.NLESegmentVideo_getCanvasStyle(this.swigCPtr, this);
        if (jNLESegmentVideo_getCanvasStyle == 0) {
            return null;
        }
        return new NLEStyCanvas(jNLESegmentVideo_getCanvasStyle, true);
    }

    public NLEStyClip getClip() {
        long jNLESegmentVideo_getClip = NLEEditorJniJNI.NLESegmentVideo_getClip(this.swigCPtr, this);
        if (jNLESegmentVideo_getClip == 0) {
            return null;
        }
        return new NLEStyClip(jNLESegmentVideo_getClip, true);
    }

    public int getClipViewIndex() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("ClipViewIndex");
        }
        return old_getClipViewIndex();
    }

    public NLEStyCrop getCrop() {
        long jNLESegmentVideo_getCrop = NLEEditorJniJNI.NLESegmentVideo_getCrop(this.swigCPtr, this);
        if (jNLESegmentVideo_getCrop == 0) {
            return null;
        }
        return new NLEStyCrop(jNLESegmentVideo_getCrop, true);
    }

    public boolean getEnableAudio() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("EnableAudio");
        }
        return old_getEnableAudio();
    }

    public boolean getIsWithEffect() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("IsWithEffect");
        }
        return old_getIsWithEffect();
    }

    public boolean getLoopDecode() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("LoopDecode");
        }
        return old_getLoopDecode();
    }

    public int getQualityScoreType() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("QualityScoreType");
        }
        return old_getQualityScoreType();
    }

    public String getScoreSequenceId() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ScoreSequenceId");
        }
        return old_getScoreSequenceId();
    }

    public boolean hasAlpha() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Alpha");
        }
        return old_hasAlpha();
    }

    public boolean hasClipViewIndex() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("ClipViewIndex");
        }
        return old_hasClipViewIndex();
    }

    public boolean hasEnableAudio() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("EnableAudio");
        }
        return old_hasEnableAudio();
    }

    public boolean hasIsWithEffect() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("IsWithEffect");
        }
        return old_hasIsWithEffect();
    }

    public boolean hasLoopDecode() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("LoopDecode");
        }
        return old_hasLoopDecode();
    }

    public boolean hasQualityScoreType() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("QualityScoreType");
        }
        return old_hasQualityScoreType();
    }

    public boolean hasScoreSequenceId() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("ScoreSequenceId");
        }
        return old_hasScoreSequenceId();
    }

    public static long getCPtr(NLESegmentVideo nLESegmentVideo) {
        if (nLESegmentVideo == null) {
            return 0L;
        }
        return nLESegmentVideo.swigCPtr;
    }

    public void old_setAlpha(float f) {
        NLEEditorJniJNI.NLESegmentVideo_old_setAlpha(this.swigCPtr, this, f);
    }

    public void old_setClipViewIndex(int i) {
        NLEEditorJniJNI.NLESegmentVideo_old_setClipViewIndex(this.swigCPtr, this, i);
    }

    public void old_setEnableAudio(boolean z) {
        NLEEditorJniJNI.NLESegmentVideo_old_setEnableAudio(this.swigCPtr, this, z);
    }

    public void old_setIsWithEffect(boolean z) {
        NLEEditorJniJNI.NLESegmentVideo_old_setIsWithEffect(this.swigCPtr, this, z);
    }

    public void old_setLoopDecode(boolean z) {
        NLEEditorJniJNI.NLESegmentVideo_old_setLoopDecode(this.swigCPtr, this, z);
    }

    public void old_setQualityScoreType(int i) {
        NLEEditorJniJNI.NLESegmentVideo_old_setQualityScoreType(this.swigCPtr, this, i);
    }

    public void old_setScoreSequenceId(String str) {
        NLEEditorJniJNI.NLESegmentVideo_old_setScoreSequenceId(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentAudio, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setBlendFile(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentVideo_setBlendFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public void setCanvasStyle(NLEStyCanvas nLEStyCanvas) {
        NLEEditorJniJNI.NLESegmentVideo_setCanvasStyle(this.swigCPtr, this, NLEStyCanvas.LJFF(nLEStyCanvas), nLEStyCanvas);
    }

    public void setClip(NLEStyClip nLEStyClip) {
        NLEEditorJniJNI.NLESegmentVideo_setClip(this.swigCPtr, this, NLEStyClip.LIZ(nLEStyClip), nLEStyClip);
    }

    public void setCrop(NLEStyCrop nLEStyCrop) {
        NLEEditorJniJNI.NLESegmentVideo_setCrop(this.swigCPtr, this, NLEStyCrop.LIZ(nLEStyCrop), nLEStyCrop);
    }

    public static NLESegmentVideo dynamicCast(NLENode nLENode) {
        long jNLESegmentVideo_dynamicCast = NLEEditorJniJNI.NLESegmentVideo_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentVideo_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentVideo(jNLESegmentVideo_dynamicCast, true);
    }

    public void setAlpha(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Alpha", f);
        } else {
            old_setAlpha(f);
        }
    }

    public void setClipViewIndex(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("ClipViewIndex", i);
        } else {
            old_setClipViewIndex(i);
        }
    }

    public void setEnableAudio(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("EnableAudio", z);
        } else {
            old_setEnableAudio(z);
        }
    }

    public void setIsWithEffect(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("IsWithEffect", z);
        } else {
            old_setIsWithEffect(z);
        }
    }

    public void setLoopDecode(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("LoopDecode", z);
        } else {
            old_setLoopDecode(z);
        }
    }

    public void setQualityScoreType(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("QualityScoreType", i);
        } else {
            old_setQualityScoreType(i);
        }
    }

    public void setScoreSequenceId(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ScoreSequenceId", str);
        } else {
            old_setScoreSequenceId(str);
        }
    }

    public NLESegmentVideo(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentVideo_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
