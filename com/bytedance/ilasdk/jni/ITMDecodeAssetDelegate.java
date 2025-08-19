package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ITMDecodeAssetDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ITMDecodeAssetDelegate() {
        this(ILAMaterialSDKJNI.new_ITMDecodeAssetDelegate(), true);
        ILAMaterialSDKJNI.ITMDecodeAssetDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ITMDecodeAssetDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ITMDecodeAssetDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ITMDecodeAssetDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ITMDecodeAssetDelegate iTMDecodeAssetDelegate) {
        if (iTMDecodeAssetDelegate == null) {
            return 0L;
        }
        return iTMDecodeAssetDelegate.swigCPtr;
    }

    public ITMDecodeAssetDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public DecodeImageBufferVector DecodeAsset(String str, String str2, AssetMediaType assetMediaType, LongVector longVector, LongVector longVector2, int i, int i2, boolean z) {
        long jITMDecodeAssetDelegate_DecodeAssetSwigExplicitITMDecodeAssetDelegate;
        if (getClass() == ITMDecodeAssetDelegate.class) {
            jITMDecodeAssetDelegate_DecodeAssetSwigExplicitITMDecodeAssetDelegate = ILAMaterialSDKJNI.ITMDecodeAssetDelegate_DecodeAsset(this.swigCPtr, this, str, str2, assetMediaType.swigValue(), LongVector.getCPtr(longVector), longVector, LongVector.getCPtr(longVector2), longVector2, i, i2, z);
        } else {
            jITMDecodeAssetDelegate_DecodeAssetSwigExplicitITMDecodeAssetDelegate = ILAMaterialSDKJNI.ITMDecodeAssetDelegate_DecodeAssetSwigExplicitITMDecodeAssetDelegate(this.swigCPtr, this, str, str2, assetMediaType.swigValue(), LongVector.getCPtr(longVector), longVector, LongVector.getCPtr(longVector2), longVector2, i, i2, z);
        }
        return new DecodeImageBufferVector(jITMDecodeAssetDelegate_DecodeAssetSwigExplicitITMDecodeAssetDelegate, true);
    }
}
