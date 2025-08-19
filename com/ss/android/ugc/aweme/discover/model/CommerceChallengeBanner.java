package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CommerceChallengeBanner implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceChallengeBanner> CREATOR = new C445510HSg(CommerceChallengeBanner.class);

    @SerializedName("compliance_data")
    public final String complianceData;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("web_url")
    public final String webUrl;

    public final CommerceChallengeBanner copy(UrlModel urlModel, String str, String str2, String str3) {
        return new CommerceChallengeBanner(urlModel, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceChallengeBanner)) {
            return false;
        }
        CommerceChallengeBanner commerceChallengeBanner = (CommerceChallengeBanner) obj;
        return Intrinsics.areEqual(this.icon, commerceChallengeBanner.icon) && Intrinsics.areEqual(this.webUrl, commerceChallengeBanner.webUrl) && Intrinsics.areEqual(this.openUrl, commerceChallengeBanner.openUrl) && Intrinsics.areEqual(this.complianceData, commerceChallengeBanner.complianceData);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.webUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.openUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.complianceData;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceChallengeBanner(icon=");
        sb.append(this.icon);
        sb.append(", webUrl=");
        sb.append(this.webUrl);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(", complianceData=");
        sb.append(this.complianceData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.complianceData);
    }

    public final String getComplianceData() {
        return this.complianceData;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public CommerceChallengeBanner() {
        this(null, null, null, null);
    }

    public CommerceChallengeBanner(Parcel parcel) {
        this(null, null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.complianceData = parcel.readString();
    }

    public CommerceChallengeBanner(UrlModel urlModel, String str, String str2, String str3) {
        this.icon = urlModel;
        this.webUrl = str;
        this.openUrl = str2;
        this.complianceData = str3;
    }
}
