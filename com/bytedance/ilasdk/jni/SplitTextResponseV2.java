package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SplitTextResponseV2 extends ResponseBody {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public void finalize() {
        delete();
    }

    public SplitTextResponseV2() {
        this(ILASDKDouyinJNI.new_SplitTextResponseV2(), true);
    }

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_SplitTextResponseV2(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public StringVector getDates_() {
        long jSplitTextResponseV2_dates__get = ILASDKDouyinJNI.SplitTextResponseV2_dates__get(this.swigCPtr, this);
        if (jSplitTextResponseV2_dates__get == 0) {
            return null;
        }
        return new StringVector(jSplitTextResponseV2_dates__get, false);
    }

    public StringVector getFunctions_() {
        long jSplitTextResponseV2_functions__get = ILASDKDouyinJNI.SplitTextResponseV2_functions__get(this.swigCPtr, this);
        if (jSplitTextResponseV2_functions__get == 0) {
            return null;
        }
        return new StringVector(jSplitTextResponseV2_functions__get, false);
    }

    public StringVector getKeywords_() {
        long jSplitTextResponseV2_keywords__get = ILASDKDouyinJNI.SplitTextResponseV2_keywords__get(this.swigCPtr, this);
        if (jSplitTextResponseV2_keywords__get == 0) {
            return null;
        }
        return new StringVector(jSplitTextResponseV2_keywords__get, false);
    }

    public StringVector getLocations_() {
        long jSplitTextResponseV2_locations__get = ILASDKDouyinJNI.SplitTextResponseV2_locations__get(this.swigCPtr, this);
        if (jSplitTextResponseV2_locations__get == 0) {
            return null;
        }
        return new StringVector(jSplitTextResponseV2_locations__get, false);
    }

    public ILATagsResponseVector getTarget_tags_() {
        long jSplitTextResponseV2_target_tags__get = ILASDKDouyinJNI.SplitTextResponseV2_target_tags__get(this.swigCPtr, this);
        if (jSplitTextResponseV2_target_tags__get == 0) {
            return null;
        }
        return new ILATagsResponseVector(jSplitTextResponseV2_target_tags__get, false);
    }

    public static long getCPtr(SplitTextResponseV2 splitTextResponseV2) {
        if (splitTextResponseV2 == null) {
            return 0L;
        }
        return splitTextResponseV2.swigCPtr;
    }

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setDates_(StringVector stringVector) {
        ILASDKDouyinJNI.SplitTextResponseV2_dates__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setFunctions_(StringVector stringVector) {
        ILASDKDouyinJNI.SplitTextResponseV2_functions__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setKeywords_(StringVector stringVector) {
        ILASDKDouyinJNI.SplitTextResponseV2_keywords__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setLocations_(StringVector stringVector) {
        ILASDKDouyinJNI.SplitTextResponseV2_locations__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setTarget_tags_(ILATagsResponseVector iLATagsResponseVector) {
        ILASDKDouyinJNI.SplitTextResponseV2_target_tags__set(this.swigCPtr, this, ILATagsResponseVector.getCPtr(iLATagsResponseVector), iLATagsResponseVector);
    }

    public SplitTextResponseV2(long j, boolean z) {
        super(ILASDKDouyinJNI.SplitTextResponseV2_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
