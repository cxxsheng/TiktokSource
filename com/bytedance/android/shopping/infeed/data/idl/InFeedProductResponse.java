package com.bytedance.android.shopping.infeed.data.idl;

import X.C20619115fW;
import X.C20620315fi;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes38.dex */
public final class InFeedProductResponse extends CommerceBaseResponse {

    @SerializedName("feed")
    public final List<Object> cards;

    @SerializedName("cards")
    public final List<InFeedProductV2> cardsV2;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C20619115fW extra;

    @SerializedName("page")
    public final C20620315fi page;

    public final List<Object> getCards() {
        return this.cards;
    }

    public final List<InFeedProductV2> getCardsV2() {
        return this.cardsV2;
    }

    public final C20619115fW getExtra() {
        return this.extra;
    }

    public final C20620315fi getPage() {
        return this.page;
    }
}
