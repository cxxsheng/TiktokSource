package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEManifest {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEManifest() {
        this(NLEEditorJniJNI.new_NLEManifest(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEManifest(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEManifest(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
