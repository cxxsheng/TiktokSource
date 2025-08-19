package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMediaABConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZIZ() {
        NLEMediaJniJNI.NLEMediaABConfig_enableRebuildModelWhenMainTrackChange_set(this.swigCPtr, this, false);
    }

    public final void LIZJ() {
        NLEMediaJniJNI.NLEMediaABConfig_enableResourceAsyncRender_set(this.swigCPtr, this, true);
    }

    public final void LIZLLL() {
        NLEMediaJniJNI.NLEMediaABConfig_enableSyncModelInAudio_set(this.swigCPtr, this, true);
    }

    public final void LJ() {
        NLEMediaJniJNI.NLEMediaABConfig_forCanvasMode_set(this.swigCPtr, this, true);
    }

    public NLEMediaABConfig() {
        this(NLEMediaJniJNI.new_NLEMediaABConfig(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEMediaABConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZ(boolean z) {
        NLEMediaJniJNI.NLEMediaABConfig_enableHotUpdate_set(this.swigCPtr, this, z);
    }

    public NLEMediaABConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
