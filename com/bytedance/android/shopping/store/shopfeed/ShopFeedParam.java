package com.bytedance.android.shopping.store.shopfeed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ShopFeedParam implements Serializable {

    @SerializedName("tab_type")
    public Integer tabType;

    @SerializedName("sec_shop_id")
    public String secShopId = "";

    @SerializedName("pass_through_params")
    public String passThroughParams = "";

    @SerializedName("pagination_params")
    public String paginationParams = "";

    @SerializedName("preload_num")
    public int preloadNum = 2;

    public final String getPaginationParams() {
        return this.paginationParams;
    }

    public final String getPassThroughParams() {
        return this.passThroughParams;
    }

    public final int getPreloadNum() {
        return this.preloadNum;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public final void setPaginationParams(String str) {
        this.paginationParams = str;
    }

    public final void setPassThroughParams(String str) {
        this.passThroughParams = str;
    }

    public final void setPreloadNum(int i) {
        this.preloadNum = i;
    }

    public final void setSecShopId(String str) {
        this.secShopId = str;
    }

    public final void setTabType(Integer num) {
        this.tabType = num;
    }
}
