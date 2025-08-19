package com.ss.android.ugc.aweme.discover.tab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchCommodityTabList {

    @SerializedName("tab_list")
    public List<TabFeedModel> LIZ;

    @SerializedName("guide_icon_info")
    public GuideIconInfo LIZIZ;

    @SerializedName("origin_tab_list")
    public String LIZJ;

    @SerializedName("need_hide_tab")
    public Boolean LIZLLL;

    @SerializedName("force_update")
    public Boolean LJ;

    @SerializedName("show_tab_filter_card")
    public Boolean LJFF;

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public final List<TabFeedModel> LIZLLL() {
        return this.LIZ;
    }

    public final Boolean LJ() {
        return this.LIZLLL;
    }

    public final GuideIconInfo getGuideIconInfo() {
        return this.LIZIZ;
    }

    public SearchCommodityTabList() {
        Boolean bool = Boolean.FALSE;
        this.LIZLLL = bool;
        this.LJ = bool;
        this.LJFF = bool;
    }
}
