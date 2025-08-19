package com.bytedance.ies.nle.editor_jni;

import java.util.HashMap;

/* loaded from: classes19.dex */
public class NLEInfoStickerGetBoundingBoxCallbackWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEInfoStickerGetBoundingBoxCallbackWrapper() {
        this(NLEMediaPublicJniJNI.new_NLEInfoStickerGetBoundingBoxCallbackWrapper(), true);
        NLEMediaPublicJniJNI.NLEInfoStickerGetBoundingBoxCallbackWrapper_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaPublicJniJNI.NLEInfoStickerGetBoundingBoxCallbackWrapper_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaPublicJniJNI.NLEInfoStickerGetBoundingBoxCallbackWrapper_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaPublicJniJNI.delete_NLEInfoStickerGetBoundingBoxCallbackWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEInfoStickerGetBoundingBoxCallbackWrapper nLEInfoStickerGetBoundingBoxCallbackWrapper) {
        if (nLEInfoStickerGetBoundingBoxCallbackWrapper == null) {
            return 0L;
        }
        return nLEInfoStickerGetBoundingBoxCallbackWrapper.swigCPtr;
    }

    public NLEInfoStickerGetBoundingBoxCallbackWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onResult(boolean z, int i, HashMap<String, NLERectF> map) {
        NLEMediaPublicJniJNI.NLEInfoStickerGetBoundingBoxCallbackWrapper_onResult__SWIG_1(this.swigCPtr, this, z, i, map);
    }

    public void onResult(boolean z, int i, float f, float f2, float f3, float f4) {
        NLEMediaPublicJniJNI.NLEInfoStickerGetBoundingBoxCallbackWrapper_onResult__SWIG_0(this.swigCPtr, this, z, i, f, f2, f3, f4);
    }
}
