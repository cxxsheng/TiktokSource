package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiItemAnchorInfo implements Serializable {

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    public final PoiItemAnchorInfo copy(Map<String, String> map) {
        return new PoiItemAnchorInfo(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiItemAnchorInfo) && Intrinsics.areEqual(this.logExtra, ((PoiItemAnchorInfo) obj).logExtra);
    }

    public int hashCode() {
        Map<String, String> map = this.logExtra;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiItemAnchorInfo(logExtra=");
        sb.append(this.logExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public PoiItemAnchorInfo() {
        this(null);
    }

    public PoiItemAnchorInfo(Map<String, String> map) {
        this.logExtra = map;
    }
}
