package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLETimeSpaceNode extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    public final long LIZIZ() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getEndTime(this.swigCPtr, this);
    }

    public final int LIZJ() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getLayer(this.swigCPtr, this);
    }

    public long LIZLLL() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getMeasuredEndTime(this.swigCPtr, this);
    }

    public final long LJ() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getMeasuredStartTime(this.swigCPtr, this);
    }

    public final boolean LJIILL() {
        return NLEEditorJniJNI.NLETimeSpaceNode_hasEndTime(this.swigCPtr, this);
    }

    public long LJJIFFI() {
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getStartTime(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void copyValueNotMappedToStage() {
        NLEEditorJniJNI.NLETimeSpaceNode_copyValueNotMappedToStage(this.swigCPtr, this);
    }

    public final float getAbsSpeed() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getAbsSpeed(this.swigCPtr, this);
    }

    public long getDuration() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getDuration(this.swigCPtr, this);
    }

    public final boolean getRewind() {
        return NLEEditorJniJNI.NLETimeSpaceNode_getRewind(this.swigCPtr, this);
    }

    public NLETimeSpaceNode() {
        this(NLEEditorJniJNI.new_NLETimeSpaceNode(), true);
    }

    public final boolean LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Mirror_X");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getMirror_X(this.swigCPtr, this);
    }

    public final boolean LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Mirror_Y");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getMirror_Y(this.swigCPtr, this);
    }

    public final float LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("RelativeHeight");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getRelativeHeight(this.swigCPtr, this);
    }

    public final float LJIIIIZZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("RelativeWidth");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getRelativeWidth(this.swigCPtr, this);
    }

    public final float LJIIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Rotation");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getRotation(this.swigCPtr, this);
    }

    public final float LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Scale");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getScale(this.swigCPtr, this);
    }

    public final long LJIIJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("StartTime");
        }
        return LJJIFFI();
    }

    public final float LJIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("TransformX");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getTransformX(this.swigCPtr, this);
    }

    public final float LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("TransformY");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getTransformY(this.swigCPtr, this);
    }

    public final int LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("TransformZ");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getTransformZ(this.swigCPtr, this);
    }

    public final boolean LJIILLIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Mirror_X");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasMirror_X(this.swigCPtr, this);
    }

    public final boolean LJIIZILJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Mirror_Y");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasMirror_Y(this.swigCPtr, this);
    }

    public final boolean LJIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("RelativeHeight");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasRelativeHeight(this.swigCPtr, this);
    }

    public final boolean LJIJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("RelativeWidth");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasRelativeWidth(this.swigCPtr, this);
    }

    public final boolean LJIJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Rotation");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasRotation(this.swigCPtr, this);
    }

    public final boolean LJIJJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Scale");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasScale(this.swigCPtr, this);
    }

    public final boolean LJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("StartTime");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasStartTime(this.swigCPtr, this);
    }

    public final boolean LJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("TransformX");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasTransformX(this.swigCPtr, this);
    }

    public final boolean LJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("TransformY");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_hasTransformY(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLETimeSpaceNode_clone = NLEEditorJniJNI.NLETimeSpaceNode_clone(this.swigCPtr, this);
        if (jNLETimeSpaceNode_clone == 0) {
            return null;
        }
        return new NLENode(jNLETimeSpaceNode_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLETimeSpaceNode(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final float getSpeed() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Speed");
        }
        return NLEEditorJniJNI.NLETimeSpaceNode_old_getSpeed(this.swigCPtr, this);
    }

    public static long LIZ(NLETimeSpaceNode nLETimeSpaceNode) {
        if (nLETimeSpaceNode == null) {
            return 0L;
        }
        return nLETimeSpaceNode.swigCPtr;
    }

    public final void LJJII(long j) {
        NLEEditorJniJNI.NLETimeSpaceNode_setDuration(this.swigCPtr, this, j);
    }

    public final void LJJIII(long j) {
        NLEEditorJniJNI.NLETimeSpaceNode_setEndTime(this.swigCPtr, this, j);
    }

    public final void LJJIIJ(int i) {
        NLEEditorJniJNI.NLETimeSpaceNode_setLayer(this.swigCPtr, this, i);
    }

    public final void LJJIIJZLJL(long j) {
        NLEEditorJniJNI.NLETimeSpaceNode_setMeasuredEndTime(this.swigCPtr, this, j);
    }

    public final void LJJIIZ(long j) {
        NLEEditorJniJNI.NLETimeSpaceNode_setMeasuredStartTime(this.swigCPtr, this, j);
    }

    public final void setAbsSpeed(float f) {
        NLEEditorJniJNI.NLETimeSpaceNode_setAbsSpeed(this.swigCPtr, this, f);
    }

    public final void setRewind(boolean z) {
        NLEEditorJniJNI.NLETimeSpaceNode_setRewind(this.swigCPtr, this, z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJIIZI(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Mirror_X", z);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setMirror_X(this.swigCPtr, this, z);
        }
    }

    public final void LJJIJ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Mirror_Y", z);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setMirror_Y(this.swigCPtr, this, z);
        }
    }

    public final void LJJIJIIJI(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("RelativeHeight", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setRelativeHeight(this.swigCPtr, this, f);
        }
    }

    public final void LJJIJIIJIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("RelativeWidth", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setRelativeWidth(this.swigCPtr, this, f);
        }
    }

    public final void LJJIJIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Rotation", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setRotation(this.swigCPtr, this, f);
        }
    }

    public final void LJJIJL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Scale", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setScale(this.swigCPtr, this, f);
        }
    }

    public final void LJJIJLIJ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("StartTime", j);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setStartTime(this.swigCPtr, this, j);
        }
    }

    public final void LJJIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("TransformX", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setTransformX(this.swigCPtr, this, f);
        }
    }

    public final void LJJIZ(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("TransformY", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setTransformY(this.swigCPtr, this, f);
        }
    }

    public final void LJJJ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("TransformZ", i);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setTransformZ(this.swigCPtr, this, i);
        }
    }

    public final void setSpeed(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Speed", f);
        } else {
            NLEEditorJniJNI.NLETimeSpaceNode_old_setSpeed(this.swigCPtr, this, f);
        }
    }

    public NLETimeSpaceNode(long j, boolean z) {
        super(NLEEditorJniJNI.NLETimeSpaceNode_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
