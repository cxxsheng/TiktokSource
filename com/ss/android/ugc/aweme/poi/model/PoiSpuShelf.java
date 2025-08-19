package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiSpuShelf implements Serializable {

    @SerializedName("display_info")
    public final PoiSpuDisplayInfoStruct displayInfo;

    @SerializedName("spu_list_entry")
    public final PoiSpu moreInfo;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

    @SerializedName("product_merges")
    public final List<Object> poiMultiSpuProduct;

    public final PoiSpuShelf copy(PoiSpu poiSpu, List<Object> list, PoiSpuDisplayInfoStruct poiSpuDisplayInfoStruct, SimplePoiInfoStruct simplePoiInfoStruct) {
        return new PoiSpuShelf(poiSpu, list, poiSpuDisplayInfoStruct, simplePoiInfoStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuShelf)) {
            return false;
        }
        PoiSpuShelf poiSpuShelf = (PoiSpuShelf) obj;
        return Intrinsics.areEqual(this.moreInfo, poiSpuShelf.moreInfo) && Intrinsics.areEqual(this.poiMultiSpuProduct, poiSpuShelf.poiMultiSpuProduct) && Intrinsics.areEqual(this.displayInfo, poiSpuShelf.displayInfo) && Intrinsics.areEqual(this.poiInfo, poiSpuShelf.poiInfo);
    }

    public int hashCode() {
        PoiSpu poiSpu = this.moreInfo;
        int iHashCode = (poiSpu == null ? 0 : poiSpu.hashCode()) * 31;
        List<Object> list = this.poiMultiSpuProduct;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PoiSpuDisplayInfoStruct poiSpuDisplayInfoStruct = this.displayInfo;
        int iHashCode3 = (iHashCode2 + (poiSpuDisplayInfoStruct == null ? 0 : poiSpuDisplayInfoStruct.hashCode())) * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        return iHashCode3 + (simplePoiInfoStruct != null ? simplePoiInfoStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuShelf(moreInfo=");
        sb.append(this.moreInfo);
        sb.append(", poiMultiSpuProduct=");
        sb.append(this.poiMultiSpuProduct);
        sb.append(", displayInfo=");
        sb.append(this.displayInfo);
        sb.append(", poiInfo=");
        sb.append(this.poiInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiSpuDisplayInfoStruct getDisplayInfo() {
        return this.displayInfo;
    }

    public final PoiSpu getMoreInfo() {
        return this.moreInfo;
    }

    public final SimplePoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final List<Object> getPoiMultiSpuProduct() {
        return this.poiMultiSpuProduct;
    }

    public PoiSpuShelf() {
        this(null, null, null, null);
    }

    public PoiSpuShelf(PoiSpu poiSpu, List<Object> list, PoiSpuDisplayInfoStruct poiSpuDisplayInfoStruct, SimplePoiInfoStruct simplePoiInfoStruct) {
        this.moreInfo = poiSpu;
        this.poiMultiSpuProduct = list;
        this.displayInfo = poiSpuDisplayInfoStruct;
        this.poiInfo = simplePoiInfoStruct;
    }
}
