package com.bytedance.android.shopping.store.moments.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreMomentResponse extends CommerceBaseResponse {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hybrid_list")
    public HybridListDTO hybridList;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final HybridListDTO getHybridList() {
        return this.hybridList;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHybridList(HybridListDTO hybridListDTO) {
        this.hybridList = hybridListDTO;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }
}
