package com.ss.android.ugc.aweme.bizmodule.common.detail;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerReqParam implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("is_local_life_video")
    public final Integer isLocalLifeVideo;

    @SerializedName("load_brush")
    public final int loadBrush;

    @SerializedName("nearby_item_info")
    public final String nearbyItemInfo;

    @SerializedName("poi_backend_type")
    public final PoiBackendType poiBackendType;

    public final NearbyInnerReqParam copy(String id, PoiBackendType poiBackendType, Integer num, String str, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new NearbyInnerReqParam(id, poiBackendType, num, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyInnerReqParam)) {
            return false;
        }
        NearbyInnerReqParam nearbyInnerReqParam = (NearbyInnerReqParam) obj;
        return Intrinsics.areEqual(this.id, nearbyInnerReqParam.id) && Intrinsics.areEqual(this.poiBackendType, nearbyInnerReqParam.poiBackendType) && Intrinsics.areEqual(this.isLocalLifeVideo, nearbyInnerReqParam.isLocalLifeVideo) && Intrinsics.areEqual(this.nearbyItemInfo, nearbyInnerReqParam.nearbyItemInfo) && this.loadBrush == nearbyInnerReqParam.loadBrush;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        PoiBackendType poiBackendType = this.poiBackendType;
        int iHashCode2 = (iHashCode + (poiBackendType == null ? 0 : poiBackendType.hashCode())) * 31;
        Integer num = this.isLocalLifeVideo;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.nearbyItemInfo;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.loadBrush;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyInnerReqParam(id=");
        sb.append(this.id);
        sb.append(", poiBackendType=");
        sb.append(this.poiBackendType);
        sb.append(", isLocalLifeVideo=");
        sb.append(this.isLocalLifeVideo);
        sb.append(", nearbyItemInfo=");
        sb.append(this.nearbyItemInfo);
        sb.append(", loadBrush=");
        sb.append(this.loadBrush);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final int getLoadBrush() {
        return this.loadBrush;
    }

    public final String getNearbyItemInfo() {
        return this.nearbyItemInfo;
    }

    public final PoiBackendType getPoiBackendType() {
        return this.poiBackendType;
    }

    public final Integer isLocalLifeVideo() {
        return this.isLocalLifeVideo;
    }

    public NearbyInnerReqParam(String id, PoiBackendType poiBackendType, Integer num, String str, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.poiBackendType = poiBackendType;
        this.isLocalLifeVideo = num;
        this.nearbyItemInfo = str;
        this.loadBrush = i;
    }
}
