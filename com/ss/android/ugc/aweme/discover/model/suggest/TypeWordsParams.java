package com.ss.android.ugc.aweme.discover.model.suggest;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes15.dex */
public final class TypeWordsParams {

    @SerializedName("query_id")
    public final String queryId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("extra_info")
    public final WordsExtraInfo wordsExtraInfo;

    public final String getQueryId() {
        return this.queryId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final WordsExtraInfo getWordsExtraInfo() {
        return this.wordsExtraInfo;
    }
}
