package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLESegmentComposerFilter extends NLESegmentFilter {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<NLEStringFloatPair> LJIILLIIL() {
        return NLEEditorJniJNI.NLESegmentComposerFilter_getEffectNodeKeyValuePairs(this.swigCPtr, this);
    }

    public final ArrayList<NLEStringStringPair> LJIJ() {
        return NLEEditorJniJNI.NLESegmentComposerFilter_getRenderCacheStringss(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentComposerFilter() {
        this(NLEEditorJniJNI.new_NLESegmentComposerFilter(), true);
    }

    public final ArrayList<String> LJIIZILJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyVecStr("EffectTags");
        }
        return NLEEditorJniJNI.NLESegmentComposerFilter_old_getEffectTags(this.swigCPtr, this);
    }

    public final void LJIJJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("EnableRefactor", true);
        } else {
            NLEEditorJniJNI.NLESegmentComposerFilter_old_setEnableRefactor(this.swigCPtr, this, true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentComposerFilter_clone = NLEEditorJniJNI.NLESegmentComposerFilter_clone(this.swigCPtr, this);
        if (jNLESegmentComposerFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentComposerFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentComposerFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIILIIL(NLEStringFloatPair nLEStringFloatPair) {
        NLEEditorJniJNI.NLESegmentComposerFilter_addEffectNodeKeyValuePair(this.swigCPtr, this, NLEStringFloatPair.LIZIZ(nLEStringFloatPair), nLEStringFloatPair);
    }

    public final void LJIILJJIL(NLEStringStringPair nLEStringStringPair) {
        NLEEditorJniJNI.NLESegmentComposerFilter_addRenderCacheStrings(this.swigCPtr, this, NLEStringStringPair.LIZ(nLEStringStringPair), nLEStringStringPair);
    }

    public final void LJIJI(NLEStringFloatPair nLEStringFloatPair) {
        NLEEditorJniJNI.NLESegmentComposerFilter_removeEffectNodeKeyValuePair(this.swigCPtr, this, NLEStringFloatPair.LIZIZ(nLEStringFloatPair), nLEStringFloatPair);
    }

    public static NLESegmentComposerFilter LJIILL(NLENode nLENode) {
        long jNLESegmentComposerFilter_dynamicCast = NLEEditorJniJNI.NLESegmentComposerFilter_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentComposerFilter_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentComposerFilter(jNLESegmentComposerFilter_dynamicCast, true);
    }

    public final void LJIJJ(ArrayList<String> arrayList) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyVecStr("EffectTags", arrayList);
        } else {
            NLEEditorJniJNI.NLESegmentComposerFilter_old_setEffectTags(this.swigCPtr, this, arrayList);
        }
    }

    public final void LJIL(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("Status", i);
        } else {
            NLEEditorJniJNI.NLESegmentComposerFilter_old_setStatus(this.swigCPtr, this, i);
        }
    }

    public NLESegmentComposerFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentComposerFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
