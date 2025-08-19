package com.ss.android.ugc.aweme.discover.model.commodity.selects;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class SortLiveItem extends SortItem {

    @SerializedName("head_icon")
    public Icon img;

    @SerializedName("select_bg_color")
    public String selectBgColor;

    @SerializedName("select_text_color")
    public String selectTextColor;

    @SerializedName("select_head_icon")
    public Icon selectedImg;

    @SerializedName("unselect_bg_color")
    public String unselectBgColor;

    @SerializedName("unselect_text_color")
    public String unselectTextColor;
}
