package com.ss.android.ugc.aweme.search.tag.network.model.request;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchVTagRequest implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("extra_info")
    public String extraInfo;
}
