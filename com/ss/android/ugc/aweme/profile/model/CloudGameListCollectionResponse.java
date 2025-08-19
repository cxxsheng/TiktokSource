package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameCollectStruct;
import java.util.List;

/* loaded from: classes.dex */
public class CloudGameListCollectionResponse extends BaseResponse {

    @SerializedName("cloud_game_list")
    public List<CloudGameCollectStruct> cloudGameCollectList;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    public final List<CloudGameCollectStruct> LJJLIIIJLJLI() {
        return this.cloudGameCollectList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }
}
