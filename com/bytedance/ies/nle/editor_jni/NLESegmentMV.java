package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentMV extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentMV() {
        this(NLEEditorJniJNI.new_NLESegmentMV(), true);
    }

    public final long LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Height");
        }
        return NLEEditorJniJNI.NLESegmentMV_old_getHeight(this.swigCPtr, this);
    }

    public final NLEResourceNode LIZJ() {
        long jNLESegmentMV_getSourceFile = NLEEditorJniJNI.NLESegmentMV_getSourceFile(this.swigCPtr, this);
        if (jNLESegmentMV_getSourceFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentMV_getSourceFile, true);
    }

    public final String LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("SourceFileType");
        }
        return NLEEditorJniJNI.NLESegmentMV_old_getSourceFileType(this.swigCPtr, this);
    }

    public final long LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Width");
        }
        return NLEEditorJniJNI.NLESegmentMV_old_getWidth(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentMV_clone = NLEEditorJniJNI.NLESegmentMV_clone(this.swigCPtr, this);
        if (jNLESegmentMV_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentMV_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentMV(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentMV_getResource = NLEEditorJniJNI.NLESegmentMV_getResource(this.swigCPtr, this);
        if (jNLESegmentMV_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentMV_getResource, true);
    }

    public final long getTimeClipEnd() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TimeClipEnd");
        }
        return NLEEditorJniJNI.NLESegmentMV_old_getTimeClipEnd(this.swigCPtr, this);
    }

    public final long getTimeClipStart() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TimeClipStart");
        }
        return NLEEditorJniJNI.NLESegmentMV_old_getTimeClipStart(this.swigCPtr, this);
    }

    public final float getVolume() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Volume");
        }
        return NLEEditorJniJNI.NLESegmentMV_old_getVolume(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJI(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentMV_setSourceFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLESegmentMV LIZ(NLESegment nLESegment) {
        long jNLESegmentMV_dynamicCast = NLEEditorJniJNI.NLESegmentMV_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLESegmentMV_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentMV(jNLESegmentMV_dynamicCast, true);
    }

    public final void LJFF(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Height", j);
        } else {
            NLEEditorJniJNI.NLESegmentMV_old_setHeight(this.swigCPtr, this, j);
        }
    }

    public final void LJII(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("SourceFileType", str);
        } else {
            NLEEditorJniJNI.NLESegmentMV_old_setSourceFileType(this.swigCPtr, this, str);
        }
    }

    public final void LJIIIIZZ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Width", j);
        } else {
            NLEEditorJniJNI.NLESegmentMV_old_setWidth(this.swigCPtr, this, j);
        }
    }

    public final void setVolume(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Volume", f);
        } else {
            NLEEditorJniJNI.NLESegmentMV_old_setVolume(this.swigCPtr, this, f);
        }
    }

    public NLESegmentMV(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentMV_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
