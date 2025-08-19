package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PoiInfo implements Serializable {

    @SerializedName("poi_name")
    public final String poiName;

    public final PoiInfo copy(String str) {
        return new PoiInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiInfo) && Intrinsics.areEqual(this.poiName, ((PoiInfo) obj).poiName);
    }

    public int hashCode() {
        String str = this.poiName;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiInfo(poiName=");
        sb.append(this.poiName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public PoiInfo() {
        this(null);
    }

    public PoiInfo(String str) {
        this.poiName = str;
    }
}
