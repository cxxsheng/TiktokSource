package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SplitTextRequestV2 extends RequestParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public void finalize() {
        delete();
    }

    public String getAlgorithms_() {
        return ILASDKDouyinJNI.SplitTextRequestV2_algorithms__get(this.swigCPtr, this);
    }

    public int getExclude_subjective_() {
        return ILASDKDouyinJNI.SplitTextRequestV2_exclude_subjective__get(this.swigCPtr, this);
    }

    public String getLocal_time_() {
        return ILASDKDouyinJNI.SplitTextRequestV2_local_time__get(this.swigCPtr, this);
    }

    public String getText_() {
        return ILASDKDouyinJNI.SplitTextRequestV2_text__get(this.swigCPtr, this);
    }

    public int getUse_gpt_() {
        return ILASDKDouyinJNI.SplitTextRequestV2_use_gpt__get(this.swigCPtr, this);
    }

    public SplitTextRequestV2() {
        this(ILASDKDouyinJNI.new_SplitTextRequestV2(), true);
    }

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_SplitTextRequestV2(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(SplitTextRequestV2 splitTextRequestV2) {
        if (splitTextRequestV2 == null) {
            return 0L;
        }
        return splitTextRequestV2.swigCPtr;
    }

    public void setAlgorithms_(String str) {
        ILASDKDouyinJNI.SplitTextRequestV2_algorithms__set(this.swigCPtr, this, str);
    }

    public void setExclude_subjective_(int i) {
        ILASDKDouyinJNI.SplitTextRequestV2_exclude_subjective__set(this.swigCPtr, this, i);
    }

    public void setLocal_time_(String str) {
        ILASDKDouyinJNI.SplitTextRequestV2_local_time__set(this.swigCPtr, this, str);
    }

    public void setText_(String str) {
        ILASDKDouyinJNI.SplitTextRequestV2_text__set(this.swigCPtr, this, str);
    }

    public void setUse_gpt_(int i) {
        ILASDKDouyinJNI.SplitTextRequestV2_use_gpt__set(this.swigCPtr, this, i);
    }

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public SplitTextRequestV2(long j, boolean z) {
        super(ILASDKDouyinJNI.SplitTextRequestV2_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
