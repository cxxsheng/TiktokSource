package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiTextTagRateStruct implements Serializable {

    @SerializedName("entry")
    public final PoiCommonEntryStruct entry;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("lynx_data")
    public final PoiLynxStruct lynxData;

    @SerializedName("width")
    public final Integer width;

    public final PoiTextTagRateStruct copy(PoiLynxStruct poiLynxStruct, PoiCommonEntryStruct poiCommonEntryStruct, Integer num, Integer num2) {
        return new PoiTextTagRateStruct(poiLynxStruct, poiCommonEntryStruct, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTextTagRateStruct)) {
            return false;
        }
        PoiTextTagRateStruct poiTextTagRateStruct = (PoiTextTagRateStruct) obj;
        return Intrinsics.areEqual(this.lynxData, poiTextTagRateStruct.lynxData) && Intrinsics.areEqual(this.entry, poiTextTagRateStruct.entry) && Intrinsics.areEqual(this.height, poiTextTagRateStruct.height) && Intrinsics.areEqual(this.width, poiTextTagRateStruct.width);
    }

    public int hashCode() {
        PoiLynxStruct poiLynxStruct = this.lynxData;
        int iHashCode = (poiLynxStruct == null ? 0 : poiLynxStruct.hashCode()) * 31;
        PoiCommonEntryStruct poiCommonEntryStruct = this.entry;
        int iHashCode2 = (iHashCode + (poiCommonEntryStruct == null ? 0 : poiCommonEntryStruct.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTextTagRateStruct(lynxData=");
        sb.append(this.lynxData);
        sb.append(", entry=");
        sb.append(this.entry);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiCommonEntryStruct getEntry() {
        return this.entry;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final PoiLynxStruct getLynxData() {
        return this.lynxData;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public PoiTextTagRateStruct() {
        this(null, null, null, null);
    }

    public PoiTextTagRateStruct(PoiLynxStruct poiLynxStruct, PoiCommonEntryStruct poiCommonEntryStruct, Integer num, Integer num2) {
        this.lynxData = poiLynxStruct;
        this.entry = poiCommonEntryStruct;
        this.height = num;
        this.width = num2;
    }
}
