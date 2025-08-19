package com.ss.android.ugc.aweme.video.hashtag;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public final class SearchSugChallengeList extends BaseResponse {

    @SerializedName("sug_list")
    public List<SearchSugChallenge> a = new ArrayList();
    public String b = "";

    @SerializedName("is_match")
    public boolean c;

    @SerializedName("words_query_record")
    public final RecommendWordMob d;

    @SerializedName("log_pb")
    public LogPbBean e;

    public final LogPbBean LJJLIIIJLJLI() {
        return this.e;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final List<SearchSugChallenge> getItems() {
        return this.a;
    }

    public final RecommendWordMob getRecommendWordMob() {
        return this.d;
    }

    public final void setItems(List<SearchSugChallenge> list) {
        this.a = list;
    }
}
