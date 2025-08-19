package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEInfoStickerBufferCallbackWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEInfoStickerBufferCallbackWrapper() {
        this(NLEMediaPublicJniJNI.new_NLEInfoStickerBufferCallbackWrapper(), true);
        NLEMediaPublicJniJNI.NLEInfoStickerBufferCallbackWrapper_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaPublicJniJNI.NLEInfoStickerBufferCallbackWrapper_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaPublicJniJNI.NLEInfoStickerBufferCallbackWrapper_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaPublicJniJNI.delete_NLEInfoStickerBufferCallbackWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEInfoStickerBufferCallbackWrapper nLEInfoStickerBufferCallbackWrapper) {
        if (nLEInfoStickerBufferCallbackWrapper == null) {
            return 0L;
        }
        return nLEInfoStickerBufferCallbackWrapper.swigCPtr;
    }

    public Object onGetBuffer(String str) {
        return NLEMediaPublicJniJNI.NLEInfoStickerBufferCallbackWrapper_onGetBuffer(this.swigCPtr, this, str);
    }

    public NLEInfoStickerBufferCallbackWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
