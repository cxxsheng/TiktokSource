package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class MomentAddrItem {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public MomentAddrItem() {
        this(ILASDKDouyinJNI.new_MomentAddrItem(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentAddrItem(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringVector getExclude_city_() {
        long jMomentAddrItem_exclude_city__get = ILASDKDouyinJNI.MomentAddrItem_exclude_city__get(this.swigCPtr, this);
        if (jMomentAddrItem_exclude_city__get == 0) {
            return null;
        }
        return new StringVector(jMomentAddrItem_exclude_city__get, false);
    }

    public StringVector getInclude_city_() {
        long jMomentAddrItem_include_city__get = ILASDKDouyinJNI.MomentAddrItem_include_city__get(this.swigCPtr, this);
        if (jMomentAddrItem_include_city__get == 0) {
            return null;
        }
        return new StringVector(jMomentAddrItem_include_city__get, false);
    }

    public static long getCPtr(MomentAddrItem momentAddrItem) {
        if (momentAddrItem == null) {
            return 0L;
        }
        return momentAddrItem.swigCPtr;
    }

    public void setExclude_city_(StringVector stringVector) {
        ILASDKDouyinJNI.MomentAddrItem_exclude_city__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setInclude_city_(StringVector stringVector) {
        ILASDKDouyinJNI.MomentAddrItem_include_city__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public static long swigRelease(MomentAddrItem momentAddrItem) {
        if (momentAddrItem != null) {
            if (momentAddrItem.swigCMemOwn) {
                long j = momentAddrItem.swigCPtr;
                momentAddrItem.swigCMemOwn = false;
                momentAddrItem.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public MomentAddrItem(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
