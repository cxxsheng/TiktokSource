package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class NetworkDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NetworkDelegate() {
        this(ILASDKDouyinJNI.new_NetworkDelegate(), true);
        ILASDKDouyinJNI.NetworkDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.NetworkDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.NetworkDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_NetworkDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NetworkDelegate networkDelegate) {
        if (networkDelegate == null) {
            return 0L;
        }
        return networkDelegate.swigCPtr;
    }

    public LocationResponse RequestParseLocation(ParseLocationRequest parseLocationRequest) {
        long jNetworkDelegate_RequestParseLocation = ILASDKDouyinJNI.NetworkDelegate_RequestParseLocation(this.swigCPtr, this, ParseLocationRequest.getCPtr(parseLocationRequest), parseLocationRequest);
        if (jNetworkDelegate_RequestParseLocation == 0) {
            return null;
        }
        return new LocationResponse(jNetworkDelegate_RequestParseLocation, true);
    }

    public SplitTextResponse requestSpiltText(SplitTextRequest splitTextRequest) {
        long jNetworkDelegate_requestSpiltText = ILASDKDouyinJNI.NetworkDelegate_requestSpiltText(this.swigCPtr, this, SplitTextRequest.getCPtr(splitTextRequest), splitTextRequest);
        if (jNetworkDelegate_requestSpiltText == 0) {
            return null;
        }
        return new SplitTextResponse(jNetworkDelegate_requestSpiltText, true);
    }

    public SplitTextResponseV2 requestSpiltTextV2(SplitTextRequestV2 splitTextRequestV2) {
        long jNetworkDelegate_requestSpiltTextV2 = ILASDKDouyinJNI.NetworkDelegate_requestSpiltTextV2(this.swigCPtr, this, SplitTextRequestV2.getCPtr(splitTextRequestV2), splitTextRequestV2);
        if (jNetworkDelegate_requestSpiltTextV2 == 0) {
            return null;
        }
        return new SplitTextResponseV2(jNetworkDelegate_requestSpiltTextV2, true);
    }

    public NetworkDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
