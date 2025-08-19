package com.ss.android.ugc.aweme.hotspot.feedconfig.medium;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class MediumSearchListResponse extends BaseResponse implements Serializable {

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("offset")
    public final int offset;

    @SerializedName("word_list")
    public final List<HotSearchItem> wordList;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final List<HotSearchItem> getWordList() {
        return this.wordList;
    }
}
