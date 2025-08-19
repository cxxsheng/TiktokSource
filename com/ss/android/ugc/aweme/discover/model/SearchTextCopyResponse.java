package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyItem;
import java.util.List;

/* loaded from: classes54.dex */
public final class SearchTextCopyResponse {

    @SerializedName("err_msg")
    public String errMsg;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("data")
    public List<SearchTextCopyItem> textCopyItems;

    public final List<SearchTextCopyItem> LIZ() {
        return this.textCopyItems;
    }
}
