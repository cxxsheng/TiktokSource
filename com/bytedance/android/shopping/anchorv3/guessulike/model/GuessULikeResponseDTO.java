package com.bytedance.android.shopping.anchorv3.guessulike.model;

import X.C332620Cu9;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes53.dex */
public final class GuessULikeResponseDTO extends CommerceBaseResponse {

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final GuessULikeExtraInfo extra;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    @SerializedName("item_cards")
    public final List<C332620Cu9> productList = CollectionsKt__CollectionsKt.emptyList();

    public final int getCursor() {
        return this.cursor;
    }

    public final GuessULikeExtraInfo getExtra() {
        return this.extra;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final List<C332620Cu9> getProductList() {
        return this.productList;
    }
}
