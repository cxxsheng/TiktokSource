package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentSubtitleSticker extends NLESegmentSticker {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentSubtitleSticker() {
        this(NLEEditorJniJNI.new_NLESegmentSubtitleSticker(), true);
    }

    public final String LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ConnectedAudioSlotUUID");
        }
        return NLEEditorJniJNI.NLESegmentSubtitleSticker_old_getConnectedAudioSlotUUID(this.swigCPtr, this);
    }

    public final NLEResourceNode LJIIJJI() {
        long jNLESegmentSubtitleSticker_getEffectSDKFile = NLEEditorJniJNI.NLESegmentSubtitleSticker_getEffectSDKFile(this.swigCPtr, this);
        if (jNLESegmentSubtitleSticker_getEffectSDKFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentSubtitleSticker_getEffectSDKFile, true);
    }

    public final NLEResourceNode LJIIL() {
        long jNLESegmentSubtitleSticker_getSRTFile = NLEEditorJniJNI.NLESegmentSubtitleSticker_getSRTFile(this.swigCPtr, this);
        if (jNLESegmentSubtitleSticker_getSRTFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentSubtitleSticker_getSRTFile, true);
    }

    public final NLEStyText LJIILIIL() {
        long jNLESegmentSubtitleSticker_getStyle = NLEEditorJniJNI.NLESegmentSubtitleSticker_getStyle(this.swigCPtr, this);
        if (jNLESegmentSubtitleSticker_getStyle == 0) {
            return null;
        }
        return new NLEStyText(jNLESegmentSubtitleSticker_getStyle, true);
    }

    public final boolean LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("ConnectedAudioSlotUUID");
        }
        return NLEEditorJniJNI.NLESegmentSubtitleSticker_old_hasConnectedAudioSlotUUID(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentSubtitleSticker_clone = NLEEditorJniJNI.NLESegmentSubtitleSticker_clone(this.swigCPtr, this);
        if (jNLESegmentSubtitleSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentSubtitleSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentSubtitleSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentSubtitleSticker_getResource = NLEEditorJniJNI.NLESegmentSubtitleSticker_getResource(this.swigCPtr, this);
        if (jNLESegmentSubtitleSticker_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentSubtitleSticker_getResource, true);
    }

    public final long getTimeClipEnd() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TimeClipEnd");
        }
        return NLEEditorJniJNI.NLESegmentSubtitleSticker_old_getTimeClipEnd(this.swigCPtr, this);
    }

    public final long getTimeClipStart() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TimeClipStart");
        }
        return NLEEditorJniJNI.NLESegmentSubtitleSticker_old_getTimeClipStart(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIILLIIL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentSubtitleSticker_setEffectSDKFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJIIZILJ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentSubtitleSticker_setSRTFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJIJ(NLEStyText nLEStyText) {
        NLEEditorJniJNI.NLESegmentSubtitleSticker_setStyle(this.swigCPtr, this, NLEStyText.LJIIIIZZ(nLEStyText), nLEStyText);
    }

    public static NLESegmentSubtitleSticker LJIIIZ(NLENode nLENode) {
        long jNLESegmentSubtitleSticker_dynamicCast = NLEEditorJniJNI.NLESegmentSubtitleSticker_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentSubtitleSticker_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentSubtitleSticker(jNLESegmentSubtitleSticker_dynamicCast, true);
    }

    public final void LJIILL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ConnectedAudioSlotUUID", str);
        } else {
            NLEEditorJniJNI.NLESegmentSubtitleSticker_old_setConnectedAudioSlotUUID(this.swigCPtr, this, str);
        }
    }

    public final void setTimeClipEnd(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("TimeClipEnd", j);
        } else {
            NLEEditorJniJNI.NLESegmentSubtitleSticker_old_setTimeClipEnd(this.swigCPtr, this, j);
        }
    }

    public final void setTimeClipStart(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("TimeClipStart", j);
        } else {
            NLEEditorJniJNI.NLESegmentSubtitleSticker_old_setTimeClipStart(this.swigCPtr, this, j);
        }
    }

    public NLESegmentSubtitleSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentSubtitleSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
