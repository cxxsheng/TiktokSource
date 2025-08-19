package com.ss.android.ugc.aweme.search.tag.network.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchLongpressTagResponse implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extraInfo;

    @SerializedName("tag_infos")
    public List<SearchVTagInfo> tags;
}
