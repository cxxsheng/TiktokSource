package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes16.dex */
public final class LiveFeedRefreshBackfillDataConfig {

    @SerializedName("enable_type")
    public int LIZ = 2;

    @SerializedName("enable_reasons")
    public Map<String, Boolean> LIZIZ;

    public final Map<String, Boolean> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public LiveFeedRefreshBackfillDataConfig() {
        Boolean bool = Boolean.TRUE;
        this.LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("close_check_homepage_hot", bool), TuplesKt.to("hot_update", bool), TuplesKt.to("close_check_homepage_follow", bool), TuplesKt.to("update_room", bool));
    }
}
