package com.bytedance.android.shopping.inflow.common.data.api;

import X.C342030DMg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes53.dex */
public final class InFeedCardPackResponse extends CommerceBaseResponse {

    @SerializedName("infos")
    public final List<FeedCard> cards;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C342030DMg extra;

    public final List<FeedCard> getCards() {
        return this.cards;
    }

    public final C342030DMg getExtra() {
        return this.extra;
    }
}
