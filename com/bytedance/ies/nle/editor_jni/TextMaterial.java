package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class TextMaterial {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public TextMaterial() {
        this(CutSameJNI.new_TextMaterial(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    CutSameJNI.delete_TextMaterial(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(TextMaterial textMaterial) {
        if (textMaterial == null) {
            return 0L;
        }
        return textMaterial.swigCPtr;
    }

    public TextMaterial(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
