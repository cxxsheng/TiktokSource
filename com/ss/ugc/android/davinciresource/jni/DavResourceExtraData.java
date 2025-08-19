package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class DavResourceExtraData {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getJsonData() {
        return DavinciResourceJniJNI.DavResourceExtraData_jsonData_get(this.swigCPtr, this);
    }

    public DavResourceExtraData() {
        this(DavinciResourceJniJNI.new_DavResourceExtraData(), true);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DavResourceExtraData m1037clone() {
        return new DavResourceExtraData(DavinciResourceJniJNI.DavResourceExtraData_clone(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_DavResourceExtraData(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public MapStringString getExtraMap() {
        long jDavResourceExtraData_extraMap_get = DavinciResourceJniJNI.DavResourceExtraData_extraMap_get(this.swigCPtr, this);
        if (jDavResourceExtraData_extraMap_get == 0) {
            return null;
        }
        return new MapStringString(jDavResourceExtraData_extraMap_get, false);
    }

    public static long getCPtr(DavResourceExtraData davResourceExtraData) {
        if (davResourceExtraData == null) {
            return 0L;
        }
        return davResourceExtraData.swigCPtr;
    }

    public void setJsonData(String str) {
        DavinciResourceJniJNI.DavResourceExtraData_jsonData_set(this.swigCPtr, this, str);
    }

    public void setExtraMap(MapStringString mapStringString) {
        DavinciResourceJniJNI.DavResourceExtraData_extraMap_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public static long swigRelease(DavResourceExtraData davResourceExtraData) {
        if (davResourceExtraData != null) {
            if (davResourceExtraData.swigCMemOwn) {
                long j = davResourceExtraData.swigCPtr;
                davResourceExtraData.swigCMemOwn = false;
                davResourceExtraData.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public DavResourceExtraData(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
