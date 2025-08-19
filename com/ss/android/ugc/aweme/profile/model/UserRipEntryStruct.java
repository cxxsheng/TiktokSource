package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class UserRipEntryStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserRipEntryStruct> CREATOR = new C445510HSg(UserRipEntryStruct.class);

    @SerializedName("link_url")
    public String linkUrl;

    @SerializedName("text_after_link")
    public String textAfterLink;

    @SerializedName("text_before_link")
    public String textBeforeLink;

    @SerializedName("text_link")
    public String textLink;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.textBeforeLink);
        parcel.writeString(this.textAfterLink);
        parcel.writeString(this.textLink);
        parcel.writeString(this.linkUrl);
    }

    public UserRipEntryStruct() {
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getTextAfterLink() {
        return this.textAfterLink;
    }

    public String getTextBeforeLink() {
        return this.textBeforeLink;
    }

    public String getTextLink() {
        return this.textLink;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public void setTextAfterLink(String str) {
        this.textAfterLink = str;
    }

    public void setTextBeforeLink(String str) {
        this.textBeforeLink = str;
    }

    public void setTextLink(String str) {
        this.textLink = str;
    }

    public UserRipEntryStruct(Parcel parcel) {
        this.textBeforeLink = parcel.readString();
        this.textAfterLink = parcel.readString();
        this.textLink = parcel.readString();
        this.linkUrl = parcel.readString();
    }
}
