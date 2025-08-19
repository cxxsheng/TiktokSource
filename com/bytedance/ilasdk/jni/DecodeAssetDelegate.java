package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class DecodeAssetDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public DecodeAssetDelegate() {
        this(ILASDKDouyinJNI.new_DecodeAssetDelegate(), true);
        ILASDKDouyinJNI.DecodeAssetDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.DecodeAssetDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.DecodeAssetDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_DecodeAssetDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(DecodeAssetDelegate decodeAssetDelegate) {
        if (decodeAssetDelegate == null) {
            return 0L;
        }
        return decodeAssetDelegate.swigCPtr;
    }

    public DecodeAssetDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public DecodeImageBufferVector DecodeAsset(String str, String str2, AssetMediaType assetMediaType, LongVector longVector, LongVector longVector2, int i, int i2, boolean z) {
        return new DecodeImageBufferVector(ILASDKDouyinJNI.DecodeAssetDelegate_DecodeAsset(this.swigCPtr, this, str, str2, assetMediaType.swigValue(), LongVector.getCPtr(longVector), longVector, LongVector.getCPtr(longVector2), longVector2, i, i2, z), true);
    }
}
