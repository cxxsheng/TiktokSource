package com.bytedance.ies.nle.editor_jni;

import X.C772280UBb;

/* loaded from: classes11.dex */
public class NLEImageTemplateEffectUtil {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NLEImageTemplateEffectUtil(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static void LIZ(C772280UBb c772280UBb) {
        NLEMediaPublicJniJNI.NLEImageTemplateEffectUtil_init(NLEImageResourceHandler.getCPtr(c772280UBb), c772280UBb, 10);
    }

    public NLEImageTemplateEffectUtil(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
