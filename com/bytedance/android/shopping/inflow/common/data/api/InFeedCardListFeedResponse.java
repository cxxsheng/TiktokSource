package com.bytedance.android.shopping.inflow.common.data.api;

import X.C0DQ9;
import X.C0DQI;
import X.C342030DMg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes53.dex */
public final class InFeedCardListFeedResponse extends CommerceBaseResponse {

    @SerializedName("cart_url")
    public final String cartUrl;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C342030DMg extra;

    @SerializedName("feed")
    public final List<C0DQ9> feed;

    @SerializedName("page")
    public final C0DQI page;

    public final String getCartUrl() {
        return this.cartUrl;
    }

    public final C342030DMg getExtra() {
        return this.extra;
    }

    public final List<C0DQ9> getFeed() {
        return this.feed;
    }

    public final C0DQI getPage() {
        return this.page;
    }
}
