package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiExposedSpu implements Serializable {

    @SerializedName("poi_detail_spu")
    public final PoiSpuStruct poiSpuStruct;

    @SerializedName("spu_list_entry")
    public final PoiCustomerEntryStruct spuListEntry;

    public final PoiExposedSpu copy(PoiSpuStruct poiSpuStruct, PoiCustomerEntryStruct poiCustomerEntryStruct) {
        return new PoiExposedSpu(poiSpuStruct, poiCustomerEntryStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiExposedSpu)) {
            return false;
        }
        PoiExposedSpu poiExposedSpu = (PoiExposedSpu) obj;
        return Intrinsics.areEqual(this.poiSpuStruct, poiExposedSpu.poiSpuStruct) && Intrinsics.areEqual(this.spuListEntry, poiExposedSpu.spuListEntry);
    }

    public int hashCode() {
        PoiSpuStruct poiSpuStruct = this.poiSpuStruct;
        int iHashCode = (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode()) * 31;
        PoiCustomerEntryStruct poiCustomerEntryStruct = this.spuListEntry;
        return iHashCode + (poiCustomerEntryStruct != null ? poiCustomerEntryStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiExposedSpu(poiSpuStruct=");
        sb.append(this.poiSpuStruct);
        sb.append(", spuListEntry=");
        sb.append(this.spuListEntry);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiSpuStruct getPoiSpuStruct() {
        return this.poiSpuStruct;
    }

    public final PoiCustomerEntryStruct getSpuListEntry() {
        return this.spuListEntry;
    }

    public PoiExposedSpu() {
        this(null, null);
    }

    public PoiExposedSpu(PoiSpuStruct poiSpuStruct, PoiCustomerEntryStruct poiCustomerEntryStruct) {
        this.poiSpuStruct = poiSpuStruct;
        this.spuListEntry = poiCustomerEntryStruct;
    }
}
