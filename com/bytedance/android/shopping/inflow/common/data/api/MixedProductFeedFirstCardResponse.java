package com.bytedance.android.shopping.inflow.common.data.api;

import X.C342030DMg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes53.dex */
public final class MixedProductFeedFirstCardResponse extends CommerceBaseResponse {

    @SerializedName("infos")
    public final List<MixedFeedCard> cards;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C342030DMg extra;

    public final List<MixedFeedCard> getCards() {
        return this.cards;
    }

    public final C342030DMg getExtra() {
        return this.extra;
    }
}
