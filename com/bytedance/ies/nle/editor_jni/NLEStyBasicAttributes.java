package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStyBasicAttributes extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEStyBasicAttributes() {
        this(NLEEditorJniJNI.new_NLEStyBasicAttributes(), true);
    }

    public final boolean LIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("MainTextTitle");
        }
        return NLEEditorJniJNI.NLEStyBasicAttributes_old_getMainTextTitle(this.swigCPtr, this);
    }

    public final String LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("WidgetName");
        }
        return NLEEditorJniJNI.NLEStyBasicAttributes_old_getWidgetName(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLEStyBasicAttributes_clone = NLEEditorJniJNI.NLEStyBasicAttributes_clone(this.swigCPtr, this);
        if (jNLEStyBasicAttributes_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyBasicAttributes_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyBasicAttributes(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEResourceNode getResource() {
        long jNLEStyBasicAttributes_getResource = NLEEditorJniJNI.NLEStyBasicAttributes_getResource(this.swigCPtr, this);
        if (jNLEStyBasicAttributes_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEStyBasicAttributes_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZJ(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Duration", f);
        } else {
            NLEEditorJniJNI.NLEStyBasicAttributes_old_setDuration(this.swigCPtr, this, f);
        }
    }

    public NLEStyBasicAttributes(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyBasicAttributes_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
