package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedShopCardStruct> CREATOR = new C445510HSg(FeedShopCardStruct.class);

    @SerializedName("background_info")
    public final BackGroundInfo backgroundInfo;
    public Integer cacheSource;

    @SerializedName("mall_url")
    public final String mallUrl;

    @SerializedName("music")
    public final UrlModel music;

    @SerializedName("nearby_poi")
    public final List<NearbyPoiInfoStruct> nearbyPoiInfo;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfoStruct;

    @SerializedName("recommend_info")
    public final List<RecommendInfoStruct> recommendInfo;

    @SerializedName("server_control_params")
    public final FeedShopCardExtraInfo serverControlParam;

    @SerializedName("spu_info")
    public final SpuInfoStruct spuInfo;

    @SerializedName("spu_info_list")
    public final List<SpuInfoStruct> spuInfoList;
    public NearbySyncData syncData;

    @Deprecated(message = "不要直接使用这个字段，通过spuInfoList方法进行访问")
    public static /* synthetic */ void getSpuInfo$annotations() {
    }

    @Deprecated(message = "不要直接使用这个字段，通过spuInfoList方法进行访问")
    public static /* synthetic */ void getSpuInfoList$annotations() {
    }

    public final FeedShopCardStruct copy(SimplePoiInfoStruct simplePoiInfoStruct, SpuInfoStruct spuInfoStruct, List<RecommendInfoStruct> list, List<NearbyPoiInfoStruct> list2, UrlModel urlModel, FeedShopCardExtraInfo feedShopCardExtraInfo, BackGroundInfo backGroundInfo, List<SpuInfoStruct> list3, String str) {
        return new FeedShopCardStruct(simplePoiInfoStruct, spuInfoStruct, list, list2, urlModel, feedShopCardExtraInfo, backGroundInfo, list3, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedShopCardStruct)) {
            return false;
        }
        FeedShopCardStruct feedShopCardStruct = (FeedShopCardStruct) obj;
        return Intrinsics.areEqual(this.poiInfoStruct, feedShopCardStruct.poiInfoStruct) && Intrinsics.areEqual(this.spuInfo, feedShopCardStruct.spuInfo) && Intrinsics.areEqual(this.recommendInfo, feedShopCardStruct.recommendInfo) && Intrinsics.areEqual(this.nearbyPoiInfo, feedShopCardStruct.nearbyPoiInfo) && Intrinsics.areEqual(this.music, feedShopCardStruct.music) && Intrinsics.areEqual(this.serverControlParam, feedShopCardStruct.serverControlParam) && Intrinsics.areEqual(this.backgroundInfo, feedShopCardStruct.backgroundInfo) && Intrinsics.areEqual(this.spuInfoList, feedShopCardStruct.spuInfoList) && Intrinsics.areEqual(this.mallUrl, feedShopCardStruct.mallUrl);
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfoStruct;
        int iHashCode = (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31;
        SpuInfoStruct spuInfoStruct = this.spuInfo;
        int iHashCode2 = (iHashCode + (spuInfoStruct == null ? 0 : spuInfoStruct.hashCode())) * 31;
        List<RecommendInfoStruct> list = this.recommendInfo;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<NearbyPoiInfoStruct> list2 = this.nearbyPoiInfo;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        UrlModel urlModel = this.music;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        FeedShopCardExtraInfo feedShopCardExtraInfo = this.serverControlParam;
        int iHashCode6 = (iHashCode5 + (feedShopCardExtraInfo == null ? 0 : feedShopCardExtraInfo.hashCode())) * 31;
        BackGroundInfo backGroundInfo = this.backgroundInfo;
        int iHashCode7 = (iHashCode6 + (backGroundInfo == null ? 0 : backGroundInfo.hashCode())) * 31;
        List<SpuInfoStruct> list3 = this.spuInfoList;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.mallUrl;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedShopCardStruct(poiInfoStruct=");
        sb.append(this.poiInfoStruct);
        sb.append(", spuInfo=");
        sb.append(this.spuInfo);
        sb.append(", recommendInfo=");
        sb.append(this.recommendInfo);
        sb.append(", nearbyPoiInfo=");
        sb.append(this.nearbyPoiInfo);
        sb.append(", music=");
        sb.append(this.music);
        sb.append(", serverControlParam=");
        sb.append(this.serverControlParam);
        sb.append(", backgroundInfo=");
        sb.append(this.backgroundInfo);
        sb.append(", spuInfoList=");
        sb.append(this.spuInfoList);
        sb.append(", mallUrl=");
        sb.append(this.mallUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.poiInfoStruct, i);
        parcel.writeParcelable(this.spuInfo, i);
        parcel.writeTypedList(this.recommendInfo);
        parcel.writeTypedList(this.nearbyPoiInfo);
        parcel.writeParcelable(this.music, i);
        parcel.writeParcelable(this.serverControlParam, i);
        parcel.writeParcelable(this.backgroundInfo, i);
        parcel.writeTypedList(this.spuInfoList);
        parcel.writeString(this.mallUrl);
        parcel.writeParcelable(this.syncData, i);
        if (this.cacheSource == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cacheSource.intValue());
        }
    }

    public final BackGroundInfo getBackgroundInfo() {
        return this.backgroundInfo;
    }

    public final Integer getCacheSource() {
        return this.cacheSource;
    }

    public final String getMallUrl() {
        return this.mallUrl;
    }

    public final UrlModel getMusic() {
        return this.music;
    }

    public final List<NearbyPoiInfoStruct> getNearbyPoiInfo() {
        return this.nearbyPoiInfo;
    }

    public final SimplePoiInfoStruct getPoiInfoStruct() {
        return this.poiInfoStruct;
    }

    public final List<RecommendInfoStruct> getRecommendInfo() {
        return this.recommendInfo;
    }

    public final FeedShopCardExtraInfo getServerControlParam() {
        return this.serverControlParam;
    }

    public final SpuInfoStruct getSpuInfo() {
        return this.spuInfo;
    }

    public final List<SpuInfoStruct> getSpuInfoList() {
        return this.spuInfoList;
    }

    public final NearbySyncData getSyncData() {
        return this.syncData;
    }

    public FeedShopCardStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final List<SpuInfoStruct> spuInfoList() {
        List<SpuInfoStruct> list = this.spuInfoList;
        if (list != null && !list.isEmpty()) {
            return this.spuInfoList;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(this.spuInfo);
    }

    public final void setCacheSource(Integer num) {
        this.cacheSource = num;
    }

    public final void setSyncData(NearbySyncData nearbySyncData) {
        this.syncData = nearbySyncData;
    }

    public FeedShopCardStruct(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null, null, null, null, null, null);
        this.poiInfoStruct = (SimplePoiInfoStruct) parcel.readParcelable(SimplePoiInfoStruct.class.getClassLoader());
        this.spuInfo = (SpuInfoStruct) parcel.readParcelable(SpuInfoStruct.class.getClassLoader());
        this.recommendInfo = parcel.createTypedArrayList(RecommendInfoStruct.CREATOR);
        this.nearbyPoiInfo = parcel.createTypedArrayList(NearbyPoiInfoStruct.CREATOR);
        this.music = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.serverControlParam = (FeedShopCardExtraInfo) parcel.readParcelable(FeedShopCardExtraInfo.class.getClassLoader());
        this.backgroundInfo = (BackGroundInfo) parcel.readParcelable(BackGroundInfo.class.getClassLoader());
        this.spuInfoList = parcel.createTypedArrayList(SpuInfoStruct.CREATOR);
        this.mallUrl = parcel.readString();
        this.syncData = (NearbySyncData) parcel.readParcelable(NearbySyncData.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.cacheSource = numValueOf;
    }

    public FeedShopCardStruct(SimplePoiInfoStruct simplePoiInfoStruct, SpuInfoStruct spuInfoStruct, List<RecommendInfoStruct> list, List<NearbyPoiInfoStruct> list2, UrlModel urlModel, FeedShopCardExtraInfo feedShopCardExtraInfo, BackGroundInfo backGroundInfo, List<SpuInfoStruct> list3, String str) {
        this.poiInfoStruct = simplePoiInfoStruct;
        this.spuInfo = spuInfoStruct;
        this.recommendInfo = list;
        this.nearbyPoiInfo = list2;
        this.music = urlModel;
        this.serverControlParam = feedShopCardExtraInfo;
        this.backgroundInfo = backGroundInfo;
        this.spuInfoList = list3;
        this.mallUrl = str;
        this.cacheSource = 0;
    }
}
