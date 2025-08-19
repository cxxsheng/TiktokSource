package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLERichTextStyle extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final void LIZIZ() {
        NLEEditorJniJNI.NLERichTextStyle_clearStrokes(this.swigCPtr, this);
    }

    public final ArrayList<NLERichTextStroke> LJIIIIZZ() {
        return NLEEditorJniJNI.NLERichTextStyle_getStrokess(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERichTextStyle() {
        this(NLEEditorJniJNI.new_NLERichTextStyle(), true);
    }

    public final NLEResourceNode LJ() {
        long jNLERichTextStyle_getEffectstyle = NLEEditorJniJNI.NLERichTextStyle_getEffectstyle(this.swigCPtr, this);
        if (jNLERichTextStyle_getEffectstyle == 0) {
            return null;
        }
        return new NLEResourceNode(jNLERichTextStyle_getEffectstyle, true);
    }

    public final long LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("EndIndex");
        }
        return NLEEditorJniJNI.NLERichTextStyle_old_getEndIndex(this.swigCPtr, this);
    }

    public final NLEResourceNode LJI() {
        long jNLERichTextStyle_getFont = NLEEditorJniJNI.NLERichTextStyle_getFont(this.swigCPtr, this);
        if (jNLERichTextStyle_getFont == 0) {
            return null;
        }
        return new NLEResourceNode(jNLERichTextStyle_getFont, true);
    }

    public final long LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("StartIndex");
        }
        return NLEEditorJniJNI.NLERichTextStyle_old_getStartIndex(this.swigCPtr, this);
    }

    public final void LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Underline", false);
        } else {
            NLEEditorJniJNI.NLERichTextStyle_old_setUnderline(this.swigCPtr, this, false);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERichTextStyle_clone = NLEEditorJniJNI.NLERichTextStyle_clone(this.swigCPtr, this);
        if (jNLERichTextStyle_clone == 0) {
            return null;
        }
        return new NLENode(jNLERichTextStyle_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERichTextStyle(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZLLL(NLERichTextStyle nLERichTextStyle) {
        return nLERichTextStyle.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLERichTextStroke nLERichTextStroke) {
        NLEEditorJniJNI.NLERichTextStyle_addStrokes(this.swigCPtr, this, NLERichTextStroke.LIZLLL(nLERichTextStroke), nLERichTextStroke);
    }

    public final void LJIIJ(NLERichTextDeco nLERichTextDeco) {
        NLEEditorJniJNI.NLERichTextStyle_setFill(this.swigCPtr, this, NLERichTextDeco.LIZ(nLERichTextDeco), nLERichTextDeco);
    }

    public final void LJIIJJI(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLERichTextStyle_setFont(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLERichTextStyle LIZJ(NLENode nLENode) {
        long jNLERichTextStyle_dynamicCast = NLEEditorJniJNI.NLERichTextStyle_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLERichTextStyle_dynamicCast == 0) {
            return null;
        }
        return new NLERichTextStyle(jNLERichTextStyle_dynamicCast, true);
    }

    public final void LJIIIZ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("EndIndex", j);
        } else {
            NLEEditorJniJNI.NLERichTextStyle_old_setEndIndex(this.swigCPtr, this, j);
        }
    }

    public final void LJIIL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("StartIndex", j);
        } else {
            NLEEditorJniJNI.NLERichTextStyle_old_setStartIndex(this.swigCPtr, this, j);
        }
    }

    public NLERichTextStyle(long j, boolean z) {
        super(NLEEditorJniJNI.NLERichTextStyle_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
