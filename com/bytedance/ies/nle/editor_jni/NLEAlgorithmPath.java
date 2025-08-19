package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes10.dex */
public class NLEAlgorithmPath {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final String LIZ() {
        return NLEMediaJniJNI.NLEAlgorithmPath_beatsPath_get(this.swigCPtr, this);
    }

    public final String LIZJ() {
        return NLEMediaJniJNI.NLEAlgorithmPath_downBeatsPath_get(this.swigCPtr, this);
    }

    public final String LIZLLL() {
        return NLEMediaJniJNI.NLEAlgorithmPath_manMadePath_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEAlgorithmPath_mode_get(this.swigCPtr, this);
    }

    public final String LJFF() {
        return NLEMediaJniJNI.NLEAlgorithmPath_noStrengthBeatsPath_get(this.swigCPtr, this);
    }

    public final String LJI() {
        return NLEMediaJniJNI.NLEAlgorithmPath_onlineBeatsPath_get(this.swigCPtr, this);
    }

    public final int LJII() {
        return NLEMediaJniJNI.NLEAlgorithmPath_type_get(this.swigCPtr, this);
    }

    public NLEAlgorithmPath() {
        this(NLEMediaJniJNI.new_NLEAlgorithmPath(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEAlgorithmPath(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZIZ(NLEAlgorithmPath nLEAlgorithmPath) {
        if (nLEAlgorithmPath == null) {
            return 0L;
        }
        return nLEAlgorithmPath.swigCPtr;
    }

    public final void LJIIIIZZ(String str) {
        NLEMediaJniJNI.NLEAlgorithmPath_beatsPath_set(this.swigCPtr, this, str);
    }

    public final void LJIIIZ(String str) {
        NLEMediaJniJNI.NLEAlgorithmPath_downBeatsPath_set(this.swigCPtr, this, str);
    }

    public final void LJIIJ(String str) {
        NLEMediaJniJNI.NLEAlgorithmPath_manMadePath_set(this.swigCPtr, this, str);
    }

    public final void LJIIJJI(int i) {
        NLEMediaJniJNI.NLEAlgorithmPath_mode_set(this.swigCPtr, this, i);
    }

    public final void LJIIL(String str) {
        NLEMediaJniJNI.NLEAlgorithmPath_noStrengthBeatsPath_set(this.swigCPtr, this, str);
    }

    public final void LJIILIIL(String str) {
        NLEMediaJniJNI.NLEAlgorithmPath_onlineBeatsPath_set(this.swigCPtr, this, str);
    }

    public final void LJIILJJIL(int i) {
        NLEMediaJniJNI.NLEAlgorithmPath_type_set(this.swigCPtr, this, i);
    }

    public NLEAlgorithmPath(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
