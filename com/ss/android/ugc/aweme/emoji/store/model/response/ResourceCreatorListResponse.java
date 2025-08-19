package com.ss.android.ugc.aweme.emoji.store.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import java.util.List;

/* loaded from: classes29.dex */
public final class ResourceCreatorListResponse extends BaseResponse {

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("next_cursor")
    public Long nextCursor;

    @SerializedName("store_resources")
    public List<? extends Resources> resourcesList;

    @SerializedName("total_count")
    public Long totalCount;

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final Long getNextCursor() {
        return this.nextCursor;
    }

    public final List<Resources> getResourcesList() {
        return this.resourcesList;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setNextCursor(Long l) {
        this.nextCursor = l;
    }

    public final void setResourcesList(List<? extends Resources> list) {
        this.resourcesList = list;
    }

    public final void setTotalCount(Long l) {
        this.totalCount = l;
    }
}
