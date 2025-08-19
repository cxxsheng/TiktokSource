package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SplitTextResponse extends ResponseBody {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public void finalize() {
        delete();
    }

    public SplitTextResponse() {
        this(ILASDKDouyinJNI.new_SplitTextResponse(), true);
    }

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_SplitTextResponse(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public SplitTextItemVector getWordsList() {
        long jSplitTextResponse_wordsList_get = ILASDKDouyinJNI.SplitTextResponse_wordsList_get(this.swigCPtr, this);
        if (jSplitTextResponse_wordsList_get == 0) {
            return null;
        }
        return new SplitTextItemVector(jSplitTextResponse_wordsList_get, false);
    }

    public static long getCPtr(SplitTextResponse splitTextResponse) {
        if (splitTextResponse == null) {
            return 0L;
        }
        return splitTextResponse.swigCPtr;
    }

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setWordsList(SplitTextItemVector splitTextItemVector) {
        ILASDKDouyinJNI.SplitTextResponse_wordsList_set(this.swigCPtr, this, SplitTextItemVector.getCPtr(splitTextItemVector), splitTextItemVector);
    }

    public SplitTextResponse(long j, boolean z) {
        super(ILASDKDouyinJNI.SplitTextResponse_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
