package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes38.dex */
public final class NearbyPoiAwemeFeedResponse extends PoiAwemeFeedResponse {

    @SerializedName("hot_spot_first_aweme_list")
    public List<Aweme> w;

    @SerializedName("item_total_count")
    public Integer x;

    @SerializedName("hot_rank_version")
    public String y;

    public final List<Aweme> LJLIL() {
        return this.w;
    }

    public final Integer LJLILLLLZI() {
        return this.x;
    }

    public final String LJLJJI() {
        return this.y;
    }

    public NearbyPoiAwemeFeedResponse() {
        this(new ArrayList(), null, null);
    }

    public NearbyPoiAwemeFeedResponse(List<Aweme> list, Integer num, String str) {
        super(null, new ArrayList(), 0, 0, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null);
        this.w = list;
        this.x = num;
        this.y = str;
    }
}
