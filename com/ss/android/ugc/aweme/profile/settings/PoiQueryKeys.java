package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiQueryKeys {

    @SerializedName("poi_query_keys")
    public final List<String> poiQueryKeys;

    public final PoiQueryKeys copy(List<String> list) {
        return new PoiQueryKeys(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiQueryKeys) && Intrinsics.areEqual(this.poiQueryKeys, ((PoiQueryKeys) obj).poiQueryKeys);
    }

    public int hashCode() {
        List<String> list = this.poiQueryKeys;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiQueryKeys(poiQueryKeys=");
        sb.append(this.poiQueryKeys);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getPoiQueryKeys() {
        return this.poiQueryKeys;
    }

    public PoiQueryKeys() {
        this(null);
    }

    public PoiQueryKeys(List<String> list) {
        this.poiQueryKeys = list;
    }
}
