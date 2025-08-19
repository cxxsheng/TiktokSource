package com.bytedance.android.shopping.store.hybridproduct.dto;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECShopProductListBffResponseDTO extends CommerceBaseResponse {

    @SerializedName("biz_extra")
    public Map<String, String> bizExtra;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hybrid_list")
    public ECHybridListDTO hybridList;
    public boolean isDynamicInsert;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("pagination_params")
    public String paginationParams;

    @SerializedName("toast")
    public String toast;

    public final Map<String, String> getBizExtra() {
        return this.bizExtra;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final ECHybridListDTO getHybridList() {
        return this.hybridList;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getPaginationParams() {
        return this.paginationParams;
    }

    public final String getToast() {
        return this.toast;
    }

    public final boolean isDynamicInsert() {
        return this.isDynamicInsert;
    }

    public final void setBizExtra(Map<String, String> map) {
        this.bizExtra = map;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setDynamicInsert(boolean z) {
        this.isDynamicInsert = z;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHybridList(ECHybridListDTO eCHybridListDTO) {
        this.hybridList = eCHybridListDTO;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setPaginationParams(String str) {
        this.paginationParams = str;
    }

    public final void setToast(String str) {
        this.toast = str;
    }
}
