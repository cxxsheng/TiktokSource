package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEResourceGIF extends NLEResourceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEResourceGIF() {
        this(NLEEditorJniJNI.new_NLEResourceGIF(), true);
    }

    public final ArrayList<String> LJIJJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyVecStr("ResourceFiles");
        }
        return NLEEditorJniJNI.NLEResourceGIF_old_getResourceFiles(this.swigCPtr, this);
    }

    public final boolean LJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("ResourceFiles");
        }
        return NLEEditorJniJNI.NLEResourceGIF_old_hasResourceFiles(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEResourceGIF_clone = NLEEditorJniJNI.NLEResourceGIF_clone(this.swigCPtr, this);
        if (jNLEResourceGIF_clone == 0) {
            return null;
        }
        return new NLENode(jNLEResourceGIF_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEResourceGIF(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJIJJ(NLEResourceGIF nLEResourceGIF) {
        return nLEResourceGIF.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJ(ArrayList<String> arrayList) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyVecStr("ResourceFiles", arrayList);
        } else {
            NLEEditorJniJNI.NLEResourceGIF_old_setResourceFiles(this.swigCPtr, this, arrayList);
        }
    }

    public NLEResourceGIF(long j, boolean z) {
        super(NLEEditorJniJNI.NLEResourceGIF_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
