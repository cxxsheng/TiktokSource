package com.ss.android.ugc.aweme.emoji.store.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes5.dex */
public final class ResourceDetailResponse extends BaseResponse {

    @SerializedName("resources")
    public List<com.ss.android.ugc.aweme.emoji.shop.ResourceInfo> resourcesList;

    public final List<com.ss.android.ugc.aweme.emoji.shop.ResourceInfo> getResourcesList() {
        return this.resourcesList;
    }

    public final void setResourcesList(List<com.ss.android.ugc.aweme.emoji.shop.ResourceInfo> list) {
        this.resourcesList = list;
    }
}
