package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ImageTags {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getStickerId() {
        return SmartScanJNI.ImageTags_stickerId_get(this.swigCPtr, this);
    }

    public ImageTags() {
        this(SmartScanJNI.new_ImageTags(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ImageTags(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ListRecognizeResult getTagList() {
        long jImageTags_tagList_get = SmartScanJNI.ImageTags_tagList_get(this.swigCPtr, this);
        if (jImageTags_tagList_get == 0) {
            return null;
        }
        return new ListRecognizeResult(jImageTags_tagList_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ImageTags imageTags) {
        if (imageTags == null) {
            return 0L;
        }
        return imageTags.swigCPtr;
    }

    public void setStickerId(String str) {
        SmartScanJNI.ImageTags_stickerId_set(this.swigCPtr, this, str);
    }

    public void setTagList(ListRecognizeResult listRecognizeResult) {
        SmartScanJNI.ImageTags_tagList_set(this.swigCPtr, this, ListRecognizeResult.getCPtr(listRecognizeResult), listRecognizeResult);
    }

    public ImageTags(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
