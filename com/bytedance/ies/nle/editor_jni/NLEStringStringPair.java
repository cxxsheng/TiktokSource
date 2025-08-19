package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStringStringPair extends NLENode {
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

    public NLEStringStringPair() {
        this(NLEEditorJniJNI.new_NLEStringStringPair(), true);
    }

    public final String LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("First");
        }
        return NLEEditorJniJNI.NLEStringStringPair_old_getFirst(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStringStringPair_clone = NLEEditorJniJNI.NLEStringStringPair_clone(this.swigCPtr, this);
        if (jNLEStringStringPair_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStringStringPair_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStringStringPair(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLEStringStringPair nLEStringStringPair) {
        return nLEStringStringPair.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("First", str);
        } else {
            NLEEditorJniJNI.NLEStringStringPair_old_setFirst(this.swigCPtr, this, str);
        }
    }

    public final void LIZLLL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("Second", str);
        } else {
            NLEEditorJniJNI.NLEStringStringPair_old_setSecond(this.swigCPtr, this, str);
        }
    }

    public NLEStringStringPair(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStringStringPair_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
