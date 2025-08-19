package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SplitTextItem {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public SplitTextItem() {
        this(ILASDKDouyinJNI.new_SplitTextItem(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SplitTextItem(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringVectorVector getWords() {
        long jSplitTextItem_words_get = ILASDKDouyinJNI.SplitTextItem_words_get(this.swigCPtr, this);
        if (jSplitTextItem_words_get == 0) {
            return null;
        }
        return new StringVectorVector(jSplitTextItem_words_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SplitTextItem splitTextItem) {
        if (splitTextItem == null) {
            return 0L;
        }
        return splitTextItem.swigCPtr;
    }

    public void setWords(StringVectorVector stringVectorVector) {
        ILASDKDouyinJNI.SplitTextItem_words_set(this.swigCPtr, this, StringVectorVector.getCPtr(stringVectorVector), stringVectorVector);
    }

    public SplitTextItem(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
