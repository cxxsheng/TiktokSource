package com.ss.android.ugc.aweme.profile.videocover;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes33.dex */
public final class RecommendItemList extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("aweme_source_text")
    public String b;

    @SerializedName("router_schema")
    public String c;

    public final List<Aweme> getItems() {
        return this.a;
    }

    public final String getSchema() {
        return this.c;
    }

    public final String getText() {
        return this.b;
    }
}
