package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentBrushSticker extends NLESegmentSticker {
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

    public NLESegmentBrushSticker() {
        this(NLEEditorJniJNI.new_NLESegmentBrushSticker(), true);
    }

    public final String LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("BrushCachePath");
        }
        return NLEEditorJniJNI.NLESegmentBrushSticker_old_getBrushCachePath(this.swigCPtr, this);
    }

    public final String LJIIJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("BrushInitParam");
        }
        return NLEEditorJniJNI.NLESegmentBrushSticker_old_getBrushInitParam(this.swigCPtr, this);
    }

    public final String LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("BrushParam");
        }
        return NLEEditorJniJNI.NLESegmentBrushSticker_old_getBrushParam(this.swigCPtr, this);
    }

    public final String LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("BrushPath");
        }
        return NLEEditorJniJNI.NLESegmentBrushSticker_old_getBrushPath(this.swigCPtr, this);
    }

    public final NLEPoint LJIILL() {
        long jNLESegmentBrushSticker_getBrushTouchPoint = NLEEditorJniJNI.NLESegmentBrushSticker_getBrushTouchPoint(this.swigCPtr, this);
        if (jNLESegmentBrushSticker_getBrushTouchPoint == 0) {
            return null;
        }
        return new NLEPoint(jNLESegmentBrushSticker_getBrushTouchPoint, true);
    }

    public final int LJIILLIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("BrushUndoCount");
        }
        return NLEEditorJniJNI.NLESegmentBrushSticker_old_getBrushUndoCount(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentBrushSticker_clone = NLEEditorJniJNI.NLESegmentBrushSticker_clone(this.swigCPtr, this);
        if (jNLESegmentBrushSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentBrushSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentBrushSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEBrushOption LJIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEBrushOption.swigToEnum(getEnumProperty("BrushOption"));
        }
        return NLEBrushOption.swigToEnum(NLEEditorJniJNI.NLESegmentBrushSticker_old_getBrushOption(this.swigCPtr, this));
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJ(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLESegmentBrushSticker_setBrushTouchPoint(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public static NLESegmentBrushSticker LJIIIZ(NLENode nLENode) {
        long jNLESegmentBrushSticker_dynamicCast = NLEEditorJniJNI.NLESegmentBrushSticker_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentBrushSticker_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentBrushSticker(jNLESegmentBrushSticker_dynamicCast, true);
    }

    public final void LJIIZILJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("BrushCachePath", str);
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushCachePath(this.swigCPtr, this, str);
        }
    }

    public final void LJIJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("BrushInitParam", str);
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushInitParam(this.swigCPtr, this, str);
        }
    }

    public final void LJIJI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("BrushMultiUndo", i);
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushMultiUndo(this.swigCPtr, this, i);
        }
    }

    public final void LJIJJLI(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("BrushParam", str);
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushParam(this.swigCPtr, this, str);
        }
    }

    public final void LJIL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("BrushPath", str);
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushPath(this.swigCPtr, this, str);
        }
    }

    public final void LJJI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("BrushUndoCount", i);
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushUndoCount(this.swigCPtr, this, i);
        }
    }

    public final void LJIJJ(NLEBrushOption nLEBrushOption) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("BrushOption", nLEBrushOption.swigValue());
        } else {
            NLEEditorJniJNI.NLESegmentBrushSticker_old_setBrushOption(this.swigCPtr, this, nLEBrushOption.swigValue());
        }
    }

    public NLESegmentBrushSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentBrushSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
