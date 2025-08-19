package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class NLEEditor {
    public transient boolean LIZ;
    public final List<NLEEditorListener> LIZIZ;
    public transient long swigCPtr;

    public void finalize() {
        LIZLLL();
    }

    public final boolean LIZ() {
        return NLEEditorJniJNI.NLEEditor_canRedo(this.swigCPtr, this);
    }

    public final boolean LIZIZ() {
        return NLEEditorJniJNI.NLEEditor_canUndo(this.swigCPtr, this);
    }

    public boolean LIZJ() {
        return NLEEditorJniJNI.NLEEditor_commit(this.swigCPtr, this);
    }

    public final boolean LJFF() {
        return NLEEditorJniJNI.NLEEditor_done__SWIG_1(this.swigCPtr, this);
    }

    public final ArrayList<NLEResourceNode> LJI() {
        return NLEEditorJniJNI.NLEEditor_getAllResources(this.swigCPtr, this);
    }

    public final boolean LJIIJJI() {
        return NLEEditorJniJNI.NLEEditor_redo__SWIG_1(this.swigCPtr, this);
    }

    public final void LJIIL() {
        NLEEditorJniJNI.NLEEditor_resetHead(this.swigCPtr, this);
    }

    public final String LJIIZILJ() {
        return NLEEditorJniJNI.NLEEditor_store(this.swigCPtr, this);
    }

    public final boolean LJIJJ() {
        return NLEEditorJniJNI.NLEEditor_undo__SWIG_1(this.swigCPtr, this);
    }

    public NLEEditor() {
        this(NLEEditorJniJNI.new_NLEEditor(), true);
    }

    public final void LJIILJJIL() {
        NLEEditorJniJNI.NLEEditor_setBranchListener(this.swigCPtr, this, NLEBranchListener.getCPtr(null), null);
    }

    public synchronized void LIZLLL() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEEditor(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final NLEBranch LJII() {
        long jNLEEditor_getBranch = NLEEditorJniJNI.NLEEditor_getBranch(this.swigCPtr, this);
        if (jNLEEditor_getBranch == 0) {
            return null;
        }
        return new NLEBranch(jNLEEditor_getBranch, true);
    }

    public final NLEModel LJIIIZ() {
        long jNLEEditor_getModel = NLEEditorJniJNI.NLEEditor_getModel(this.swigCPtr, this);
        if (jNLEEditor_getModel == 0) {
            return null;
        }
        return new NLEModel(jNLEEditor_getModel, true);
    }

    public final void LJ(String str) {
        NLEEditorJniJNI.NLEEditor_done__SWIG_0(this.swigCPtr, this, str);
    }

    public final String LJIIIIZZ(String str) {
        return NLEEditorJniJNI.NLEEditor_getGlobalExtra(this.swigCPtr, this, str);
    }

    public final void LJIIJ(String str) {
        NLEEditorJniJNI.NLEEditor_goTo(this.swigCPtr, this, str);
    }

    public final NLEError LJIILIIL(String str) {
        return NLEError.swigToEnum(NLEEditorJniJNI.NLEEditor_restore(this.swigCPtr, this, str));
    }

    public final void LJIILLIIL(NLEModel nLEModel) {
        NLEEditorJniJNI.NLEEditor_setModel(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel);
    }

    public void addConsumer(NLEEditorListener nLEEditorListener) {
        ((ArrayList) this.LIZIZ).add(nLEEditorListener);
        NLEEditorJniJNI.NLEEditor_addConsumer(this.swigCPtr, this, NLEEditorListener.getCPtr(nLEEditorListener), nLEEditorListener);
    }

    public void removeConsumer(NLEEditorListener nLEEditorListener) {
        ((ArrayList) this.LIZIZ).remove(nLEEditorListener);
        NLEEditorJniJNI.NLEEditor_removeConsumer(this.swigCPtr, this, NLEEditorListener.getCPtr(nLEEditorListener), nLEEditorListener);
    }

    public void setListener(NLEEditorListener nLEEditorListener) {
        ((ArrayList) this.LIZIZ).add(nLEEditorListener);
        NLEEditorJniJNI.NLEEditor_setListener(this.swigCPtr, this, NLEEditorListener.getCPtr(nLEEditorListener), nLEEditorListener);
    }

    public final void LJIILL(String str, String str2) {
        NLEEditorJniJNI.NLEEditor_setGlobalExtra(this.swigCPtr, this, str, str2);
    }

    public final void LJIJ(long j, long j2) {
        NLEEditorJniJNI.NLEEditor_trim(this.swigCPtr, this, j, j2);
    }

    public final void LJIJI(String str, String str2) {
        NLEEditorJniJNI.NLEEditor_trimRange(this.swigCPtr, this, str, str2);
    }

    public NLEEditor(long j, boolean z) {
        this.LIZIZ = new ArrayList();
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
