package com.ss.android.ugc.aweme.enterprise.downloadlist.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MGetCertificateTaskInfoResponse implements Serializable {

    @SerializedName("download_infos")
    public final List<CertificateTaskStruct> downloadInfos;

    public final MGetCertificateTaskInfoResponse copy(List<CertificateTaskStruct> list) {
        return new MGetCertificateTaskInfoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MGetCertificateTaskInfoResponse) && Intrinsics.areEqual(this.downloadInfos, ((MGetCertificateTaskInfoResponse) obj).downloadInfos);
    }

    public int hashCode() {
        List<CertificateTaskStruct> list = this.downloadInfos;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MGetCertificateTaskInfoResponse(downloadInfos=");
        sb.append(this.downloadInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CertificateTaskStruct> getDownloadInfos() {
        return this.downloadInfos;
    }

    public MGetCertificateTaskInfoResponse() {
        this(null);
    }

    public MGetCertificateTaskInfoResponse(List<CertificateTaskStruct> list) {
        this.downloadInfos = list;
    }
}
