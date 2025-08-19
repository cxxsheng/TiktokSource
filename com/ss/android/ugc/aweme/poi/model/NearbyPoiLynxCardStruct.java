package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPoiLynxCardStruct implements Serializable {

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("location_index")
    public final long locationIndex;

    @SerializedName("lynx_data")
    public final PoiLynxStruct lynxData;

    public final NearbyPoiLynxCardStruct copy(int i, long j, PoiLynxStruct poiLynxStruct) {
        return new NearbyPoiLynxCardStruct(i, j, poiLynxStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiLynxCardStruct)) {
            return false;
        }
        NearbyPoiLynxCardStruct nearbyPoiLynxCardStruct = (NearbyPoiLynxCardStruct) obj;
        return this.cardType == nearbyPoiLynxCardStruct.cardType && this.locationIndex == nearbyPoiLynxCardStruct.locationIndex && Intrinsics.areEqual(this.lynxData, nearbyPoiLynxCardStruct.lynxData);
    }

    public int hashCode() {
        int i = this.cardType * 31;
        long j = this.locationIndex;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        PoiLynxStruct poiLynxStruct = this.lynxData;
        return i2 + (poiLynxStruct == null ? 0 : poiLynxStruct.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiLynxCardStruct(cardType=");
        sb.append(this.cardType);
        sb.append(", locationIndex=");
        sb.append(this.locationIndex);
        sb.append(", lynxData=");
        sb.append(this.lynxData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final long getLocationIndex() {
        return this.locationIndex;
    }

    public final PoiLynxStruct getLynxData() {
        return this.lynxData;
    }

    public NearbyPoiLynxCardStruct() {
        this(0, 0L, null);
    }

    public NearbyPoiLynxCardStruct(int i, long j, PoiLynxStruct poiLynxStruct) {
        this.cardType = i;
        this.locationIndex = j;
        this.lynxData = poiLynxStruct;
    }
}
