package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class FilterDetail implements Serializable, Parcelable {
    public static final Parcelable.Creator<FilterDetail> CREATOR = new C445510HSg(FilterDetail.class);

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("author_secret_info")
    public AuthorSecretInfo authorSecretInfo;

    @SerializedName("detail_msg")
    public String detailMsg;

    @SerializedName("filter_reason")
    public String filterReason;

    @SerializedName("icon")
    public String icon;

    @SerializedName("notice")
    public String notice;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aid);
        parcel.writeString(this.filterReason);
        parcel.writeString(this.notice);
        parcel.writeString(this.detailMsg);
        parcel.writeString(this.icon);
        parcel.writeParcelable(this.authorSecretInfo, i);
    }

    public FilterDetail() {
    }

    public FilterDetail(Parcel parcel) {
        this.aid = parcel.readString();
        this.filterReason = parcel.readString();
        this.notice = parcel.readString();
        this.detailMsg = parcel.readString();
        this.icon = parcel.readString();
        this.authorSecretInfo = (AuthorSecretInfo) parcel.readParcelable(AuthorSecretInfo.class.getClassLoader());
    }
}
