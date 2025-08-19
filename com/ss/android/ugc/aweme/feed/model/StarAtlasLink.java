package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class StarAtlasLink implements Serializable, Parcelable {

    @SerializedName("avatar_icon")
    public UrlModel avatarIcon;

    @SerializedName("compliance_data")
    public String complianceData;

    @SerializedName("download_url")
    public String downloadUrl;

    @SerializedName("id")
    public String id;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("web_url")
    public String webUrl;
    public static final Parcelable.Creator<StarAtlasLink> CREATOR = new C445510HSg(StarAtlasLink.class);
    public static final ProtoAdapter<StarAtlasLink> ADAPTER = new ProtobufStarAtlasLinkStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
        parcel.writeParcelable(this.avatarIcon, i);
        parcel.writeString(this.complianceData);
        parcel.writeString(this.downloadUrl);
    }

    public StarAtlasLink() {
    }

    public UrlModel getAvatarIcon() {
        return this.avatarIcon;
    }

    public String getComplianceData() {
        return this.complianceData;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getId() {
        return this.id;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setAvatarIcon(UrlModel urlModel) {
        this.avatarIcon = urlModel;
    }

    public void setComplianceData(String str) {
        this.complianceData = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public StarAtlasLink(Parcel parcel) {
        this.id = parcel.readString();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.avatarIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.complianceData = parcel.readString();
        this.downloadUrl = parcel.readString();
    }
}
