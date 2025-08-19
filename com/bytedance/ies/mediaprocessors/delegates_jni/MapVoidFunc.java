package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class MapVoidFunc {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public MapVoidFunc() {
        this(MediaDelegatesJNI.new_MapVoidFunc(), true);
        MediaDelegatesJNI.MapVoidFunc_director_connect(this, this.swigCPtr, true, true);
    }

    public MapStrStr getStringMap() {
        return new MapStrStr(MediaDelegatesJNI.MapVoidFunc_getStringMap(this.swigCPtr, this));
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.MapVoidFunc_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.MapVoidFunc_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_MapVoidFunc(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(MapVoidFunc mapVoidFunc) {
        if (mapVoidFunc == null) {
            return 0L;
        }
        return mapVoidFunc.swigCPtr;
    }

    public MapVoidFunc(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
