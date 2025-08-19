package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStringFloatPair extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEStringFloatPair() {
        this(NLEEditorJniJNI.new_NLEStringFloatPair(), true);
    }

    public final String LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("First");
        }
        return NLEEditorJniJNI.NLEStringFloatPair_old_getFirst(this.swigCPtr, this);
    }

    public final float LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Second");
        }
        return NLEEditorJniJNI.NLEStringFloatPair_old_getSecond(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStringFloatPair_clone = NLEEditorJniJNI.NLEStringFloatPair_clone(this.swigCPtr, this);
        if (jNLEStringFloatPair_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStringFloatPair_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStringFloatPair(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZIZ(NLEStringFloatPair nLEStringFloatPair) {
        return nLEStringFloatPair.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public static NLEStringFloatPair LIZ(NLENode nLENode) {
        long jNLEStringFloatPair_dynamicCast = NLEEditorJniJNI.NLEStringFloatPair_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLEStringFloatPair_dynamicCast == 0) {
            return null;
        }
        return new NLEStringFloatPair(jNLEStringFloatPair_dynamicCast, true);
    }

    public final void LJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("First", str);
        } else {
            NLEEditorJniJNI.NLEStringFloatPair_old_setFirst(this.swigCPtr, this, str);
        }
    }

    public final void LJFF(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Second", f);
        } else {
            NLEEditorJniJNI.NLEStringFloatPair_old_setSecond(this.swigCPtr, this, f);
        }
    }

    public NLEStringFloatPair(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStringFloatPair_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
