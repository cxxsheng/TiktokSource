package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiItemExtStruct implements Serializable {

    @SerializedName("anchor_info")
    public final PoiItemAnchorInfo poiItemAnchorInfo;

    public final PoiItemExtStruct copy(PoiItemAnchorInfo poiItemAnchorInfo) {
        return new PoiItemExtStruct(poiItemAnchorInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiItemExtStruct) && Intrinsics.areEqual(this.poiItemAnchorInfo, ((PoiItemExtStruct) obj).poiItemAnchorInfo);
    }

    public int hashCode() {
        PoiItemAnchorInfo poiItemAnchorInfo = this.poiItemAnchorInfo;
        if (poiItemAnchorInfo == null) {
            return 0;
        }
        return poiItemAnchorInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiItemExtStruct(poiItemAnchorInfo=");
        sb.append(this.poiItemAnchorInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiItemAnchorInfo getPoiItemAnchorInfo() {
        return this.poiItemAnchorInfo;
    }

    public PoiItemExtStruct() {
        this(null);
    }

    public PoiItemExtStruct(PoiItemAnchorInfo poiItemAnchorInfo) {
        this.poiItemAnchorInfo = poiItemAnchorInfo;
    }
}
