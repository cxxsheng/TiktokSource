package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLESegmentTextTemplate extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<NLEResourceNode> LJ() {
        return NLEEditorJniJNI.NLESegmentTextTemplate_getFonts(this.swigCPtr, this);
    }

    public final ArrayList<NLETextTemplateClip> LJFF() {
        return NLEEditorJniJNI.NLESegmentTextTemplate_getTextClips(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResType getType() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLESegmentTextTemplate_getType(this.swigCPtr, this));
    }

    public NLESegmentTextTemplate() {
        this(NLEEditorJniJNI.new_NLESegmentTextTemplate(), true);
    }

    public final NLEResourceNode LIZLLL() {
        long jNLESegmentTextTemplate_getEffectSDKFile = NLEEditorJniJNI.NLESegmentTextTemplate_getEffectSDKFile(this.swigCPtr, this);
        if (jNLESegmentTextTemplate_getEffectSDKFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentTextTemplate_getEffectSDKFile, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentTextTemplate_clone = NLEEditorJniJNI.NLESegmentTextTemplate_clone(this.swigCPtr, this);
        if (jNLESegmentTextTemplate_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentTextTemplate_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentTextTemplate(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentTextTemplate_getResource = NLEEditorJniJNI.NLESegmentTextTemplate_getResource(this.swigCPtr, this);
        if (jNLESegmentTextTemplate_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentTextTemplate_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentTextTemplate_addFont(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LIZIZ(NLETextTemplateClip nLETextTemplateClip) {
        NLEEditorJniJNI.NLESegmentTextTemplate_addTextClip(this.swigCPtr, this, NLETextTemplateClip.LIZ(nLETextTemplateClip), nLETextTemplateClip);
    }

    public final void LJI(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentTextTemplate_setEffectSDKFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLESegmentTextTemplate LIZJ(NLENode nLENode) {
        long jNLESegmentTextTemplate_dynamicCast = NLEEditorJniJNI.NLESegmentTextTemplate_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentTextTemplate_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentTextTemplate(jNLESegmentTextTemplate_dynamicCast, true);
    }

    public final void LJII(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("NewEffectProtocol", z);
        } else {
            NLEEditorJniJNI.NLESegmentTextTemplate_old_setNewEffectProtocol(this.swigCPtr, this, z);
        }
    }

    public NLESegmentTextTemplate(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentTextTemplate_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
