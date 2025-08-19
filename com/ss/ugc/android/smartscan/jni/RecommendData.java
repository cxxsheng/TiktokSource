package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class RecommendData {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getNeedFallback() {
        return SmartScanJNI.RecommendData_needFallback_get(this.swigCPtr, this);
    }

    public RecommendData() {
        this(SmartScanJNI.new_RecommendData(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_RecommendData(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ImageTags getImgTags() {
        long jRecommendData_imgTags_get = SmartScanJNI.RecommendData_imgTags_get(this.swigCPtr, this);
        if (jRecommendData_imgTags_get == 0) {
            return null;
        }
        return new ImageTags(jRecommendData_imgTags_get, true);
    }

    public Stickers getStickers() {
        long jRecommendData_stickers_get = SmartScanJNI.RecommendData_stickers_get(this.swigCPtr, this);
        if (jRecommendData_stickers_get == 0) {
            return null;
        }
        return new Stickers(jRecommendData_stickers_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RecommendData recommendData) {
        if (recommendData == null) {
            return 0L;
        }
        return recommendData.swigCPtr;
    }

    public void setNeedFallback(boolean z) {
        SmartScanJNI.RecommendData_needFallback_set(this.swigCPtr, this, z);
    }

    public void setImgTags(ImageTags imageTags) {
        SmartScanJNI.RecommendData_imgTags_set(this.swigCPtr, this, ImageTags.getCPtr(imageTags), imageTags);
    }

    public void setStickers(Stickers stickers) {
        SmartScanJNI.RecommendData_stickers_set(this.swigCPtr, this, Stickers.getCPtr(stickers), stickers);
    }

    public RecommendData(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
