package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class RecommendSticker {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getId() {
        return SmartScanJNI.RecommendSticker_id_get(this.swigCPtr, this);
    }

    public double getScore() {
        return SmartScanJNI.RecommendSticker_score_get(this.swigCPtr, this);
    }

    public String getStickerExtra() {
        return SmartScanJNI.RecommendSticker_stickerExtra_get(this.swigCPtr, this);
    }

    public RecommendSticker() {
        this(SmartScanJNI.new_RecommendSticker(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_RecommendSticker(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RecommendSticker recommendSticker) {
        if (recommendSticker == null) {
            return 0L;
        }
        return recommendSticker.swigCPtr;
    }

    public void setId(String str) {
        SmartScanJNI.RecommendSticker_id_set(this.swigCPtr, this, str);
    }

    public void setScore(double d) {
        SmartScanJNI.RecommendSticker_score_set(this.swigCPtr, this, d);
    }

    public void setStickerExtra(String str) {
        SmartScanJNI.RecommendSticker_stickerExtra_set(this.swigCPtr, this, str);
    }

    public RecommendSticker(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
