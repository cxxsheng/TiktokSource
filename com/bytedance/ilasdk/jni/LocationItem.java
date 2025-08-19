package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class LocationItem {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsci_name_() {
        return ILAMaterialSDKJNI.LocationItem_asci_name__get(this.swigCPtr, this);
    }

    public int getDistance_() {
        return ILAMaterialSDKJNI.LocationItem_distance__get(this.swigCPtr, this);
    }

    public String getId_() {
        return ILAMaterialSDKJNI.LocationItem_id__get(this.swigCPtr, this);
    }

    public String getLocal_id_() {
        return ILAMaterialSDKJNI.LocationItem_local_id__get(this.swigCPtr, this);
    }

    public String getName_() {
        return ILAMaterialSDKJNI.LocationItem_name__get(this.swigCPtr, this);
    }

    public int getType_() {
        return ILAMaterialSDKJNI.LocationItem_type__get(this.swigCPtr, this);
    }

    public String getType_code_() {
        return ILAMaterialSDKJNI.LocationItem_type_code__get(this.swigCPtr, this);
    }

    public LocationItem() {
        this(ILAMaterialSDKJNI.new_LocationItem(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_LocationItem(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(LocationItem locationItem) {
        if (locationItem == null) {
            return 0L;
        }
        return locationItem.swigCPtr;
    }

    public void setAsci_name_(String str) {
        ILAMaterialSDKJNI.LocationItem_asci_name__set(this.swigCPtr, this, str);
    }

    public void setDistance_(int i) {
        ILAMaterialSDKJNI.LocationItem_distance__set(this.swigCPtr, this, i);
    }

    public void setId_(String str) {
        ILAMaterialSDKJNI.LocationItem_id__set(this.swigCPtr, this, str);
    }

    public void setLocal_id_(String str) {
        ILAMaterialSDKJNI.LocationItem_local_id__set(this.swigCPtr, this, str);
    }

    public void setName_(String str) {
        ILAMaterialSDKJNI.LocationItem_name__set(this.swigCPtr, this, str);
    }

    public void setType_(int i) {
        ILAMaterialSDKJNI.LocationItem_type__set(this.swigCPtr, this, i);
    }

    public void setType_code_(String str) {
        ILAMaterialSDKJNI.LocationItem_type_code__set(this.swigCPtr, this, str);
    }

    public LocationItem(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
