package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class SpeedConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZIZ() {
        NLEMediaPublicJniJNI.SpeedConfig_mode_set(this.swigCPtr, this, 0);
    }

    public SpeedConfig() {
        this(NLEMediaPublicJniJNI.new_SpeedConfig(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_SpeedConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(SpeedConfig speedConfig) {
        return speedConfig.swigCPtr;
    }

    public final void LIZJ(ArrayList<NLEPoint> arrayList) {
        NLEMediaPublicJniJNI.SpeedConfig_setPoints(this.swigCPtr, this, arrayList);
    }

    public final void LIZLLL(long j) {
        NLEMediaPublicJniJNI.SpeedConfig_repeat_duration_set(this.swigCPtr, this, j);
    }

    public SpeedConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
