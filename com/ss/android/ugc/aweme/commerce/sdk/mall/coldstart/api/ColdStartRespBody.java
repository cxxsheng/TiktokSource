package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ColdStartRespBody extends CommerceBaseResponse {

    @SerializedName("base")
    public final Object base;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    @SerializedName("preload_resource")
    public final ECMarketingPreloadResourceModel preloadResource;

    @SerializedName("top_multi_tab")
    public final TabListBffData topMultiTab;

    public final Object getBase() {
        return this.base;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final ECMarketingPreloadResourceModel getPreloadResource() {
        return this.preloadResource;
    }

    public final TabListBffData getTopMultiTab() {
        return this.topMultiTab;
    }
}
