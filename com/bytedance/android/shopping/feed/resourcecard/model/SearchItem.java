package com.bytedance.android.shopping.feed.resourcecard.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SearchItem implements Serializable {

    @SerializedName("img")
    public final ECUrlModel img;

    @SerializedName("jump_url")
    public final ECUrlModel jumpUrl;

    @SerializedName("keyword")
    public final String keyword;

    @SerializedName("product_id")
    public final Long productId;

    @SerializedName("query_id")
    public final String queryId;

    public final ECUrlModel getImg() {
        return this.img;
    }

    public final ECUrlModel getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final String getQueryId() {
        return this.queryId;
    }
}
