package com.bytedance.android.shopping.inflow.common.model;

import X.C0DNV;
import X.C342030DMg;
import com.bytedance.android.shopping.inflow.product.model.FeedCardExtra;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class MixedFeedCard implements Serializable {
    public static final C0DNV Companion = new Object() { // from class: X.0DNV
    };

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public FeedCardExtra extra;

    @SerializedName("id")
    public final String id;
    public boolean isFake;

    @SerializedName("promotion")
    public FeedCardProduct promotion;
    public C342030DMg respExtra;

    @SerializedName("type")
    public Integer type;

    public final FeedCardExtra getExtra() {
        return this.extra;
    }

    public final String getId() {
        return this.id;
    }

    public final FeedCardProduct getPromotion() {
        return this.promotion;
    }

    public final C342030DMg getRespExtra() {
        return this.respExtra;
    }

    public final Integer getType() {
        return this.type;
    }

    public final boolean isFake() {
        return this.isFake;
    }

    public final void setExtra(FeedCardExtra feedCardExtra) {
        this.extra = feedCardExtra;
    }

    public final void setFake(boolean z) {
        this.isFake = z;
    }

    public final void setPromotion(FeedCardProduct feedCardProduct) {
        this.promotion = feedCardProduct;
    }

    public final void setRespExtra(C342030DMg c342030DMg) {
        this.respExtra = c342030DMg;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
