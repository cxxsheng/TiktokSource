package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class FeedResponse extends LunaBaseResponse {

    @SerializedName("items")
    public List<NetFeedItem> a;

    @SerializedName("has_more")
    public Boolean b;

    public final Boolean getHasMore() {
        return this.b;
    }

    public final List<NetFeedItem> getItems() {
        return this.a;
    }

    public FeedResponse() {
        this(null, null);
    }

    public FeedResponse(List<NetFeedItem> list, Boolean bool) {
        this.a = list;
        this.b = bool;
    }
}
