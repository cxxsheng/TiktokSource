package com.ss.android.ugc.aweme.discover.model.commodity.selects;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import java.util.List;

/* loaded from: classes49.dex */
public final class FilterItem extends SelectItem {
    public static final Companion Companion = new Companion();

    @SerializedName("activity_icon")
    public SearchCommodityTagInfo activityIcon;

    @SerializedName("head_icon")
    public HeadIcon headIcon;

    @SerializedName("select_bg_color")
    public String selectBgColor;

    @SerializedName("select_text_color")
    public String selectTextColor;

    @SerializedName("select_head_icon")
    public HeadIcon selectedHeadIcon;

    @SerializedName("sub_filters")
    public List<SubFilterItem> subFilters;

    @SerializedName("type")
    public int type = -1;

    @SerializedName("unselect_bg_color")
    public String unSelectBgColor;

    @SerializedName("unselect_text_color")
    public String unSelectTextColor;

    public static final class Companion {
    }
}
