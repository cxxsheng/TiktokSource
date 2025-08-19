package com.bytedance.android.shopping.store.tabkit.mixframe;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECTabKitMixFrameResponse extends CommerceBaseResponse {

    @SerializedName("biz_config")
    public BizConfig bizConfig;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hybrid_list")
    public HybridListDTO hybridList;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("pass_through_params")
    public Map<String, String> passThroughParams;

    public final BizConfig getBizConfig() {
        return this.bizConfig;
    }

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

    public final Map<String, String> getPassThroughParams() {
        return this.passThroughParams;
    }

    public final void setBizConfig(BizConfig bizConfig) {
        this.bizConfig = bizConfig;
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

    public final void setPassThroughParams(Map<String, String> map) {
        this.passThroughParams = map;
    }
}
