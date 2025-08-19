package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes13.dex */
public final class SearchUserAweme {

    @SerializedName("item")
    public Aweme aweme;

    @SerializedName("type")
    public int type;

    public final Aweme LIZ() {
        return this.aweme;
    }
}
