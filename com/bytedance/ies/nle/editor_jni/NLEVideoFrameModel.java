package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEVideoFrameModel extends NLETimeSpaceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<NLETrack> LJJJJ() {
        return NLEEditorJniJNI.NLEVideoFrameModel_getTracks(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEVideoFrameModel() {
        this(NLEEditorJniJNI.new_NLEVideoFrameModel(), true);
    }

    public final void LJJJJJL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("VideoFrameTime", 0L);
        } else {
            NLEEditorJniJNI.NLEVideoFrameModel_old_setVideoFrameTime(this.swigCPtr, this, 0L);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEVideoFrameModel_clone = NLEEditorJniJNI.NLEVideoFrameModel_clone(this.swigCPtr, this);
        if (jNLEVideoFrameModel_clone == 0) {
            return null;
        }
        return new NLENode(jNLEVideoFrameModel_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEVideoFrameModel(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJIL(NLEVideoFrameModel nLEVideoFrameModel) {
        return nLEVideoFrameModel.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJI(NLETrack nLETrack) {
        NLEEditorJniJNI.NLEVideoFrameModel_addTrack(this.swigCPtr, this, NLETrack.LJJJJZI(nLETrack), nLETrack);
    }

    public final void LJJJJI(NLETrack nLETrack) {
        NLEEditorJniJNI.NLEVideoFrameModel_removeTrack(this.swigCPtr, this, NLETrack.LJJJJZI(nLETrack), nLETrack);
    }

    public final void LJJJJJ(NLEStyCanvas nLEStyCanvas) {
        NLEEditorJniJNI.NLEVideoFrameModel_setCoverMaterial(this.swigCPtr, this, NLEStyCanvas.LJFF(nLEStyCanvas), nLEStyCanvas);
    }

    public final void LJJJJIZL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("CanvasRatio", 0.5625f);
        } else {
            NLEEditorJniJNI.NLEVideoFrameModel_old_setCanvasRatio(this.swigCPtr, this, 0.5625f);
        }
    }

    public NLEVideoFrameModel(long j, boolean z) {
        super(NLEEditorJniJNI.NLEVideoFrameModel_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
