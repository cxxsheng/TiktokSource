package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AOIItem {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAddress_() {
        return ILASDKDouyinJNI.AOIItem_address__get(this.swigCPtr, this);
    }

    public String getArea_() {
        return ILASDKDouyinJNI.AOIItem_area__get(this.swigCPtr, this);
    }

    public String getAweme_id_() {
        return ILASDKDouyinJNI.AOIItem_aweme_id__get(this.swigCPtr, this);
    }

    public int getDistance_() {
        return ILASDKDouyinJNI.AOIItem_distance__get(this.swigCPtr, this);
    }

    public String getId_() {
        return ILASDKDouyinJNI.AOIItem_id__get(this.swigCPtr, this);
    }

    public String getLocation_() {
        return ILASDKDouyinJNI.AOIItem_location__get(this.swigCPtr, this);
    }

    public String getName_() {
        return ILASDKDouyinJNI.AOIItem_name__get(this.swigCPtr, this);
    }

    public String getSid_() {
        return ILASDKDouyinJNI.AOIItem_sid__get(this.swigCPtr, this);
    }

    public String getTypecode_() {
        return ILASDKDouyinJNI.AOIItem_typecode__get(this.swigCPtr, this);
    }

    public AOIItem() {
        this(ILASDKDouyinJNI.new_AOIItem(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_AOIItem(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AOIItem aOIItem) {
        if (aOIItem == null) {
            return 0L;
        }
        return aOIItem.swigCPtr;
    }

    public void setAddress_(String str) {
        ILASDKDouyinJNI.AOIItem_address__set(this.swigCPtr, this, str);
    }

    public void setArea_(String str) {
        ILASDKDouyinJNI.AOIItem_area__set(this.swigCPtr, this, str);
    }

    public void setAweme_id_(String str) {
        ILASDKDouyinJNI.AOIItem_aweme_id__set(this.swigCPtr, this, str);
    }

    public void setDistance_(int i) {
        ILASDKDouyinJNI.AOIItem_distance__set(this.swigCPtr, this, i);
    }

    public void setId_(String str) {
        ILASDKDouyinJNI.AOIItem_id__set(this.swigCPtr, this, str);
    }

    public void setLocation_(String str) {
        ILASDKDouyinJNI.AOIItem_location__set(this.swigCPtr, this, str);
    }

    public void setName_(String str) {
        ILASDKDouyinJNI.AOIItem_name__set(this.swigCPtr, this, str);
    }

    public void setSid_(String str) {
        ILASDKDouyinJNI.AOIItem_sid__set(this.swigCPtr, this, str);
    }

    public void setTypecode_(String str) {
        ILASDKDouyinJNI.AOIItem_typecode__set(this.swigCPtr, this, str);
    }

    public AOIItem(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
