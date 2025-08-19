package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentTextSticker extends NLESegmentSticker {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final String LJIILL() {
        return NLEEditorJniJNI.NLESegmentTextSticker_toEffectJson(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResType getType() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLESegmentTextSticker_getType(this.swigCPtr, this));
    }

    public NLESegmentTextSticker() {
        this(NLEEditorJniJNI.new_NLESegmentTextSticker__SWIG_0(), true);
    }

    public final String LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("Content");
        }
        return NLEEditorJniJNI.NLESegmentTextSticker_old_getContent(this.swigCPtr, this);
    }

    public final NLEStyText LJIIJJI() {
        long jNLESegmentTextSticker_getStyle = NLEEditorJniJNI.NLESegmentTextSticker_getStyle(this.swigCPtr, this);
        if (jNLESegmentTextSticker_getStyle == 0) {
            return null;
        }
        return new NLEStyText(jNLESegmentTextSticker_getStyle, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentTextSticker_clone = NLEEditorJniJNI.NLESegmentTextSticker_clone(this.swigCPtr, this);
        if (jNLESegmentTextSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentTextSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentTextSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final void LJIILIIL(String str) {
        NLEEditorJniJNI.NLESegmentTextSticker_setEffectSDKJsonString(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIILJJIL(NLEStyText nLEStyText) {
        NLEEditorJniJNI.NLESegmentTextSticker_setStyle(this.swigCPtr, this, NLEStyText.LJIIIIZZ(nLEStyText), nLEStyText);
    }

    public static NLESegmentTextSticker LJIIIZ(NLENode nLENode) {
        long jNLESegmentTextSticker_dynamicCast = NLEEditorJniJNI.NLESegmentTextSticker_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentTextSticker_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentTextSticker(jNLESegmentTextSticker_dynamicCast, true);
    }

    public final void LJIIL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("Content", str);
        } else {
            NLEEditorJniJNI.NLESegmentTextSticker_old_setContent(this.swigCPtr, this, str);
        }
    }

    public NLESegmentTextSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentTextSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
