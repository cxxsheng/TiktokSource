package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKDownloadInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public long getDuration() {
        return CKResourceJniJNI.CKDownloadInfo_duration_get(this.swigCPtr, this);
    }

    public long getFileSize() {
        return CKResourceJniJNI.CKDownloadInfo_fileSize_get(this.swigCPtr, this);
    }

    public String getMd5() {
        return CKResourceJniJNI.CKDownloadInfo_md5_get(this.swigCPtr, this);
    }

    public String getSavePath() {
        return CKResourceJniJNI.CKDownloadInfo_savePath_get(this.swigCPtr, this);
    }

    public int getTimeout() {
        return CKResourceJniJNI.CKDownloadInfo_timeout_get(this.swigCPtr, this);
    }

    public String getUrl() {
        return CKResourceJniJNI.CKDownloadInfo_url_get(this.swigCPtr, this);
    }

    public String toString() {
        return CKResourceJniJNI.CKDownloadInfo_toString(this.swigCPtr, this);
    }

    public CKDownloadInfo() {
        this(CKResourceJniJNI.new_CKDownloadInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKDownloadInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public VecString getBackupUrls() {
        long jCKDownloadInfo_backupUrls_get = CKResourceJniJNI.CKDownloadInfo_backupUrls_get(this.swigCPtr, this);
        if (jCKDownloadInfo_backupUrls_get == 0) {
            return null;
        }
        return new VecString(jCKDownloadInfo_backupUrls_get, false);
    }

    public MapStringString getExtraMap() {
        long jCKDownloadInfo_extraMap_get = CKResourceJniJNI.CKDownloadInfo_extraMap_get(this.swigCPtr, this);
        if (jCKDownloadInfo_extraMap_get == 0) {
            return null;
        }
        return new MapStringString(jCKDownloadInfo_extraMap_get, false);
    }

    public MapStringString getHeaders() {
        long jCKDownloadInfo_headers_get = CKResourceJniJNI.CKDownloadInfo_headers_get(this.swigCPtr, this);
        if (jCKDownloadInfo_headers_get == 0) {
            return null;
        }
        return new MapStringString(jCKDownloadInfo_headers_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(CKDownloadInfo cKDownloadInfo) {
        if (cKDownloadInfo == null) {
            return 0L;
        }
        return cKDownloadInfo.swigCPtr;
    }

    public void setDuration(long j) {
        CKResourceJniJNI.CKDownloadInfo_duration_set(this.swigCPtr, this, j);
    }

    public void setFileSize(long j) {
        CKResourceJniJNI.CKDownloadInfo_fileSize_set(this.swigCPtr, this, j);
    }

    public void setMd5(String str) {
        CKResourceJniJNI.CKDownloadInfo_md5_set(this.swigCPtr, this, str);
    }

    public void setSavePath(String str) {
        CKResourceJniJNI.CKDownloadInfo_savePath_set(this.swigCPtr, this, str);
    }

    public void setTimeout(int i) {
        CKResourceJniJNI.CKDownloadInfo_timeout_set(this.swigCPtr, this, i);
    }

    public void setUrl(String str) {
        CKResourceJniJNI.CKDownloadInfo_url_set(this.swigCPtr, this, str);
    }

    public void setBackupUrls(VecString vecString) {
        CKResourceJniJNI.CKDownloadInfo_backupUrls_set(this.swigCPtr, this, VecString.getCPtr(vecString), vecString);
    }

    public void setExtraMap(MapStringString mapStringString) {
        CKResourceJniJNI.CKDownloadInfo_extraMap_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public void setHeaders(MapStringString mapStringString) {
        CKResourceJniJNI.CKDownloadInfo_headers_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public CKDownloadInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
