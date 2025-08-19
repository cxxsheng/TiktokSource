package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiLynxStruct implements Serializable {
    public int cardType;

    @SerializedName("height")
    public final int height;

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("raw_data")
    public final String rawData;

    public final PoiLynxStruct copy(String str, String str2, int i) {
        return new PoiLynxStruct(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiLynxStruct)) {
            return false;
        }
        PoiLynxStruct poiLynxStruct = (PoiLynxStruct) obj;
        return Intrinsics.areEqual(this.lynxUrl, poiLynxStruct.lynxUrl) && Intrinsics.areEqual(this.rawData, poiLynxStruct.rawData) && this.height == poiLynxStruct.height;
    }

    public int hashCode() {
        String str = this.lynxUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rawData;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.height;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiLynxStruct(lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public PoiLynxStruct() {
        this(null, null, 0);
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public PoiLynxStruct(String str, String str2, int i) {
        this.lynxUrl = str;
        this.rawData = str2;
        this.height = i;
    }
}
