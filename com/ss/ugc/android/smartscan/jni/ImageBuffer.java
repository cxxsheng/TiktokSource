package com.ss.ugc.android.smartscan.jni;

import java.math.BigInteger;

/* loaded from: classes49.dex */
public class ImageBuffer {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getHeight() {
        return SmartScanJNI.ImageBuffer_height_get(this.swigCPtr, this);
    }

    public BigInteger getLength() {
        return SmartScanJNI.ImageBuffer_length_get(this.swigCPtr, this);
    }

    public int getWidth() {
        return SmartScanJNI.ImageBuffer_width_get(this.swigCPtr, this);
    }

    public ImageBuffer() {
        this(SmartScanJNI.new_ImageBuffer(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ImageBuffer(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public SWIGTYPE_p_unsigned_char getData() {
        long jImageBuffer_data_get = SmartScanJNI.ImageBuffer_data_get(this.swigCPtr, this);
        if (jImageBuffer_data_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_unsigned_char(jImageBuffer_data_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ImageBuffer imageBuffer) {
        if (imageBuffer == null) {
            return 0L;
        }
        return imageBuffer.swigCPtr;
    }

    public void setHeight(int i) {
        SmartScanJNI.ImageBuffer_height_set(this.swigCPtr, this, i);
    }

    public void setLength(BigInteger bigInteger) {
        SmartScanJNI.ImageBuffer_length_set(this.swigCPtr, this, bigInteger);
    }

    public void setWidth(int i) {
        SmartScanJNI.ImageBuffer_width_set(this.swigCPtr, this, i);
    }

    public void setData(SWIGTYPE_p_unsigned_char sWIGTYPE_p_unsigned_char) {
        SmartScanJNI.ImageBuffer_data_set(this.swigCPtr, this, SWIGTYPE_p_unsigned_char.getCPtr(sWIGTYPE_p_unsigned_char));
    }

    public ImageBuffer(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
