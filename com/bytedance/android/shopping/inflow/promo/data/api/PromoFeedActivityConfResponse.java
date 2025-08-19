package com.bytedance.android.shopping.inflow.promo.data.api;

import X.C343170DQq;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromoFeedActivityConfResponse extends CommerceBaseResponse {

    @SerializedName("feed")
    public final List<FeedCard> feed;

    @SerializedName("pa_conf")
    public final C343170DQq pageConfig;

    public final List<FeedCard> getFeed() {
        return this.feed;
    }

    public final C343170DQq getPageConfig() {
        return this.pageConfig;
    }
}
