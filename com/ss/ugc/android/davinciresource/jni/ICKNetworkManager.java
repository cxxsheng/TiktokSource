package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class ICKNetworkManager {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ICKNetworkManager() {
        this(CKResourceJniJNI.new_ICKNetworkManager(), true);
        CKResourceJniJNI.ICKNetworkManager_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        CKResourceJniJNI.ICKNetworkManager_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        CKResourceJniJNI.ICKNetworkManager_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_ICKNetworkManager(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ICKNetworkManager iCKNetworkManager) {
        if (iCKNetworkManager == null) {
            return 0L;
        }
        return iCKNetworkManager.swigCPtr;
    }

    public void cancel(CKDownloadInfo cKDownloadInfo) {
        CKResourceJniJNI.ICKNetworkManager_cancel(this.swigCPtr, this, CKDownloadInfo.getCPtr(cKDownloadInfo), cKDownloadInfo);
    }

    public void pause(CKDownloadInfo cKDownloadInfo) {
        CKResourceJniJNI.ICKNetworkManager_pause(this.swigCPtr, this, CKDownloadInfo.getCPtr(cKDownloadInfo), cKDownloadInfo);
    }

    public ICKNetworkManager(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void downloadFile(CKDownloadInfo cKDownloadInfo, CKDownloadCallback cKDownloadCallback) {
        CKResourceJniJNI.ICKNetworkManager_downloadFile(this.swigCPtr, this, CKDownloadInfo.getCPtr(cKDownloadInfo), cKDownloadInfo, CKDownloadCallback.getCPtr(cKDownloadCallback), cKDownloadCallback);
    }

    public void requestForJson(CKHttpRequest cKHttpRequest, CKRequestCallback cKRequestCallback) {
        CKResourceJniJNI.ICKNetworkManager_requestForJson(this.swigCPtr, this, CKHttpRequest.getCPtr(cKHttpRequest), cKHttpRequest, CKRequestCallback.getCPtr(cKRequestCallback), cKRequestCallback);
    }
}
