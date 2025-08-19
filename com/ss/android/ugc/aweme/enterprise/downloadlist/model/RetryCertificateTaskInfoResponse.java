package com.ss.android.ugc.aweme.enterprise.downloadlist.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RetryCertificateTaskInfoResponse implements Serializable {

    @SerializedName("download_info")
    public final CertificateTaskStruct downloadInfo;

    public final RetryCertificateTaskInfoResponse copy(CertificateTaskStruct certificateTaskStruct) {
        return new RetryCertificateTaskInfoResponse(certificateTaskStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RetryCertificateTaskInfoResponse) && Intrinsics.areEqual(this.downloadInfo, ((RetryCertificateTaskInfoResponse) obj).downloadInfo);
    }

    public int hashCode() {
        CertificateTaskStruct certificateTaskStruct = this.downloadInfo;
        if (certificateTaskStruct == null) {
            return 0;
        }
        return certificateTaskStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryCertificateTaskInfoResponse(downloadInfo=");
        sb.append(this.downloadInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CertificateTaskStruct getDownloadInfo() {
        return this.downloadInfo;
    }

    public RetryCertificateTaskInfoResponse() {
        this(null);
    }

    public RetryCertificateTaskInfoResponse(CertificateTaskStruct certificateTaskStruct) {
        this.downloadInfo = certificateTaskStruct;
    }
}
