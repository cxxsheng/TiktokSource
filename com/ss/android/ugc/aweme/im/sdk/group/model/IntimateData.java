package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class IntimateData implements Serializable {

    @SerializedName("index_map")
    public Map<String, Integer> indexMap = new LinkedHashMap();

    @SerializedName("request_time")
    public long requestTime;

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final Map<String, Integer> getIndexMap() {
        if (this.indexMap == null) {
            this.indexMap = new LinkedHashMap();
        }
        Map<String, Integer> map = this.indexMap;
        Intrinsics.checkNotNull(map);
        return map;
    }

    public final void setRequestTime(long j) {
        this.requestTime = j;
    }
}
