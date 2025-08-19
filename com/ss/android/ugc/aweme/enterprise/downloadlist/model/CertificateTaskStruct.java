package com.ss.android.ugc.aweme.enterprise.downloadlist.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CertificateTaskStruct implements Serializable {

    @SerializedName("download_id")
    public String downloadId;

    @SerializedName("file_name")
    public String fileName;

    @SerializedName("file_url")
    public String fileUrl;

    @SerializedName("poll_time")
    public long pollTime;

    @SerializedName("status")
    public int status;

    public final CertificateTaskStruct copy(String downloadId, String fileName, long j, int i, String str) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new CertificateTaskStruct(downloadId, fileName, j, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CertificateTaskStruct)) {
            return false;
        }
        CertificateTaskStruct certificateTaskStruct = (CertificateTaskStruct) obj;
        return Intrinsics.areEqual(this.downloadId, certificateTaskStruct.downloadId) && Intrinsics.areEqual(this.fileName, certificateTaskStruct.fileName) && this.pollTime == certificateTaskStruct.pollTime && this.status == certificateTaskStruct.status && Intrinsics.areEqual(this.fileUrl, certificateTaskStruct.fileUrl);
    }

    public int hashCode() {
        int iHashCode = ((this.downloadId.hashCode() * 31) + this.fileName.hashCode()) * 31;
        long j = this.pollTime;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.status) * 31;
        String str = this.fileUrl;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertificateTaskStruct(downloadId=");
        sb.append(this.downloadId);
        sb.append(", fileName=");
        sb.append(this.fileName);
        sb.append(", pollTime=");
        sb.append(this.pollTime);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", fileUrl=");
        sb.append(this.fileUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDownloadId() {
        return this.downloadId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final long getPollTime() {
        return this.pollTime;
    }

    public final int getStatus() {
        return this.status;
    }

    public CertificateTaskStruct() {
        this("", "", 0L, 0, "");
    }

    public final void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public final void setPollTime(long j) {
        this.pollTime = j;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setDownloadId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadId = str;
    }

    public final void setFileName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileName = str;
    }

    public CertificateTaskStruct(String downloadId, String fileName, long j, int i, String str) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.downloadId = downloadId;
        this.fileName = fileName;
        this.pollTime = j;
        this.status = i;
        this.fileUrl = str;
    }
}
