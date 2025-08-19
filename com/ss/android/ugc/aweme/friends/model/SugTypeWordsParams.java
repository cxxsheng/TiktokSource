package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class SugTypeWordsParams {

    @SerializedName("query_id")
    public final String queryId;

    @SerializedName("extra_info")
    public final SugWordsExtraInfo wordsExtraInfo;

    public final String getQueryId() {
        return this.queryId;
    }

    public final SugWordsExtraInfo getWordsExtraInfo() {
        return this.wordsExtraInfo;
    }
}
