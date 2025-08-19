package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Location {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public Location() {
        this(ILASDKDouyinJNI.new_Location(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_Location(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public Item getCity_() {
        long jLocation_city__get = ILASDKDouyinJNI.Location_city__get(this.swigCPtr, this);
        if (jLocation_city__get == 0) {
            return null;
        }
        return new Item(jLocation_city__get, true);
    }

    public Item getContinent_() {
        long jLocation_continent__get = ILASDKDouyinJNI.Location_continent__get(this.swigCPtr, this);
        if (jLocation_continent__get == 0) {
            return null;
        }
        return new Item(jLocation_continent__get, true);
    }

    public Item getCountry_() {
        long jLocation_country__get = ILASDKDouyinJNI.Location_country__get(this.swigCPtr, this);
        if (jLocation_country__get == 0) {
            return null;
        }
        return new Item(jLocation_country__get, true);
    }

    public Item getDistrict_() {
        long jLocation_district__get = ILASDKDouyinJNI.Location_district__get(this.swigCPtr, this);
        if (jLocation_district__get == 0) {
            return null;
        }
        return new Item(jLocation_district__get, true);
    }

    public Item getPlace_() {
        long jLocation_place__get = ILASDKDouyinJNI.Location_place__get(this.swigCPtr, this);
        if (jLocation_place__get == 0) {
            return null;
        }
        return new Item(jLocation_place__get, true);
    }

    public Item getSubdivisions_() {
        long jLocation_subdivisions__get = ILASDKDouyinJNI.Location_subdivisions__get(this.swigCPtr, this);
        if (jLocation_subdivisions__get == 0) {
            return null;
        }
        return new Item(jLocation_subdivisions__get, true);
    }

    public Item getTown_() {
        long jLocation_town__get = ILASDKDouyinJNI.Location_town__get(this.swigCPtr, this);
        if (jLocation_town__get == 0) {
            return null;
        }
        return new Item(jLocation_town__get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Location location) {
        if (location == null) {
            return 0L;
        }
        return location.swigCPtr;
    }

    public void setCity_(Item item) {
        ILASDKDouyinJNI.Location_city__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public void setContinent_(Item item) {
        ILASDKDouyinJNI.Location_continent__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public void setCountry_(Item item) {
        ILASDKDouyinJNI.Location_country__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public void setDistrict_(Item item) {
        ILASDKDouyinJNI.Location_district__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public void setPlace_(Item item) {
        ILASDKDouyinJNI.Location_place__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public void setSubdivisions_(Item item) {
        ILASDKDouyinJNI.Location_subdivisions__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public void setTown_(Item item) {
        ILASDKDouyinJNI.Location_town__set(this.swigCPtr, this, Item.getCPtr(item), item);
    }

    public Location(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
