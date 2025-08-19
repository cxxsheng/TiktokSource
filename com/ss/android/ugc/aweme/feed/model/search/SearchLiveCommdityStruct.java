package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SearchLiveCommdityStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchLiveCommdityStruct> CREATOR = new C445510HSg(SearchLiveCommdityStruct.class);

    @SerializedName("commodity_type")
    public int commodityType;

    @SerializedName("cover")
    public String cover;

    @SerializedName("height")
    public int height;

    @SerializedName("live_product_type")
    public String liveProductType;

    @SerializedName("price")
    public String price;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("scheme")
    public String scheme;

    @SerializedName("source")
    public String source;

    @SerializedName("tag_infos")
    public List<? extends SearchCommodityTagInfo> tagInfos;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.height);
        parcel.writeString(this.promotionId);
        parcel.writeString(this.productId);
        parcel.writeString(this.title);
        parcel.writeString(this.cover);
        parcel.writeString(this.price);
        parcel.writeString(this.scheme);
        parcel.writeString(this.source);
        parcel.writeInt(this.commodityType);
        parcel.writeString(this.liveProductType);
        parcel.writeTypedList(this.tagInfos);
    }

    public final int getCommodityType() {
        return this.commodityType;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getLiveProductType() {
        return this.liveProductType;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSource() {
        return this.source;
    }

    public final List<SearchCommodityTagInfo> getTagInfos() {
        return this.tagInfos;
    }

    public final String getTitle() {
        return this.title;
    }

    public SearchLiveCommdityStruct() {
        this.price = "";
        this.commodityType = -1;
        this.liveProductType = "";
    }

    public final void setCommodityType(int i) {
        this.commodityType = i;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTagInfos(List<? extends SearchCommodityTagInfo> list) {
        this.tagInfos = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setLiveProductType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveProductType = str;
    }

    public SearchLiveCommdityStruct(Parcel parcel) {
        this.price = "";
        this.commodityType = -1;
        this.liveProductType = "";
        this.height = parcel.readInt();
        this.promotionId = parcel.readString();
        this.productId = parcel.readString();
        this.title = parcel.readString();
        this.cover = parcel.readString();
        this.price = parcel.readString();
        this.scheme = parcel.readString();
        this.source = parcel.readString();
        this.commodityType = parcel.readInt();
        this.liveProductType = parcel.readString();
        this.tagInfos = parcel.createTypedArrayList(SearchCommodityTagInfo.CREATOR);
    }
}
