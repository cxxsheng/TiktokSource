package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes49.dex */
public class ImageGradingResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getClarityScore() {
        return SmartScanJNI.ImageGradingResult_clarityScore_get(this.swigCPtr, this);
    }

    public ImageGradingResult() {
        this(SmartScanJNI.new_ImageGradingResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ImageGradingResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ImageBuffer getImageBuffer() {
        long jImageGradingResult_imageBuffer_get = SmartScanJNI.ImageGradingResult_imageBuffer_get(this.swigCPtr, this);
        if (jImageGradingResult_imageBuffer_get == 0) {
            return null;
        }
        return new ImageBuffer(jImageGradingResult_imageBuffer_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ImageGradingResult imageGradingResult) {
        if (imageGradingResult == null) {
            return 0L;
        }
        return imageGradingResult.swigCPtr;
    }

    public void setClarityScore(float f) {
        SmartScanJNI.ImageGradingResult_clarityScore_set(this.swigCPtr, this, f);
    }

    public void setImageBuffer(ImageBuffer imageBuffer) {
        SmartScanJNI.ImageGradingResult_imageBuffer_set(this.swigCPtr, this, ImageBuffer.getCPtr(imageBuffer), imageBuffer);
    }

    public ImageGradingResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
