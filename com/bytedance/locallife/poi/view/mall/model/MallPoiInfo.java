package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.locallife.model.poi.resp.Address;
import com.bytedance.locallife.model.poi.resp.PoiBackendType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MallPoiInfo implements Serializable {

    @SerializedName("address_info")
    public final Address addressInfo;

    @SerializedName("business_area_name")
    public final String businessAreaName;

    @SerializedName("cost")
    public final Integer cost;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("distance")
    public String distance;

    @SerializedName("floor")
    public String floor;

    @SerializedName("poi_backend_type")
    public PoiBackendType poiBackendType;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_rank_desc")
    public String rankDesc;

    public final MallPoiInfo copy(Address address, String str, Integer num, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, PoiBackendType poiBackendType) {
        return new MallPoiInfo(address, str, num, urlModel, str2, str3, str4, str5, str6, poiBackendType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallPoiInfo)) {
            return false;
        }
        MallPoiInfo mallPoiInfo = (MallPoiInfo) obj;
        return Intrinsics.areEqual(this.addressInfo, mallPoiInfo.addressInfo) && Intrinsics.areEqual(this.businessAreaName, mallPoiInfo.businessAreaName) && Intrinsics.areEqual(this.cost, mallPoiInfo.cost) && Intrinsics.areEqual(this.cover, mallPoiInfo.cover) && Intrinsics.areEqual(this.floor, mallPoiInfo.floor) && Intrinsics.areEqual(this.poiId, mallPoiInfo.poiId) && Intrinsics.areEqual(this.poiName, mallPoiInfo.poiName) && Intrinsics.areEqual(this.rankDesc, mallPoiInfo.rankDesc) && Intrinsics.areEqual(this.distance, mallPoiInfo.distance) && Intrinsics.areEqual(this.poiBackendType, mallPoiInfo.poiBackendType);
    }

    public int hashCode() {
        Address address = this.addressInfo;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        String str = this.businessAreaName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.cost;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        UrlModel urlModel = this.cover;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.floor;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.poiName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rankDesc;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.distance;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        PoiBackendType poiBackendType = this.poiBackendType;
        return iHashCode9 + (poiBackendType != null ? poiBackendType.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPoiInfo(addressInfo=");
        sb.append(this.addressInfo);
        sb.append(", businessAreaName=");
        sb.append(this.businessAreaName);
        sb.append(", cost=");
        sb.append(this.cost);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", floor=");
        sb.append(this.floor);
        sb.append(", poiId=");
        sb.append(this.poiId);
        sb.append(", poiName=");
        sb.append(this.poiName);
        sb.append(", rankDesc=");
        sb.append(this.rankDesc);
        sb.append(", distance=");
        sb.append(this.distance);
        sb.append(", poiBackendType=");
        sb.append(this.poiBackendType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Address getAddressInfo() {
        return this.addressInfo;
    }

    public final String getBusinessAreaName() {
        return this.businessAreaName;
    }

    public final Integer getCost() {
        return this.cost;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final String getFloor() {
        return this.floor;
    }

    public final PoiBackendType getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getRankDesc() {
        return this.rankDesc;
    }

    public MallPoiInfo() {
        this(null, "", null, null, "", null, null, null, null, null);
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setDistance(String str) {
        this.distance = str;
    }

    public final void setFloor(String str) {
        this.floor = str;
    }

    public final void setPoiBackendType(PoiBackendType poiBackendType) {
        this.poiBackendType = poiBackendType;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setRankDesc(String str) {
        this.rankDesc = str;
    }

    public MallPoiInfo(Address address, String str, Integer num, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, PoiBackendType poiBackendType) {
        this.addressInfo = address;
        this.businessAreaName = str;
        this.cost = num;
        this.cover = urlModel;
        this.floor = str2;
        this.poiId = str3;
        this.poiName = str4;
        this.rankDesc = str5;
        this.distance = str6;
        this.poiBackendType = poiBackendType;
    }
}
