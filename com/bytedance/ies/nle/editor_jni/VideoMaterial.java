package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class VideoMaterial {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final String LIZIZ() {
        return CutSameJNI.VideoMaterial_getMaterialId(this.swigCPtr, this);
    }

    public final String LIZJ() {
        return CutSameJNI.VideoMaterial_getPath(this.swigCPtr, this);
    }

    public VideoMaterial() {
        this(CutSameJNI.new_VideoMaterial(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    CutSameJNI.delete_VideoMaterial(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(VideoMaterial videoMaterial) {
        if (videoMaterial == null) {
            return 0L;
        }
        return videoMaterial.swigCPtr;
    }

    public final void LIZLLL(float f) {
        CutSameJNI.VideoMaterial_setCropXLeft(this.swigCPtr, this, f);
    }

    public final void LJ(float f) {
        CutSameJNI.VideoMaterial_setCropXRight(this.swigCPtr, this, f);
    }

    public final void LJFF(float f) {
        CutSameJNI.VideoMaterial_setCropYLower(this.swigCPtr, this, f);
    }

    public final void LJI(float f) {
        CutSameJNI.VideoMaterial_setCropYUpper(this.swigCPtr, this, f);
    }

    public final void LJII(String str) {
        CutSameJNI.VideoMaterial_setPath(this.swigCPtr, this, str);
    }

    public final void LJIIIIZZ(long j) {
        CutSameJNI.VideoMaterial_setSourceStartTime(this.swigCPtr, this, j);
    }

    public VideoMaterial(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
