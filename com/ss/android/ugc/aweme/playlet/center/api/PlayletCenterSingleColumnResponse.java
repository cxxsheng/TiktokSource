package com.ss.android.ugc.aweme.playlet.center.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes42.dex */
public final class PlayletCenterSingleColumnResponse extends BaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("aweme_list")
    public List<Aweme> list;

    @SerializedName("offset")
    public long offset;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<Aweme> getList() {
        return this.list;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setList(List<Aweme> list) {
        this.list = list;
    }

    public final void setOffset(long j) {
        this.offset = j;
    }
}
