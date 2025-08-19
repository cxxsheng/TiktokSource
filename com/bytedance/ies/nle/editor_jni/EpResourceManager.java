package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes50.dex */
public class EpResourceManager {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public EpResourceManager() {
        this(NLEResourcesDAVJNI.new_EpResourceManager(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEResourcesDAVJNI.delete_EpResourceManager(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public EpResourceManager(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
