package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes49.dex */
public class ImageRecognitionResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public ImageRecognitionResult() {
        this(SmartScanJNI.new_ImageRecognitionResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ImageRecognitionResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ImageBuffer getImageBuffer() {
        long jImageRecognitionResult_imageBuffer_get = SmartScanJNI.ImageRecognitionResult_imageBuffer_get(this.swigCPtr, this);
        if (jImageRecognitionResult_imageBuffer_get == 0) {
            return null;
        }
        return new ImageBuffer(jImageRecognitionResult_imageBuffer_get, true);
    }

    public MapStringFloat getRecognitionResult() {
        long jImageRecognitionResult_recognitionResult_get = SmartScanJNI.ImageRecognitionResult_recognitionResult_get(this.swigCPtr, this);
        if (jImageRecognitionResult_recognitionResult_get == 0) {
            return null;
        }
        return new MapStringFloat(jImageRecognitionResult_recognitionResult_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ImageRecognitionResult imageRecognitionResult) {
        if (imageRecognitionResult == null) {
            return 0L;
        }
        return imageRecognitionResult.swigCPtr;
    }

    public void setImageBuffer(ImageBuffer imageBuffer) {
        SmartScanJNI.ImageRecognitionResult_imageBuffer_set(this.swigCPtr, this, ImageBuffer.getCPtr(imageBuffer), imageBuffer);
    }

    public void setRecognitionResult(MapStringFloat mapStringFloat) {
        SmartScanJNI.ImageRecognitionResult_recognitionResult_set(this.swigCPtr, this, MapStringFloat.getCPtr(mapStringFloat), mapStringFloat);
    }

    public ImageRecognitionResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
