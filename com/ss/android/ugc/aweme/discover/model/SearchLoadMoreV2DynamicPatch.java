package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchLoadMoreV2DynamicPatch {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    public final List<Aweme> LIZ() {
        return this.awemeList;
    }

    public final void LIZIZ(List<Aweme> list) {
        this.awemeList = list;
    }
}
