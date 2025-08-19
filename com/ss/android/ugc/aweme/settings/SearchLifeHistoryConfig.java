package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes20.dex */
public final class SearchLifeHistoryConfig implements Serializable {

    @SerializedName("enter_from_white_list")
    public final List<String> enterFromWhiteList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_life", "homepage_life_video_detail", "homepage_fresh_search_tab", "life_mall_channel", "life_mall_channel_search", "poi_page", "product_page", "life_dual_idpt", "life_dual_idpt_video_detail", "multi_poi_search_card"});

    @SerializedName("enter_from_second_black_list")
    public List<String> enterFromSecondBlackList = CollectionsKt__CollectionsJVMKt.listOf("880000-全部");

    public final List<String> getEnterFromSecondBlackList() {
        return this.enterFromSecondBlackList;
    }

    public final List<String> getEnterFromWhiteList() {
        return this.enterFromWhiteList;
    }

    public final void setEnterFromSecondBlackList(List<String> list) {
        this.enterFromSecondBlackList = list;
    }
}
