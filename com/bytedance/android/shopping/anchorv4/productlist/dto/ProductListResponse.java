package com.bytedance.android.shopping.anchorv4.productlist.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class ProductListResponse extends CommerceBaseResponse {

    @SerializedName("product_list")
    public final List<ProductItem> productList;

    public final List<ProductItem> getProductList() {
        return this.productList;
    }

    public ProductListResponse() {
        this(null);
    }

    public ProductListResponse(List<ProductItem> list) {
        this.productList = list;
    }
}
