package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEInfoStickerSetParamProfileCallbackWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEInfoStickerSetParamProfileCallbackWrapper() {
        this(NLEMediaPublicJniJNI.new_NLEInfoStickerSetParamProfileCallbackWrapper(), true);
        NLEMediaPublicJniJNI.NLEInfoStickerSetParamProfileCallbackWrapper_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaPublicJniJNI.NLEInfoStickerSetParamProfileCallbackWrapper_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaPublicJniJNI.NLEInfoStickerSetParamProfileCallbackWrapper_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaPublicJniJNI.delete_NLEInfoStickerSetParamProfileCallbackWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEInfoStickerSetParamProfileCallbackWrapper nLEInfoStickerSetParamProfileCallbackWrapper) {
        if (nLEInfoStickerSetParamProfileCallbackWrapper == null) {
            return 0L;
        }
        return nLEInfoStickerSetParamProfileCallbackWrapper.swigCPtr;
    }

    public NLEInfoStickerSetParamProfileCallbackWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onDisplayDone(int i, int i2, float f, float f2, float f3) {
        NLEMediaPublicJniJNI.NLEInfoStickerSetParamProfileCallbackWrapper_onDisplayDone(this.swigCPtr, this, i, i2, f, f2, f3);
    }
}
