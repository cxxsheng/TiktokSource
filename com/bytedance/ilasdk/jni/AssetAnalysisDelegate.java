package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AssetAnalysisDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public AssetAnalysisDelegate() {
        this(ILASDKDouyinJNI.new_AssetAnalysisDelegate(), true);
        ILASDKDouyinJNI.AssetAnalysisDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.AssetAnalysisDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.AssetAnalysisDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_AssetAnalysisDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AssetAnalysisDelegate assetAnalysisDelegate) {
        if (assetAnalysisDelegate == null) {
            return 0L;
        }
        return assetAnalysisDelegate.swigCPtr;
    }

    public AssetSourceType ReadSourceType(String str) {
        long jAssetAnalysisDelegate_ReadSourceTypeSwigExplicitAssetAnalysisDelegate;
        if (getClass() == AssetAnalysisDelegate.class) {
            jAssetAnalysisDelegate_ReadSourceTypeSwigExplicitAssetAnalysisDelegate = ILASDKDouyinJNI.AssetAnalysisDelegate_ReadSourceType(this.swigCPtr, this, str);
        } else {
            jAssetAnalysisDelegate_ReadSourceTypeSwigExplicitAssetAnalysisDelegate = ILASDKDouyinJNI.AssetAnalysisDelegate_ReadSourceTypeSwigExplicitAssetAnalysisDelegate(this.swigCPtr, this, str);
        }
        if (jAssetAnalysisDelegate_ReadSourceTypeSwigExplicitAssetAnalysisDelegate == 0) {
            return null;
        }
        return new AssetSourceType(jAssetAnalysisDelegate_ReadSourceTypeSwigExplicitAssetAnalysisDelegate, true);
    }

    public AssetAnalysisDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
