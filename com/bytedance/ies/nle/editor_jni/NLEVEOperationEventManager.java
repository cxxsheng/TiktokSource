package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEVEOperationEventManager {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEVEOperationEventManager() {
        this(NLEMediaPublicJniJNI.new_NLEVEOperationEventManager(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NLEVEOperationEventManager(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEVEOperationEventManager(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
