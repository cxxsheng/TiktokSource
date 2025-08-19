package com.ss.android.ugc.aweme.emoji.store.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes53.dex */
public final class ResourceHandleResponse extends BaseResponse {

    @SerializedName("reach_limit")
    public boolean reachLimit;

    @SerializedName("resources_info")
    public Map<String, ResourceInfo> resourcesConfig;

    public final boolean getReachLimit() {
        return this.reachLimit;
    }

    public final Map<String, ResourceInfo> getResourcesConfig() {
        return this.resourcesConfig;
    }

    public final void setReachLimit(boolean z) {
        this.reachLimit = z;
    }

    public final void setResourcesConfig(Map<String, ResourceInfo> map) {
        this.resourcesConfig = map;
    }
}
