package com.bytedance.android.shopping.store.home.entity;

import X.C0NR2;
import X.C0NR7;
import X.C366701Nu;
import X.C598450NSm;
import X.C604900NhF;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreProductTabDTO implements Serializable {

    @SerializedName("biz_extra")
    public final Map<String, String> bizExtra;

    @SerializedName("bottom_module_params")
    public final String bottomModuleParams;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("force_product_layout")
    public final Integer forceProductLayout;

    @SerializedName("good_types")
    public final List<C598450NSm> goodTypes;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("hybrid_list")
    public ECHybridListDTO hybridList;

    @SerializedName("hybrid_params")
    public String hybridParams;

    @SerializedName("product_layout")
    public final Integer layout;

    @SerializedName("pagination_params")
    public String paginationParams;

    @SerializedName("pick_types")
    public final List<Object> pickTypes;

    @SerializedName("product_tab_component")
    public final ECShopHeadInfoBlock productTabComponent;

    @SerializedName("product_video_component")
    public final Map<String, Object> productVideoComponent;

    @SerializedName("products")
    public final List<C604900NhF> products;

    @SerializedName("promotion")
    public final C366701Nu promotion;

    @SerializedName("bottom_module_type")
    public final Integer recommendModuleType;

    @SerializedName("select_buttons")
    public final List<C0NR2> selectButtons;

    @SerializedName("sort_types")
    public final List<C0NR7> sortTypes;

    @SerializedName("product_style_type")
    public final Integer styleType;

    @SerializedName("toast")
    public final String toast;

    public final Map<String, String> getBizExtra() {
        return this.bizExtra;
    }

    public final String getBottomModuleParams() {
        return this.bottomModuleParams;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final Integer getForceProductLayout() {
        return this.forceProductLayout;
    }

    public final List<C598450NSm> getGoodTypes() {
        return this.goodTypes;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final ECHybridListDTO getHybridList() {
        return this.hybridList;
    }

    public final String getHybridParams() {
        return this.hybridParams;
    }

    public final Integer getLayout() {
        return this.layout;
    }

    public final String getPaginationParams() {
        return this.paginationParams;
    }

    public final List<Object> getPickTypes() {
        return this.pickTypes;
    }

    public final ECShopHeadInfoBlock getProductTabComponent() {
        return this.productTabComponent;
    }

    public final Map<String, Object> getProductVideoComponent() {
        return this.productVideoComponent;
    }

    public final List<C604900NhF> getProducts() {
        return this.products;
    }

    public final C366701Nu getPromotion() {
        return this.promotion;
    }

    public final Integer getRecommendModuleType() {
        return this.recommendModuleType;
    }

    public final List<C0NR2> getSelectButtons() {
        return this.selectButtons;
    }

    public final List<C0NR7> getSortTypes() {
        return this.sortTypes;
    }

    public final Integer getStyleType() {
        return this.styleType;
    }

    public final String getToast() {
        return this.toast;
    }

    public final void setHybridList(ECHybridListDTO eCHybridListDTO) {
        this.hybridList = eCHybridListDTO;
    }

    public final void setHybridParams(String str) {
        this.hybridParams = str;
    }

    public final void setPaginationParams(String str) {
        this.paginationParams = str;
    }
}
