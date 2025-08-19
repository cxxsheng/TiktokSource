package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import X.C09KK;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes45.dex */
public final class RecommendResp extends LVTBaseResponse {

    @SerializedName("episode_list")
    public final List<C09KK> data;

    @SerializedName("has_more")
    public final boolean hasMore;

    public final List<C09KK> getData() {
        return this.data;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse
    public int getDataCount() {
        List<C09KK> list = this.data;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
