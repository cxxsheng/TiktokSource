package com.ss.android.ugc.aweme.emoji.store.store.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class EmojiStoreSearchRequest implements Serializable {

    @SerializedName("count")
    public int count;

    @SerializedName("query")
    public String keyword;

    @SerializedName("offset")
    public int offset;

    @SerializedName("search_id")
    public String searchId;

    public final int getCount() {
        return this.count;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }
}
