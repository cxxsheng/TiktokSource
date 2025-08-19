package com.ss.android.ugc.aweme.ad.feed.localpromote;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LocalAdUrlData implements Serializable {

    @SerializedName("schema")
    public final String schema;

    @SerializedName("url")
    public final String url;

    public final LocalAdUrlData copy(String str, String str2) {
        return new LocalAdUrlData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalAdUrlData)) {
            return false;
        }
        LocalAdUrlData localAdUrlData = (LocalAdUrlData) obj;
        return Intrinsics.areEqual(this.url, localAdUrlData.url) && Intrinsics.areEqual(this.schema, localAdUrlData.schema);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAdUrlData(url=");
        sb.append(this.url);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getUrl() {
        return this.url;
    }

    public LocalAdUrlData(String str, String str2) {
        this.url = str;
        this.schema = str2;
    }
}
