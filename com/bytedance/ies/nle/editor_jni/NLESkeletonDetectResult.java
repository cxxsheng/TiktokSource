package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class NLESkeletonDetectResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getID() {
        return NLEMediaJniJNI.NLESkeletonDetectResult_ID_get(this.swigCPtr, this);
    }

    public ArrayList<NLESkeletonPoint> getPoints() {
        return NLEMediaJniJNI.NLESkeletonDetectResult_getPoints(this.swigCPtr, this);
    }

    public NLESkeletonDetectResult() {
        this(NLEMediaJniJNI.new_NLESkeletonDetectResult(), true);
    }

    public NLESkeletonRect getRect() {
        return new NLESkeletonRect(NLEMediaJniJNI.NLESkeletonDetectResult_rect_get(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLESkeletonDetectResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLESkeletonDetectResult nLESkeletonDetectResult) {
        if (nLESkeletonDetectResult == null) {
            return 0L;
        }
        return nLESkeletonDetectResult.swigCPtr;
    }

    public void setID(int i) {
        NLEMediaJniJNI.NLESkeletonDetectResult_ID_set(this.swigCPtr, this, i);
    }

    public void setPoints(ArrayList<NLESkeletonPoint> arrayList) {
        NLEMediaJniJNI.NLESkeletonDetectResult_setPoints(this.swigCPtr, this, arrayList);
    }

    public void setRect(NLESkeletonRect nLESkeletonRect) {
        NLEMediaJniJNI.NLESkeletonDetectResult_rect_set(this.swigCPtr, this, NLESkeletonRect.getCPtr(nLESkeletonRect), nLESkeletonRect);
    }

    public NLESkeletonDetectResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
