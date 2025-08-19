package com.bytedance.android.shopping.visualsearch.data.remote;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class VisualSearchResponse extends CommerceBaseResponse {

    @SerializedName("other_index")
    public final int otherIndex;

    @SerializedName("products_category")
    public final List<VisualSearchResult> productsCategory;

    @SerializedName("products_full")
    public final VisualSearchResult productsFull;

    @SerializedName("with_detect")
    public final boolean withDetect;

    public final int getOtherIndex() {
        return this.otherIndex;
    }

    public final List<VisualSearchResult> getProductsCategory() {
        return this.productsCategory;
    }

    public final VisualSearchResult getProductsFull() {
        return this.productsFull;
    }

    public final boolean getWithDetect() {
        return this.withDetect;
    }

    public VisualSearchResponse() {
        this(false, null, null, 0);
    }

    public VisualSearchResponse(boolean z, VisualSearchResult visualSearchResult, List<VisualSearchResult> list, int i) {
        this.withDetect = z;
        this.productsFull = visualSearchResult;
        this.productsCategory = list;
        this.otherIndex = i;
    }
}
