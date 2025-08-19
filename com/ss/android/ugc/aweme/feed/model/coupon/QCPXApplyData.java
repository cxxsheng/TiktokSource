package com.ss.android.ugc.aweme.feed.model.coupon;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class QCPXApplyData implements Serializable, Parcelable {
    public static final Parcelable.Creator<QCPXApplyData> CREATOR = new C445510HSg(QCPXApplyData.class);

    @SerializedName("host")
    public final String requestHost;

    @SerializedName("method")
    public final String requestMethod;

    @SerializedName("params")
    public final String requestParams;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String requestPath;

    @SerializedName("full_path")
    public final String requestUrl;

    public final QCPXApplyData copy(String str, String str2, String str3, String str4, String str5) {
        return new QCPXApplyData(str, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QCPXApplyData)) {
            return false;
        }
        QCPXApplyData qCPXApplyData = (QCPXApplyData) obj;
        return Intrinsics.areEqual(this.requestHost, qCPXApplyData.requestHost) && Intrinsics.areEqual(this.requestPath, qCPXApplyData.requestPath) && Intrinsics.areEqual(this.requestUrl, qCPXApplyData.requestUrl) && Intrinsics.areEqual(this.requestMethod, qCPXApplyData.requestMethod) && Intrinsics.areEqual(this.requestParams, qCPXApplyData.requestParams);
    }

    public int hashCode() {
        String str = this.requestHost;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.requestUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.requestMethod;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.requestParams;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QCPXApplyData(requestHost=");
        sb.append(this.requestHost);
        sb.append(", requestPath=");
        sb.append(this.requestPath);
        sb.append(", requestUrl=");
        sb.append(this.requestUrl);
        sb.append(", requestMethod=");
        sb.append(this.requestMethod);
        sb.append(", requestParams=");
        sb.append(this.requestParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.requestHost);
        parcel.writeString(this.requestPath);
        parcel.writeString(this.requestUrl);
        parcel.writeString(this.requestMethod);
        parcel.writeString(this.requestParams);
    }

    public final String getRequestHost() {
        return this.requestHost;
    }

    public final String getRequestMethod() {
        return this.requestMethod;
    }

    public final String getRequestParams() {
        return this.requestParams;
    }

    public final String getRequestPath() {
        return this.requestPath;
    }

    public final String getRequestUrl() {
        return this.requestUrl;
    }

    public QCPXApplyData() {
        this(null, null, null, null, null);
    }

    public QCPXApplyData(Parcel parcel) {
        this(null, null, null, null, null);
        this.requestHost = parcel.readString();
        this.requestPath = parcel.readString();
        this.requestUrl = parcel.readString();
        this.requestMethod = parcel.readString();
        this.requestParams = parcel.readString();
    }

    public QCPXApplyData(String str, String str2, String str3, String str4, String str5) {
        this.requestHost = str;
        this.requestPath = str2;
        this.requestUrl = str3;
        this.requestMethod = str4;
        this.requestParams = str5;
    }
}
