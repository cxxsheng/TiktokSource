package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEMVInfoBean {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZ() {
        return NLEMediaJniJNI.NLEMVInfoBean_fps_get(this.swigCPtr, this);
    }

    public final int LIZIZ() {
        return NLEMediaJniJNI.NLEMVInfoBean_height_get(this.swigCPtr, this);
    }

    public final ArrayList<NLEMVResourceBean> LIZJ() {
        return NLEMediaJniJNI.NLEMVInfoBean_getResources(this.swigCPtr, this);
    }

    public final int LIZLLL() {
        return NLEMediaJniJNI.NLEMVInfoBean_width_get(this.swigCPtr, this);
    }

    public NLEMVInfoBean() {
        this(NLEMediaJniJNI.new_NLEMVInfoBean(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEMVInfoBean(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMVInfoBean(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
