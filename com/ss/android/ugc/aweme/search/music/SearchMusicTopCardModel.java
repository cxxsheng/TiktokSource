package com.ss.android.ugc.aweme.search.music;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchMusicTopCardModel extends SearchMixFeed {

    @SerializedName("card_type")
    public final int a;

    @SerializedName("card_name")
    public final String b;

    @SerializedName("items")
    public final List<SearchMusicHeaderInfoItem> c;

    @SerializedName("search_result_id")
    public final String d;

    @SerializedName("is_play_all")
    public final boolean e = true;
}
