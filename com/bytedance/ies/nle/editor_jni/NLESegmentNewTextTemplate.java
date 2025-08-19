package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLESegmentNewTextTemplate extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<NLEResourceNode> LIZIZ() {
        return NLEEditorJniJNI.NLESegmentNewTextTemplate_getAllResourceNode(this.swigCPtr, this);
    }

    public final ArrayList<NLEStickerClip> LIZLLL() {
        return NLEEditorJniJNI.NLESegmentNewTextTemplate_getStickers(this.swigCPtr, this);
    }

    public final ArrayList<NLETextClip> LJ() {
        return NLEEditorJniJNI.NLESegmentNewTextTemplate_getTextClips(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResType getType() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLESegmentNewTextTemplate_getType(this.swigCPtr, this));
    }

    public NLESegmentNewTextTemplate() {
        this(NLEEditorJniJNI.new_NLESegmentNewTextTemplate(), true);
    }

    public final NLEResourceNode LIZJ() {
        long jNLESegmentNewTextTemplate_getEffectSDKFile = NLEEditorJniJNI.NLESegmentNewTextTemplate_getEffectSDKFile(this.swigCPtr, this);
        if (jNLESegmentNewTextTemplate_getEffectSDKFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentNewTextTemplate_getEffectSDKFile, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentNewTextTemplate_clone = NLEEditorJniJNI.NLESegmentNewTextTemplate_clone(this.swigCPtr, this);
        if (jNLESegmentNewTextTemplate_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentNewTextTemplate_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentNewTextTemplate(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentNewTextTemplate_getResource = NLEEditorJniJNI.NLESegmentNewTextTemplate_getResource(this.swigCPtr, this);
        if (jNLESegmentNewTextTemplate_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentNewTextTemplate_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentNewTextTemplate_setEffectSDKFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLESegmentNewTextTemplate LIZ(NLESegment nLESegment) {
        long jNLESegmentNewTextTemplate_dynamicCast = NLEEditorJniJNI.NLESegmentNewTextTemplate_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLESegmentNewTextTemplate_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentNewTextTemplate(jNLESegmentNewTextTemplate_dynamicCast, true);
    }

    public NLESegmentNewTextTemplate(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentNewTextTemplate_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
