package com.ss.android.ugc.aweme.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class SearchGoldFinishLinkInfo {

    @SerializedName("search_query")
    public final String LIZ;

    @SerializedName("current_gold_task_type")
    public final String LIZIZ;

    public final String getCurrentGoldTaskType() {
        return this.LIZIZ;
    }

    public final String getSearchQuery() {
        return this.LIZ;
    }

    public SearchGoldFinishLinkInfo() {
        this(null, null);
    }

    public SearchGoldFinishLinkInfo(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
