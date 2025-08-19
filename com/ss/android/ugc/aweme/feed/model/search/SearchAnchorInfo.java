package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAnchorInfo> CREATOR = new C445510HSg(SearchAnchorInfo.class);
    public static final Companion Companion = new Companion();

    @SerializedName("anchor_icon")
    public IconListModel anchorIcon;

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("discount_info")
    public String discountInfo;

    @SerializedName("distance")
    public String distance;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("has_delivery_product")
    public boolean hasDeliveryProduct;

    @SerializedName("jump_schema")
    public String jumpScheme;

    @SerializedName("poi_anchor_info_suffix")
    public String poiAnchorInfoSuffix;

    @SerializedName("poi_backend_type")
    public String poiBackendType;

    @SerializedName("poi_device_samecity")
    public Integer poiDeviceSamecity;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_url")
    public String poiUrl;

    @SerializedName("search_style")
    public int searchStyle;

    @SerializedName("spu_id")
    public String spuId;

    @SerializedName("open_url")
    public String spuOpenUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_tag")
    public String titleTag;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.searchStyle);
        parcel.writeString(this.poiName);
        parcel.writeString(this.poiId);
        parcel.writeParcelable(this.anchorIcon, i);
        parcel.writeString(this.distance);
        parcel.writeString(this.discountInfo);
        parcel.writeString(this.title);
        parcel.writeString(this.spuOpenUrl);
        parcel.writeString(this.spuId);
        parcel.writeString(this.groupId);
        parcel.writeString(this.authorId);
        parcel.writeByte(this.hasDeliveryProduct ? (byte) 1 : (byte) 0);
        parcel.writeString(this.poiAnchorInfoSuffix);
        parcel.writeString(this.poiBackendType);
        if (this.poiDeviceSamecity == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.poiDeviceSamecity.intValue());
        }
        parcel.writeString(this.poiUrl);
        parcel.writeString(this.titleTag);
        parcel.writeString(this.jumpScheme);
        parcel.writeString(this.anchorId);
    }

    public final IconListModel getAnchorIcon() {
        return this.anchorIcon;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getDiscountInfo() {
        return this.discountInfo;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getHasDeliveryProduct() {
        return this.hasDeliveryProduct;
    }

    public final String getJumpScheme() {
        return this.jumpScheme;
    }

    public final String getPoiAnchorInfoSuffix() {
        return this.poiAnchorInfoSuffix;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final Integer getPoiDeviceSamecity() {
        return this.poiDeviceSamecity;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiUrl() {
        return this.poiUrl;
    }

    public final int getSearchStyle() {
        return this.searchStyle;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public final String getSpuOpenUrl() {
        return this.spuOpenUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleTag() {
        return this.titleTag;
    }

    public SearchAnchorInfo() {
        this.searchStyle = -1;
    }

    public final void setAnchorIcon(IconListModel iconListModel) {
        this.anchorIcon = iconListModel;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setDiscountInfo(String str) {
        this.discountInfo = str;
    }

    public final void setDistance(String str) {
        this.distance = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasDeliveryProduct(boolean z) {
        this.hasDeliveryProduct = z;
    }

    public final void setJumpScheme(String str) {
        this.jumpScheme = str;
    }

    public final void setPoiAnchorInfoSuffix(String str) {
        this.poiAnchorInfoSuffix = str;
    }

    public final void setPoiBackendType(String str) {
        this.poiBackendType = str;
    }

    public final void setPoiDeviceSamecity(Integer num) {
        this.poiDeviceSamecity = num;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiUrl(String str) {
        this.poiUrl = str;
    }

    public final void setSearchStyle(int i) {
        this.searchStyle = i;
    }

    public final void setSpuId(String str) {
        this.spuId = str;
    }

    public final void setSpuOpenUrl(String str) {
        this.spuOpenUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleTag(String str) {
        this.titleTag = str;
    }

    public SearchAnchorInfo(Parcel parcel) {
        boolean z;
        Integer numValueOf;
        this.searchStyle = -1;
        this.searchStyle = parcel.readInt();
        this.poiName = parcel.readString();
        this.poiId = parcel.readString();
        this.anchorIcon = (IconListModel) parcel.readParcelable(IconListModel.class.getClassLoader());
        this.distance = parcel.readString();
        this.discountInfo = parcel.readString();
        this.title = parcel.readString();
        this.spuOpenUrl = parcel.readString();
        this.spuId = parcel.readString();
        this.groupId = parcel.readString();
        this.authorId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasDeliveryProduct = z;
        this.poiAnchorInfoSuffix = parcel.readString();
        this.poiBackendType = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.poiDeviceSamecity = numValueOf;
        this.poiUrl = parcel.readString();
        this.titleTag = parcel.readString();
        this.jumpScheme = parcel.readString();
        this.anchorId = parcel.readString();
    }
}
