package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLESkeletonPoint {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getIsDetect() {
        return NLEMediaJniJNI.NLESkeletonPoint_isDetect_get(this.swigCPtr, this);
    }

    public float getScore() {
        return NLEMediaJniJNI.NLESkeletonPoint_score_get(this.swigCPtr, this);
    }

    public float getX() {
        return NLEMediaJniJNI.NLESkeletonPoint_x_get(this.swigCPtr, this);
    }

    public float getY() {
        return NLEMediaJniJNI.NLESkeletonPoint_y_get(this.swigCPtr, this);
    }

    public NLESkeletonPoint() {
        this(NLEMediaJniJNI.new_NLESkeletonPoint(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLESkeletonPoint(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NLESkeletonPoint nLESkeletonPoint) {
        if (nLESkeletonPoint == null) {
            return 0L;
        }
        return nLESkeletonPoint.swigCPtr;
    }

    public void setIsDetect(boolean z) {
        NLEMediaJniJNI.NLESkeletonPoint_isDetect_set(this.swigCPtr, this, z);
    }

    public void setScore(float f) {
        NLEMediaJniJNI.NLESkeletonPoint_score_set(this.swigCPtr, this, f);
    }

    public void setX(float f) {
        NLEMediaJniJNI.NLESkeletonPoint_x_set(this.swigCPtr, this, f);
    }

    public void setY(float f) {
        NLEMediaJniJNI.NLESkeletonPoint_y_set(this.swigCPtr, this, f);
    }

    public NLESkeletonPoint(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
