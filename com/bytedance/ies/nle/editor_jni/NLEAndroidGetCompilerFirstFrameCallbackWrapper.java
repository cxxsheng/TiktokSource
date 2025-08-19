package com.bytedance.ies.nle.editor_jni;

import java.math.BigInteger;

/* loaded from: classes19.dex */
public class NLEAndroidGetCompilerFirstFrameCallbackWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEAndroidGetCompilerFirstFrameCallbackWrapper() {
        this(NLEMediaPublicJniJNI.new_NLEAndroidGetCompilerFirstFrameCallbackWrapper(), true);
        NLEMediaPublicJniJNI.NLEAndroidGetCompilerFirstFrameCallbackWrapper_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaPublicJniJNI.NLEAndroidGetCompilerFirstFrameCallbackWrapper_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaPublicJniJNI.NLEAndroidGetCompilerFirstFrameCallbackWrapper_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaPublicJniJNI.delete_NLEAndroidGetCompilerFirstFrameCallbackWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEAndroidGetCompilerFirstFrameCallbackWrapper nLEAndroidGetCompilerFirstFrameCallbackWrapper) {
        if (nLEAndroidGetCompilerFirstFrameCallbackWrapper == null) {
            return 0L;
        }
        return nLEAndroidGetCompilerFirstFrameCallbackWrapper.swigCPtr;
    }

    public NLEAndroidGetCompilerFirstFrameCallbackWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int onCompileFirstFrameGetFrameCalled(int i, byte[] bArr, int i2, int i3, BigInteger bigInteger) {
        return NLEMediaPublicJniJNI.NLEAndroidGetCompilerFirstFrameCallbackWrapper_onCompileFirstFrameGetFrameCalled(this.swigCPtr, this, i, bArr, i2, i3, bigInteger);
    }
}
