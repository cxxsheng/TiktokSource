package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEFacePoint {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getX() {
        return NLEMediaJniJNI.NLEFacePoint_x_get(this.swigCPtr, this);
    }

    public float getY() {
        return NLEMediaJniJNI.NLEFacePoint_y_get(this.swigCPtr, this);
    }

    public NLEFacePoint() {
        this(NLEMediaJniJNI.new_NLEFacePoint(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEFacePoint(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NLEFacePoint nLEFacePoint) {
        if (nLEFacePoint == null) {
            return 0L;
        }
        return nLEFacePoint.swigCPtr;
    }

    public void setX(float f) {
        NLEMediaJniJNI.NLEFacePoint_x_set(this.swigCPtr, this, f);
    }

    public void setY(float f) {
        NLEMediaJniJNI.NLEFacePoint_y_set(this.swigCPtr, this, f);
    }

    public NLEFacePoint(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
