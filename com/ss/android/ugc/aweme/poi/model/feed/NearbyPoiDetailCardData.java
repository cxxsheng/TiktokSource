package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NearbyPoiDetailCardData implements Serializable {

    @SerializedName("danmaku_list")
    public final List<LifeCardDanmakuStruct> danmakuList;

    @SerializedName("poi_spu_count")
    public final Long poiSpuCount;

    @SerializedName("simple_poi_info")
    public final SimplePoiInfoStruct simplePoiInfo;

    @SerializedName("spu_info")
    public final PoiSpuStruct spuInfo;

    @SerializedName("tag_rate_info")
    public final LifeCardSimpleTagRateStruct tagRateInfo;

    public final NearbyPoiDetailCardData copy(SimplePoiInfoStruct simplePoiInfoStruct, LifeCardSimpleTagRateStruct lifeCardSimpleTagRateStruct, PoiSpuStruct poiSpuStruct, List<LifeCardDanmakuStruct> list, Long l) {
        return new NearbyPoiDetailCardData(simplePoiInfoStruct, lifeCardSimpleTagRateStruct, poiSpuStruct, list, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiDetailCardData)) {
            return false;
        }
        NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
        return Intrinsics.areEqual(this.simplePoiInfo, nearbyPoiDetailCardData.simplePoiInfo) && Intrinsics.areEqual(this.tagRateInfo, nearbyPoiDetailCardData.tagRateInfo) && Intrinsics.areEqual(this.spuInfo, nearbyPoiDetailCardData.spuInfo) && Intrinsics.areEqual(this.danmakuList, nearbyPoiDetailCardData.danmakuList) && Intrinsics.areEqual(this.poiSpuCount, nearbyPoiDetailCardData.poiSpuCount);
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.simplePoiInfo;
        int iHashCode = (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31;
        LifeCardSimpleTagRateStruct lifeCardSimpleTagRateStruct = this.tagRateInfo;
        int iHashCode2 = (iHashCode + (lifeCardSimpleTagRateStruct == null ? 0 : lifeCardSimpleTagRateStruct.hashCode())) * 31;
        PoiSpuStruct poiSpuStruct = this.spuInfo;
        int iHashCode3 = (iHashCode2 + (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode())) * 31;
        List<LifeCardDanmakuStruct> list = this.danmakuList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.poiSpuCount;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiDetailCardData(simplePoiInfo=");
        sb.append(this.simplePoiInfo);
        sb.append(", tagRateInfo=");
        sb.append(this.tagRateInfo);
        sb.append(", spuInfo=");
        sb.append(this.spuInfo);
        sb.append(", danmakuList=");
        sb.append(this.danmakuList);
        sb.append(", poiSpuCount=");
        sb.append(this.poiSpuCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LifeCardDanmakuStruct> getDanmakuList() {
        return this.danmakuList;
    }

    public final Long getPoiSpuCount() {
        return this.poiSpuCount;
    }

    public final SimplePoiInfoStruct getSimplePoiInfo() {
        return this.simplePoiInfo;
    }

    public final PoiSpuStruct getSpuInfo() {
        return this.spuInfo;
    }

    public final LifeCardSimpleTagRateStruct getTagRateInfo() {
        return this.tagRateInfo;
    }

    public NearbyPoiDetailCardData() {
        this(null, null, null, null, 0L);
    }

    public NearbyPoiDetailCardData(SimplePoiInfoStruct simplePoiInfoStruct, LifeCardSimpleTagRateStruct lifeCardSimpleTagRateStruct, PoiSpuStruct poiSpuStruct, List<LifeCardDanmakuStruct> list, Long l) {
        this.simplePoiInfo = simplePoiInfoStruct;
        this.tagRateInfo = lifeCardSimpleTagRateStruct;
        this.spuInfo = poiSpuStruct;
        this.danmakuList = list;
        this.poiSpuCount = l;
    }
}
