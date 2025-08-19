package com.bytedance.android.shopping.inflow.common.data.api;

import X.C0DQI;
import X.C342030DMg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes53.dex */
public final class MixedProductFeedResponse extends CommerceBaseResponse {

    @SerializedName("feed")
    public final List<MixedFeedCard> cards;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C342030DMg extra;

    @SerializedName("page")
    public final C0DQI page;

    public final List<MixedFeedCard> getCards() {
        return this.cards;
    }

    public final C342030DMg getExtra() {
        return this.extra;
    }

    public final C0DQI getPage() {
        return this.page;
    }
}
