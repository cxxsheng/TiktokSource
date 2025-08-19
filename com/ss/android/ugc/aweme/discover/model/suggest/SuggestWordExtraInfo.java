package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SuggestWordExtraInfo {

    @SerializedName("call_per_refresh")
    public final String callPerRefresh;

    @SerializedName("time_cost")
    public final SuggestWordTimeCost timeCost;

    public final SuggestWordTimeCost LIZ() {
        return this.timeCost;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
