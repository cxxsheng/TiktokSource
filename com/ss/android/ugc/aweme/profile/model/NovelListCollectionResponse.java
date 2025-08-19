package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes33.dex */
public final class NovelListCollectionResponse extends BaseResponse {

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("book_list")
    public List<NovelCollectStruct> novelCollectList;

    @SerializedName("sdk_home_page_schema")
    public String sdkHomePageSchema;

    public final List<NovelCollectStruct> LJJLIIIJLJLI() {
        return this.novelCollectList;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.sdkHomePageSchema;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }
}
