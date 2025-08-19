package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcBottomBarResponse implements Serializable {

    @SerializedName("ugc_bottom_bar")
    public final PoiUgcBottomBarStruct struct;

    public final PoiUgcBottomBarResponse copy(PoiUgcBottomBarStruct poiUgcBottomBarStruct) {
        return new PoiUgcBottomBarResponse(poiUgcBottomBarStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiUgcBottomBarResponse) && Intrinsics.areEqual(this.struct, ((PoiUgcBottomBarResponse) obj).struct);
    }

    public int hashCode() {
        PoiUgcBottomBarStruct poiUgcBottomBarStruct = this.struct;
        if (poiUgcBottomBarStruct == null) {
            return 0;
        }
        return poiUgcBottomBarStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcBottomBarResponse(struct=");
        sb.append(this.struct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiUgcBottomBarStruct getStruct() {
        return this.struct;
    }

    public PoiUgcBottomBarResponse() {
        this(null);
    }

    public PoiUgcBottomBarResponse(PoiUgcBottomBarStruct poiUgcBottomBarStruct) {
        this.struct = poiUgcBottomBarStruct;
    }
}
