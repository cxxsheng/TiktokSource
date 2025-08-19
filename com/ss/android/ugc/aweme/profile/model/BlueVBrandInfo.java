package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes42.dex */
public class BlueVBrandInfo implements Serializable, Parcelable {

    @SerializedName("brand_id")
    public int brandId;

    @SerializedName("brand_name")
    public String brandName;

    @SerializedName("category_id")
    public int categoryId;

    @SerializedName("category_name")
    public String categoryName;
    public int displayMaxCount;

    @SerializedName("heat")
    public int heat;

    @SerializedName("logo_url")
    public UrlModel logoUrl;

    @SerializedName("rank")
    public int rank;

    @SerializedName("rank_diff")
    public int rankDiff;

    @SerializedName("tag_name")
    public String tagName;
    public static final Parcelable.Creator<BlueVBrandInfo> CREATOR = new C445510HSg(BlueVBrandInfo.class);
    public static final ProtoAdapter<BlueVBrandInfo> ADAPTER = new ProtobufBlueVBrandInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.categoryId);
        parcel.writeString(this.categoryName);
        parcel.writeInt(this.brandId);
        parcel.writeString(this.brandName);
        parcel.writeParcelable(this.logoUrl, i);
        parcel.writeInt(this.heat);
        parcel.writeInt(this.rank);
        parcel.writeInt(this.rankDiff);
        parcel.writeString(this.tagName);
        parcel.writeInt(this.displayMaxCount);
    }

    public BlueVBrandInfo() {
    }

    public int getBrandId() {
        return this.brandId;
    }

    public String getBrandName() {
        return this.brandName;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public int getDisplayMaxCount() {
        return this.displayMaxCount;
    }

    public int getHeat() {
        return this.heat;
    }

    public UrlModel getLogoUrl() {
        return this.logoUrl;
    }

    public int getRank() {
        return this.rank;
    }

    public int getRankDiff() {
        return this.rankDiff;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setBrandId(int i) {
        this.brandId = i;
    }

    public void setBrandName(String str) {
        this.brandName = str;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setDisplayMaxCount(int i) {
        this.displayMaxCount = i;
    }

    public void setHeat(int i) {
        this.heat = i;
    }

    public void setLogoUrl(UrlModel urlModel) {
        this.logoUrl = urlModel;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setRankDiff(int i) {
        this.rankDiff = i;
    }

    public void setTagName(String str) {
        this.tagName = str;
    }

    public BlueVBrandInfo(Parcel parcel) {
        this.categoryId = parcel.readInt();
        this.categoryName = parcel.readString();
        this.brandId = parcel.readInt();
        this.brandName = parcel.readString();
        this.logoUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.heat = parcel.readInt();
        this.rank = parcel.readInt();
        this.rankDiff = parcel.readInt();
        this.tagName = parcel.readString();
        this.displayMaxCount = parcel.readInt();
    }
}
