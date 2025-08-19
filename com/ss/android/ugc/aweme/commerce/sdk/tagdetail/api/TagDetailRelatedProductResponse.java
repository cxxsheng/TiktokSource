package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api;

import X.C0EQB;
import X.C20628315h0;
import X.C20633415hp;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes38.dex */
public final class TagDetailRelatedProductResponse extends CommerceBaseResponse {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C0EQB extra;

    @SerializedName("global_doodle_config")
    public final C20633415hp globalDoodleConfig;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("log_pb")
    public final LogPbData imprId;

    @SerializedName("items")
    public final List<C20628315h0> productCards;

    public final C0EQB getExtra() {
        return this.extra;
    }

    public final C20633415hp getGlobalDoodleConfig() {
        return this.globalDoodleConfig;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPbData getImprId() {
        return this.imprId;
    }

    public final List<C20628315h0> getProductCards() {
        return this.productCards;
    }
}
