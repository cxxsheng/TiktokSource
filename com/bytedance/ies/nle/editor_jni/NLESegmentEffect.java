package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLESegmentEffect extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final void LIZJ() {
        NLEEditorJniJNI.NLESegmentEffect_clearRenderCache(this.swigCPtr, this);
    }

    public final ArrayList<NLEStringFloatPair> LJ() {
        return NLEEditorJniJNI.NLESegmentEffect_getAdjustParamss(this.swigCPtr, this);
    }

    public final int LJFF() {
        return NLEEditorJniJNI.NLESegmentEffect_getApplyTargetType(this.swigCPtr, this);
    }

    public final String LJII() {
        return NLEEditorJniJNI.NLESegmentEffect_getEffectName(this.swigCPtr, this);
    }

    public final String LJIIIZ() {
        return NLEEditorJniJNI.NLESegmentEffect_getEffectTag(this.swigCPtr, this);
    }

    public final boolean LJIIJ() {
        return NLEEditorJniJNI.NLESegmentEffect_getNewEffectProtocol(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentEffect() {
        this(NLEEditorJniJNI.new_NLESegmentEffect(), true);
    }

    public final NLEResourceNode LJI() {
        long jNLESegmentEffect_getDraftScene = NLEEditorJniJNI.NLESegmentEffect_getDraftScene(this.swigCPtr, this);
        if (jNLESegmentEffect_getDraftScene == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentEffect_getDraftScene, true);
    }

    public final NLEResourceNode LJIIIIZZ() {
        long jNLESegmentEffect_getEffectSDKEffect = NLEEditorJniJNI.NLESegmentEffect_getEffectSDKEffect(this.swigCPtr, this);
        if (jNLESegmentEffect_getEffectSDKEffect == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentEffect_getEffectSDKEffect, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentEffect_clone = NLEEditorJniJNI.NLESegmentEffect_clone(this.swigCPtr, this);
        if (jNLESegmentEffect_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentEffect_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentEffect(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentEffect_getResource = NLEEditorJniJNI.NLESegmentEffect_getResource(this.swigCPtr, this);
        if (jNLESegmentEffect_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentEffect_getResource, true);
    }

    public final void LJIIJJI(int i) {
        NLEEditorJniJNI.NLESegmentEffect_setApplyTargetType(this.swigCPtr, this, i);
    }

    public final void LJIIL(String str) {
        NLEEditorJniJNI.NLESegmentEffect_setCachePath(this.swigCPtr, this, str);
    }

    public final void LJIILJJIL(String str) {
        NLEEditorJniJNI.NLESegmentEffect_setEffectName(this.swigCPtr, this, str);
    }

    public final void LJIILLIIL(String str) {
        NLEEditorJniJNI.NLESegmentEffect_setEffectTag(this.swigCPtr, this, str);
    }

    public final void LJIIZILJ(long j) {
        NLEEditorJniJNI.NLESegmentEffect_setFixedTime(this.swigCPtr, this, j);
    }

    public final void LJIJ(boolean z) {
        NLEEditorJniJNI.NLESegmentEffect_setNeedReload(this.swigCPtr, this, z);
    }

    public final void LJIJI(boolean z) {
        NLEEditorJniJNI.NLESegmentEffect_setNewEffectProtocol(this.swigCPtr, this, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLEStringFloatPair nLEStringFloatPair) {
        NLEEditorJniJNI.NLESegmentEffect_addAdjustParams(this.swigCPtr, this, NLEStringFloatPair.LIZIZ(nLEStringFloatPair), nLEStringFloatPair);
    }

    public final void LIZIZ(NLEStringStringPair nLEStringStringPair) {
        NLEEditorJniJNI.NLESegmentEffect_addRenderCache(this.swigCPtr, this, NLEStringStringPair.LIZ(nLEStringStringPair), nLEStringStringPair);
    }

    public final void LJIILIIL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentEffect_setDraftScene(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJIILL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentEffect_setEffectSDKEffect(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJIJJ(NLENewEffectSegmentType nLENewEffectSegmentType) {
        NLEEditorJniJNI.NLESegmentEffect_setSegmentType(this.swigCPtr, this, nLENewEffectSegmentType.swigValue());
    }

    public static NLESegmentEffect LIZLLL(NLENode nLENode) {
        long jNLESegmentEffect_dynamicCast = NLEEditorJniJNI.NLESegmentEffect_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentEffect_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentEffect(jNLESegmentEffect_dynamicCast, true);
    }

    public NLESegmentEffect(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentEffect_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
