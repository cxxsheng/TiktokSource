package com.bytedance.android.shopping.searchsimilar.model;

import X.C0DE8;
import X.C339140DBd;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public final class SimilarProductResponse extends CommerceBaseResponse {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C339140DBd extra;

    @SerializedName("page")
    public final Page page;

    @SerializedName("penetrate_data")
    public final String penetrateData;

    @SerializedName("product_frame")
    public final List<ProductFrame> productFrameList = new ArrayList();

    @SerializedName("feed")
    public final List<C0DE8> similarProductItems = new ArrayList();

    @SerializedName("sort_rule_info")
    public final List<SortRuleInfo> sortRuleInfoList = new ArrayList();

    @SerializedName("dislike_info")
    public final List<DislikeType> dislikeTypeList = new ArrayList();

    public final List<DislikeType> getDislikeTypeList() {
        return this.dislikeTypeList;
    }

    public final C339140DBd getExtra() {
        return this.extra;
    }

    public final Page getPage() {
        return this.page;
    }

    public final String getPenetrateData() {
        return this.penetrateData;
    }

    public final List<ProductFrame> getProductFrameList() {
        return this.productFrameList;
    }

    public final List<C0DE8> getSimilarProductItems() {
        return this.similarProductItems;
    }

    public final List<SortRuleInfo> getSortRuleInfoList() {
        return this.sortRuleInfoList;
    }
}
