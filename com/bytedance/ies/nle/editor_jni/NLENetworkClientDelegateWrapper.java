package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes35.dex */
public class NLENetworkClientDelegateWrapper {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLENetworkClientDelegateWrapper() {
        this(NLEMediaRemoteJniJNI.new_NLENetworkClientDelegateWrapper(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaRemoteJniJNI.delete_NLENetworkClientDelegateWrapper(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLENetworkClientDelegateWrapper(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
