package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class NLEFaceDetectResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getAction() {
        return NLEMediaJniJNI.NLEFaceDetectResult_action_get(this.swigCPtr, this);
    }

    public float getBufferHeight() {
        return NLEMediaJniJNI.NLEFaceDetectResult_bufferHeight_get(this.swigCPtr, this);
    }

    public float getBufferWidth() {
        return NLEMediaJniJNI.NLEFaceDetectResult_bufferWidth_get(this.swigCPtr, this);
    }

    public float getEyeDist() {
        return NLEMediaJniJNI.NLEFaceDetectResult_eyeDist_get(this.swigCPtr, this);
    }

    public int getFaceID() {
        return NLEMediaJniJNI.NLEFaceDetectResult_faceID_get(this.swigCPtr, this);
    }

    public int getHeight() {
        return NLEMediaJniJNI.NLEFaceDetectResult_height_get(this.swigCPtr, this);
    }

    public int getOriginX() {
        return NLEMediaJniJNI.NLEFaceDetectResult_originX_get(this.swigCPtr, this);
    }

    public int getOriginY() {
        return NLEMediaJniJNI.NLEFaceDetectResult_originY_get(this.swigCPtr, this);
    }

    public float getPitch() {
        return NLEMediaJniJNI.NLEFaceDetectResult_pitch_get(this.swigCPtr, this);
    }

    public ArrayList<NLEFacePoint> getPoints() {
        return NLEMediaJniJNI.NLEFaceDetectResult_getPoints(this.swigCPtr, this);
    }

    public ArrayList<Float> getPointsVisibility() {
        return NLEMediaJniJNI.NLEFaceDetectResult_getPointsVisibility(this.swigCPtr, this);
    }

    public float getRoll() {
        return NLEMediaJniJNI.NLEFaceDetectResult_roll_get(this.swigCPtr, this);
    }

    public float getScore() {
        return NLEMediaJniJNI.NLEFaceDetectResult_score_get(this.swigCPtr, this);
    }

    public long getTrackingCnt() {
        return NLEMediaJniJNI.NLEFaceDetectResult_trackingCnt_get(this.swigCPtr, this);
    }

    public int getWidth() {
        return NLEMediaJniJNI.NLEFaceDetectResult_width_get(this.swigCPtr, this);
    }

    public float getYaw() {
        return NLEMediaJniJNI.NLEFaceDetectResult_yaw_get(this.swigCPtr, this);
    }

    public NLEFaceDetectResult() {
        this(NLEMediaJniJNI.new_NLEFaceDetectResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEFaceDetectResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEFaceDetectResult nLEFaceDetectResult) {
        if (nLEFaceDetectResult == null) {
            return 0L;
        }
        return nLEFaceDetectResult.swigCPtr;
    }

    public void setAction(int i) {
        NLEMediaJniJNI.NLEFaceDetectResult_action_set(this.swigCPtr, this, i);
    }

    public void setBufferHeight(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_bufferHeight_set(this.swigCPtr, this, f);
    }

    public void setBufferWidth(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_bufferWidth_set(this.swigCPtr, this, f);
    }

    public void setEyeDist(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_eyeDist_set(this.swigCPtr, this, f);
    }

    public void setFaceID(int i) {
        NLEMediaJniJNI.NLEFaceDetectResult_faceID_set(this.swigCPtr, this, i);
    }

    public void setHeight(int i) {
        NLEMediaJniJNI.NLEFaceDetectResult_height_set(this.swigCPtr, this, i);
    }

    public void setOriginX(int i) {
        NLEMediaJniJNI.NLEFaceDetectResult_originX_set(this.swigCPtr, this, i);
    }

    public void setOriginY(int i) {
        NLEMediaJniJNI.NLEFaceDetectResult_originY_set(this.swigCPtr, this, i);
    }

    public void setPitch(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_pitch_set(this.swigCPtr, this, f);
    }

    public void setPoints(ArrayList<NLEFacePoint> arrayList) {
        NLEMediaJniJNI.NLEFaceDetectResult_setPoints(this.swigCPtr, this, arrayList);
    }

    public void setPointsVisibility(ArrayList<Float> arrayList) {
        NLEMediaJniJNI.NLEFaceDetectResult_setPointsVisibility(this.swigCPtr, this, arrayList);
    }

    public void setRoll(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_roll_set(this.swigCPtr, this, f);
    }

    public void setScore(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_score_set(this.swigCPtr, this, f);
    }

    public void setTrackingCnt(long j) {
        NLEMediaJniJNI.NLEFaceDetectResult_trackingCnt_set(this.swigCPtr, this, j);
    }

    public void setWidth(int i) {
        NLEMediaJniJNI.NLEFaceDetectResult_width_set(this.swigCPtr, this, i);
    }

    public void setYaw(float f) {
        NLEMediaJniJNI.NLEFaceDetectResult_yaw_set(this.swigCPtr, this, f);
    }

    public NLEFaceDetectResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
