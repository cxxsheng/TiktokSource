package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMediaResourceManager {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMediaResourceManager() {
        this(NLEMediaPublicJniJNI.new_NLEMediaResourceManager(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NLEMediaResourceManager(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZ(NLEResourceManager nLEResourceManager) {
        NLEMediaPublicJniJNI.NLEMediaResourceManager_setDelegate(this.swigCPtr, this, NLEResourceManager.getCPtr(nLEResourceManager), nLEResourceManager);
    }

    public NLEMediaResourceManager(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
