package com.bytedance.android.shopping.feed.model;

import X.C0DE8;
import X.C338300D7x;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes53.dex */
public final class InflowGuessFeedResponse extends CommerceBaseResponse {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("feed")
    public final List<C0DE8> feedItemAnchors = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    @SerializedName("page")
    public final C338300D7x page;

    public final Extra getExtra() {
        return this.extra;
    }

    public final List<C0DE8> getFeedItemAnchors() {
        return this.feedItemAnchors;
    }

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final C338300D7x getPage() {
        return this.page;
    }
}
