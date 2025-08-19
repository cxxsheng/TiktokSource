package com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public final class TeenContentAlbumListResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public final List<Aweme> a;

    @SerializedName("min_cursor")
    public final int b;

    @SerializedName("max_cursor")
    public final int c;

    @SerializedName("has_more")
    public final boolean d;

    @SerializedName("log_pb")
    public final LogPbBean e;

    @SerializedName("next_page_token")
    public final String f;

    public final int LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.d;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    public final int getMinCursor() {
        return this.b;
    }
}
