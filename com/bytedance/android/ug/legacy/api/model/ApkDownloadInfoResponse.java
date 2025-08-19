package com.bytedance.android.ug.legacy.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ApkDownloadInfoResponse extends BaseResponse {

    @SerializedName("version")
    public final String a;

    @SerializedName("download_link")
    public final String b;

    @SerializedName("forcr_update")
    public final Boolean c;

    @SerializedName("md5")
    public final String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApkDownloadInfoResponse)) {
            return false;
        }
        ApkDownloadInfoResponse apkDownloadInfoResponse = (ApkDownloadInfoResponse) obj;
        return Intrinsics.areEqual(this.a, apkDownloadInfoResponse.a) && Intrinsics.areEqual(this.b, apkDownloadInfoResponse.b) && Intrinsics.areEqual(this.c, apkDownloadInfoResponse.c) && Intrinsics.areEqual(this.d, apkDownloadInfoResponse.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApkDownloadInfoResponse(version=");
        sb.append(this.a);
        sb.append(", downloadLink=");
        sb.append(this.b);
        sb.append(", forcrUpdate=");
        sb.append(this.c);
        sb.append(", md5=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ApkDownloadInfoResponse() {
        this(null, null, null, null);
    }

    public ApkDownloadInfoResponse(String str, String str2, Boolean bool, String str3) {
        this.a = str;
        this.b = str2;
        this.c = bool;
        this.d = str3;
    }
}
