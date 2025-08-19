package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEImageResourceHandler {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEImageResourceHandler() {
        this(NLEMediaJniJNI.new_NLEImageResourceHandler(), true);
        NLEMediaJniJNI.NLEImageResourceHandler_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaJniJNI.NLEImageResourceHandler_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaJniJNI.NLEImageResourceHandler_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEImageResourceHandler(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEImageResourceHandler nLEImageResourceHandler) {
        if (nLEImageResourceHandler == null) {
            return 0L;
        }
        return nLEImageResourceHandler.swigCPtr;
    }

    public String GetResource(NLEResourceNode nLEResourceNode) {
        return NLEMediaJniJNI.NLEImageResourceHandler_GetResource(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public NLEImageResourceHandler(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
