package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class ChallengeCoverShopData implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeCoverShopData> CREATOR = new C445510HSg(ChallengeCoverShopData.class);

    @SerializedName("shop_cover_photo")
    public String shopCoverPhoto;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public String shopLogo;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("shop_schema")
    public String shopSchema;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.shopId);
        parcel.writeString(this.shopName);
        parcel.writeString(this.shopSchema);
        parcel.writeString(this.shopCoverPhoto);
        parcel.writeString(this.shopLogo);
    }

    public ChallengeCoverShopData() {
    }

    public final String getShopCoverPhoto() {
        return this.shopCoverPhoto;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopLogo() {
        return this.shopLogo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getShopSchema() {
        return this.shopSchema;
    }

    public final void setShopCoverPhoto(String str) {
        this.shopCoverPhoto = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopLogo(String str) {
        this.shopLogo = str;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setShopSchema(String str) {
        this.shopSchema = str;
    }

    public ChallengeCoverShopData(Parcel parcel) {
        this.shopId = parcel.readString();
        this.shopName = parcel.readString();
        this.shopSchema = parcel.readString();
        this.shopCoverPhoto = parcel.readString();
        this.shopLogo = parcel.readString();
    }
}
