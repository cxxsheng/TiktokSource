package com.bytedance.android.shopping.inflow.product.model;

import X.C0DNW;
import X.C0DQ7;
import X.C342030DMg;
import X.C343070DQg;
import X.C343110DQk;
import X.C343160DQp;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeedCard implements Serializable {
    public static final C0DNW Companion = new Object() { // from class: X.0DNW
    };
    public static final long serialVersionUID = -23711;

    @SerializedName("coupon")
    public final C343110DQk coupon;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public FeedCardExtra extra;

    @SerializedName("live")
    public final C343160DQp live;

    @SerializedName("promotion")
    public FeedCardProduct product;

    @SerializedName("product")
    public C0DQ7 productV2;
    public C342030DMg respExtra;

    @SerializedName("shop")
    public final C343070DQg store;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user")
    public final FeedCardUser user;

    public final C343110DQk getCoupon() {
        return this.coupon;
    }

    public final FeedCardExtra getExtra() {
        return this.extra;
    }

    public final C343160DQp getLive() {
        return this.live;
    }

    public final FeedCardProduct getProduct() {
        return this.product;
    }

    public final C0DQ7 getProductV2() {
        return this.productV2;
    }

    public final C342030DMg getRespExtra() {
        return this.respExtra;
    }

    public final C343070DQg getStore() {
        return this.store;
    }

    public final Integer getType() {
        return this.type;
    }

    public final FeedCardUser getUser() {
        return this.user;
    }

    public final void setExtra(FeedCardExtra feedCardExtra) {
        this.extra = feedCardExtra;
    }

    public final void setProduct(FeedCardProduct feedCardProduct) {
        this.product = feedCardProduct;
    }

    public final void setProductV2(C0DQ7 c0dq7) {
        this.productV2 = c0dq7;
    }

    public final void setRespExtra(C342030DMg c342030DMg) {
        this.respExtra = c342030DMg;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
