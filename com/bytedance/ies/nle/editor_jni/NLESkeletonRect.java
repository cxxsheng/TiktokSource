package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLESkeletonRect {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getBottom() {
        return NLEMediaJniJNI.NLESkeletonRect_bottom_get(this.swigCPtr, this);
    }

    public float getLeft() {
        return NLEMediaJniJNI.NLESkeletonRect_left_get(this.swigCPtr, this);
    }

    public float getRight() {
        return NLEMediaJniJNI.NLESkeletonRect_right_get(this.swigCPtr, this);
    }

    public float getTop() {
        return NLEMediaJniJNI.NLESkeletonRect_top_get(this.swigCPtr, this);
    }

    public NLESkeletonRect() {
        this(NLEMediaJniJNI.new_NLESkeletonRect(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLESkeletonRect(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLESkeletonRect nLESkeletonRect) {
        if (nLESkeletonRect == null) {
            return 0L;
        }
        return nLESkeletonRect.swigCPtr;
    }

    public void setBottom(float f) {
        NLEMediaJniJNI.NLESkeletonRect_bottom_set(this.swigCPtr, this, f);
    }

    public void setLeft(float f) {
        NLEMediaJniJNI.NLESkeletonRect_left_set(this.swigCPtr, this, f);
    }

    public void setRight(float f) {
        NLEMediaJniJNI.NLESkeletonRect_right_set(this.swigCPtr, this, f);
    }

    public void setTop(float f) {
        NLEMediaJniJNI.NLESkeletonRect_top_set(this.swigCPtr, this, f);
    }

    public NLESkeletonRect(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
