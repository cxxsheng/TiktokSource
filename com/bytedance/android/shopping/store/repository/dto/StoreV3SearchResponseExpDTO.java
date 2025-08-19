package com.bytedance.android.shopping.store.repository.dto;

import X.C0NR7;
import X.C604900NhF;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.store.search.repository.dto.LogPbDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class StoreV3SearchResponseExpDTO extends CommerceBaseResponse {

    @SerializedName("count")
    public final Integer count;

    @SerializedName("cursor")
    public final Integer cursor;

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("log_pb")
    public final LogPbDTO logPb;

    @SerializedName("products")
    public final List<C604900NhF> products;

    @SerializedName("recommend_products")
    public final List<C604900NhF> recommendProducts;

    @SerializedName("rows")
    public final List<Object> rows;

    @SerializedName("search_hint")
    public final String searchHint;

    @SerializedName("sort_types")
    public final List<C0NR7> sortTypes;

    public final Integer getCount() {
        return this.count;
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPbDTO getLogPb() {
        return this.logPb;
    }

    public final List<C604900NhF> getProducts() {
        return this.products;
    }

    public final List<C604900NhF> getRecommendProducts() {
        return this.recommendProducts;
    }

    public final List<Object> getRows() {
        return this.rows;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final List<C0NR7> getSortTypes() {
        return this.sortTypes;
    }
}
