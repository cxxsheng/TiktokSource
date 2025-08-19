package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class NLEUploadParams {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final HashMap<String, String> LIZ() {
        return NLEMediaJniJNI.NLEUploadParams_getMetadata(this.swigCPtr, this);
    }

    public final boolean LIZIZ() {
        return NLEMediaJniJNI.NLEUploadParams_removeSourceMetadata_get(this.swigCPtr, this);
    }

    public final ArrayList<String> LIZJ() {
        return NLEMediaJniJNI.NLEUploadParams_getSourceFilePaths(this.swigCPtr, this);
    }

    public NLEUploadParams() {
        this(NLEMediaJniJNI.new_NLEUploadParams(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEUploadParams(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEUploadParams(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
