package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public final class SearchAwemeResult {

    @SerializedName("aweme_details")
    public final List<SearchAwemeList> data;

    public final List<SearchAwemeList> LIZ() {
        return this.data;
    }
}
