package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiChainBrand implements Serializable {

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PoiChainBrand copy(String str, String str2) {
        return new PoiChainBrand(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiChainBrand)) {
            return false;
        }
        PoiChainBrand poiChainBrand = (PoiChainBrand) obj;
        return Intrinsics.areEqual(this.title, poiChainBrand.title) && Intrinsics.areEqual(this.schema, poiChainBrand.schema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiChainBrand(title=");
        sb.append(this.title);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiChainBrand() {
        this(null, null);
    }

    public PoiChainBrand(String str, String str2) {
        this.title = str;
        this.schema = str2;
    }
}
