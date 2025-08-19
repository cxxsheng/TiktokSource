package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class BannerTip implements Serializable, Parcelable {

    @SerializedName("banner_txt")
    public String bannerTxt;

    @SerializedName("banner_type")
    public int bannerType;

    @SerializedName("link_txt")
    public String linkTxt;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("link_url")
    public String linkUrl;
    public static final Parcelable.Creator<BannerTip> CREATOR = new C445510HSg(BannerTip.class);
    public static final ProtoAdapter<BannerTip> ADAPTER = new ProtobufBannerTipV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.bannerType);
        parcel.writeString(this.bannerTxt);
        parcel.writeInt(this.linkType);
        parcel.writeString(this.linkUrl);
        parcel.writeString(this.linkTxt);
    }

    public String getBannerTxt() {
        return this.bannerTxt;
    }

    public int getBannerType() {
        return this.bannerType;
    }

    public String getLinkTxt() {
        return this.linkTxt;
    }

    public int getLinkType() {
        return this.linkType;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public BannerTip() {
        this.bannerTxt = "";
        this.linkUrl = "";
        this.linkTxt = "";
    }

    public BannerTip(Parcel parcel) {
        this.bannerTxt = "";
        this.linkUrl = "";
        this.linkTxt = "";
        this.bannerType = parcel.readInt();
        this.bannerTxt = parcel.readString();
        this.linkType = parcel.readInt();
        this.linkUrl = parcel.readString();
        this.linkTxt = parcel.readString();
    }

    public BannerTip(int i, String str, int i2, String str2, String str3) {
        this.bannerType = i;
        this.bannerTxt = str;
        this.linkType = i2;
        this.linkUrl = str2;
        this.linkTxt = str3;
    }
}
