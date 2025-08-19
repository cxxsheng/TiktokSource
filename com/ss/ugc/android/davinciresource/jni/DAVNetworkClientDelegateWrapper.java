package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class DAVNetworkClientDelegateWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public DAVNetworkClientDelegateWrapper() {
        this(DavinciResourceJniJNI.new_DAVNetworkClientDelegateWrapper(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_DAVNetworkClientDelegateWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(DAVNetworkClientDelegateWrapper dAVNetworkClientDelegateWrapper) {
        if (dAVNetworkClientDelegateWrapper == null) {
            return 0L;
        }
        return dAVNetworkClientDelegateWrapper.swigCPtr;
    }

    public static void setHttpClientWrapper(IDAVHTTPClientDelegateWrapper iDAVHTTPClientDelegateWrapper) {
        DavinciResourceJniJNI.DAVNetworkClientDelegateWrapper_setHttpClientWrapper(IDAVHTTPClientDelegateWrapper.getCPtr(iDAVHTTPClientDelegateWrapper), iDAVHTTPClientDelegateWrapper);
    }

    public static long swigRelease(DAVNetworkClientDelegateWrapper dAVNetworkClientDelegateWrapper) {
        if (dAVNetworkClientDelegateWrapper != null) {
            if (dAVNetworkClientDelegateWrapper.swigCMemOwn) {
                long j = dAVNetworkClientDelegateWrapper.swigCPtr;
                dAVNetworkClientDelegateWrapper.swigCMemOwn = false;
                dAVNetworkClientDelegateWrapper.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public DAVNetworkClientDelegateWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
