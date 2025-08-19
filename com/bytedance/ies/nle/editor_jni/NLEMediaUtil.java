package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public class NLEMediaUtil {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMediaUtil() {
        this(NLEMediaPublicJniJNI.new_NLEMediaUtil(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NLEMediaUtil(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMediaUtil(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public static void LIZ(ArrayList arrayList, NLEAllowListOperationType nLEAllowListOperationType) {
        NLEMediaPublicJniJNI.NLEMediaUtil_operateGlobalAllowedPaths(arrayList, nLEAllowListOperationType.swigValue());
    }
}
