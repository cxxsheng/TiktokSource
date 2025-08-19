package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SuggestWordTimeCost {

    @SerializedName("server_engine_cost")
    public final String engineCost = "0";

    @SerializedName("stream_inner")
    public final String streamCost = "0";

    public final String LIZ() {
        return this.engineCost;
    }

    public final String LIZIZ() {
        return this.streamCost;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
