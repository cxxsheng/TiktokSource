package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class INLEMattingListener {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LJFF() {
        NLEMediaJniJNI.INLEMattingListener_onMattingStartedCallback(this.swigCPtr, this);
    }

    public INLEMattingListener() {
        this(NLEMediaJniJNI.new_INLEMattingListener(), true);
        NLEMediaJniJNI.INLEMattingListener_director_connect(this, this.swigCPtr, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_INLEMattingListener(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZIZ(float f) {
        NLEMediaJniJNI.INLEMattingListener_onMattingDoneCallback(this.swigCPtr, this, f);
    }

    public INLEMattingListener(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final void LIZLLL(int i, String str) {
        NLEMediaJniJNI.INLEMattingListener_onMattingErrorCallback__SWIG_1(this.swigCPtr, this, i, str);
    }

    public final void LIZ(float f, float f2, String str) {
        NLEMediaJniJNI.INLEMattingListener_onMattingClipDoneCallback(this.swigCPtr, this, str, f, f2);
    }

    public final void LIZJ(float f, int i, int i2) {
        NLEMediaJniJNI.INLEMattingListener_onMattingErrorCallback__SWIG_0(this.swigCPtr, this, i, i2, f);
    }

    public final void LJ(boolean z, String str, float f, float f2) {
        NLEMediaJniJNI.INLEMattingListener_onMattingProgressCallback(this.swigCPtr, this, str, f, f2, z);
    }
}
