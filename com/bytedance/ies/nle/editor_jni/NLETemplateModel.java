package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLETemplateModel extends NLEModel {
    public transient boolean LIZJ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEModel, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<String> LJLI() {
        return NLETemplateJNI.NLETemplateModel_getFeatures(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJLIIIL() {
        return NLETemplateJNI.NLETemplateModel_getMutableAssetItems(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJLIIL() {
        return NLETemplateJNI.NLETemplateModel_getMutableTextItems(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEModel, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public final NLESize LJLIL() {
        return new NLESize(NLETemplateJNI.NLETemplateModel_getTemplateCanvasSize(this.swigCPtr, this), true);
    }

    public NLETemplateModel() {
        this(NLETemplateJNI.new_NLETemplateModel(), true);
    }

    public final TemplateInfo LJLILLLLZI() {
        long jNLETemplateModel_getTemplateInfo = NLETemplateJNI.NLETemplateModel_getTemplateInfo(this.swigCPtr, this);
        if (jNLETemplateModel_getTemplateInfo == 0) {
            return null;
        }
        return new TemplateInfo(jNLETemplateModel_getTemplateInfo, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEModel, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETemplateModel_clone = NLETemplateJNI.NLETemplateModel_clone(this.swigCPtr, this);
        if (jNLETemplateModel_clone == 0) {
            return null;
        }
        return new NLENode(jNLETemplateModel_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEModel, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZJ) {
                this.LIZJ = false;
                NLETemplateJNI.delete_NLETemplateModel(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJL(NLETemplateModel nLETemplateModel) {
        if (nLETemplateModel == null) {
            return 0L;
        }
        return nLETemplateModel.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEModel, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZJ = z;
        super.swigSetCMemOwn(z);
    }

    public final ArrayList<NLETextTemplateClip> LJJZZIII(NLETrackSlot nLETrackSlot) {
        return NLETemplateJNI.NLETemplateModel_getAllMutableTextClipsFromSlot(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public static NLETemplateModel LJJZZI(NLENode nLENode) {
        long jNLETemplateModel_dynamicCast = NLETemplateJNI.NLETemplateModel_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLETemplateModel_dynamicCast == 0) {
            return null;
        }
        return new NLETemplateModel(jNLETemplateModel_dynamicCast, true);
    }

    public NLETemplateModel(long j, boolean z) {
        super(NLETemplateJNI.NLETemplateModel_SWIGSmartPtrUpcast(j), true);
        this.LIZJ = z;
        this.swigCPtr = j;
    }
}
