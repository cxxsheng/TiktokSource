package com.bytedance.ies.nle.editor_jni;

import X.C1114730f0O;
import X.C1114840f0Z;

/* loaded from: classes19.dex */
public class NLEEffectRuntimeController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZ();
    }

    public final int LIZIZ() {
        return NLEMediaPublicJniJNI.NLEEffectRuntimeController_removeEffectMessageCallback(this.swigCPtr, this);
    }

    public final int LIZJ() {
        return NLEMediaPublicJniJNI.NLEEffectRuntimeController_removeEffectMessageCenterCallback(this.swigCPtr, this);
    }

    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEEffectRuntimeController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LIZLLL(C1114730f0O c1114730f0O) {
        return NLEMediaPublicJniJNI.NLEEffectRuntimeController_setEffectMessageCenterCallback(this.swigCPtr, this, NLEEffectMsgListenerWrapper.getCPtr(c1114730f0O), c1114730f0O);
    }

    public NLEEffectRuntimeController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LJ(C1114840f0Z c1114840f0Z, short s) {
        return NLEMediaPublicJniJNI.NLEEffectRuntimeController_setEffectMessageCenterCallback2(this.swigCPtr, this, NLEEffectMsgListenerWrapper2.getCPtr(c1114840f0Z), c1114840f0Z, s);
    }
}
