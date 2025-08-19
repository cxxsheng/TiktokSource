package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class INetworkDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INetworkDelegate() {
        this(MediaDelegatesJNI.new_INetworkDelegate(), true);
        MediaDelegatesJNI.INetworkDelegate_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.INetworkDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.INetworkDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_INetworkDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INetworkDelegate iNetworkDelegate) {
        if (iNetworkDelegate == null) {
            return 0L;
        }
        return iNetworkDelegate.swigCPtr;
    }

    public void cancel(long j) {
        MediaDelegatesJNI.INetworkDelegate_cancel(this.swigCPtr, this, j);
    }

    public void request(RequestParams requestParams) {
        long j;
        long j2 = this.swigCPtr;
        if (requestParams == null) {
            j = 0;
        } else {
            j = requestParams.LIZ;
        }
        MediaDelegatesJNI.INetworkDelegate_request__SWIG_1(j2, this, j, requestParams);
    }

    public INetworkDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public void request(RequestParams requestParams, RequestCallBack requestCallBack) {
        long j;
        long j2 = this.swigCPtr;
        if (requestParams == null) {
            j = 0;
        } else {
            j = requestParams.LIZ;
        }
        MediaDelegatesJNI.INetworkDelegate_request__SWIG_0(j2, this, j, requestParams, RequestCallBack.getCPtr(requestCallBack), requestCallBack);
    }
}
