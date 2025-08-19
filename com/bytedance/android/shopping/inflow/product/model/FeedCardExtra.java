package com.bytedance.android.shopping.inflow.product.model;

import X.C0DNZ;
import X.C342230DNa;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeedCardExtra implements Serializable {
    public static final C342230DNa Companion = new Object() { // from class: X.0DNa
    };
    public static final long serialVersionUID = -23712;

    @SerializedName("cart_info")
    public final FeedCardCartInfo cartInfo;

    @SerializedName("inner_flow_page_style")
    public final C0DNZ innerFlowPageStyle;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    public final FeedCardCartInfo getCartInfo() {
        return this.cartInfo;
    }

    public final C0DNZ getInnerFlowPageStyle() {
        return this.innerFlowPageStyle;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }
}
