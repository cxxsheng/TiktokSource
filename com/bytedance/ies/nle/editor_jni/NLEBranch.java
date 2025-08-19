package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayDeque;

/* loaded from: classes19.dex */
public class NLEBranch {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final ArrayDeque<NLECommit> LIZJ() {
        return NLEEditorJniJNI.NLEBranch_getCommits(this.swigCPtr, this);
    }

    public NLEBranch() {
        this(NLEEditorJniJNI.new_NLEBranch(), true);
    }

    public final NLECommit LIZLLL() {
        long jNLEBranch_getHead = NLEEditorJniJNI.NLEBranch_getHead(this.swigCPtr, this);
        if (jNLEBranch_getHead == 0) {
            return null;
        }
        return new NLECommit(jNLEBranch_getHead, true);
    }

    public final NLECommit LJ() {
        long jNLEBranch_getHeadNext = NLEEditorJniJNI.NLEBranch_getHeadNext(this.swigCPtr, this);
        if (jNLEBranch_getHeadNext == 0) {
            return null;
        }
        return new NLECommit(jNLEBranch_getHeadNext, true);
    }

    public final void LJFF() {
        long jNLEBranch_resetToPrev__SWIG_1 = NLEEditorJniJNI.NLEBranch_resetToPrev__SWIG_1(this.swigCPtr, this);
        if (jNLEBranch_resetToPrev__SWIG_1 != 0) {
            new NLECommit(jNLEBranch_resetToPrev__SWIG_1, true);
        }
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEBranch(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZ(NLECommit nLECommit) {
        NLEEditorJniJNI.NLEBranch_clearAfter(this.swigCPtr, this, NLECommit.LIZ(nLECommit), nLECommit);
    }

    public final void LIZIZ(NLECommit nLECommit) {
        NLEEditorJniJNI.NLEBranch_clearBefore(this.swigCPtr, this, NLECommit.LIZ(nLECommit), nLECommit);
    }

    public NLEBranch(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
