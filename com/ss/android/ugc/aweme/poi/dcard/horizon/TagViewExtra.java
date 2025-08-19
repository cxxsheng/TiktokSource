package com.ss.android.ugc.aweme.poi.dcard.horizon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TagViewExtra implements Serializable {

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("spu_id")
    public final String spuId;

    public final TagViewExtra copy(String str, String str2) {
        return new TagViewExtra(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagViewExtra)) {
            return false;
        }
        TagViewExtra tagViewExtra = (TagViewExtra) obj;
        return Intrinsics.areEqual(this.spuId, tagViewExtra.spuId) && Intrinsics.areEqual(this.poiId, tagViewExtra.poiId);
    }

    public int hashCode() {
        String str = this.spuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagViewExtra(spuId=");
        sb.append(this.spuId);
        sb.append(", poiId=");
        sb.append(this.poiId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public TagViewExtra() {
        this(null, null);
    }

    public TagViewExtra(String str, String str2) {
        this.spuId = str;
        this.poiId = str2;
    }
}
