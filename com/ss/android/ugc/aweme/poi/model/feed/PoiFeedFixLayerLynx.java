package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PoiFeedFixLayerLynx implements Serializable {

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("raw_data")
    public final String rawData;

    public final PoiFeedFixLayerLynx copy(String str, String str2) {
        return new PoiFeedFixLayerLynx(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedFixLayerLynx)) {
            return false;
        }
        PoiFeedFixLayerLynx poiFeedFixLayerLynx = (PoiFeedFixLayerLynx) obj;
        return Intrinsics.areEqual(this.lynxUrl, poiFeedFixLayerLynx.lynxUrl) && Intrinsics.areEqual(this.rawData, poiFeedFixLayerLynx.rawData);
    }

    public int hashCode() {
        String str = this.lynxUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rawData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedFixLayerLynx(lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public PoiFeedFixLayerLynx() {
        this(null, null);
    }

    public PoiFeedFixLayerLynx(String str, String str2) {
        this.lynxUrl = str;
        this.rawData = str2;
    }
}
