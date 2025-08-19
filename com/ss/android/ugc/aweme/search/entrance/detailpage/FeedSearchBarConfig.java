package com.ss.android.ugc.aweme.search.entrance.detailpage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public class FeedSearchBarConfig implements Serializable {

    @SerializedName("search_bar_border_style")
    public int searchBarBorderStyle;

    @SerializedName("search_font_shadow")
    public int searchFontShadow;

    @SerializedName("search_bar_style")
    public int searchBarStyle = 1;

    @SerializedName("search_bar_height")
    public float searchBarHeight = 36.0f;

    @SerializedName("search_bar_alpha")
    public float searchBarAlpha = 0.2f;

    @SerializedName("suggest_word_font_size")
    public float suggestWordFontSize = 15.0f;

    @SerializedName("suggest_word_font_color")
    public String suggestWordFontColor = "#C0FFFFFF";

    @SerializedName("search_btn_font_size")
    public float searchBtnFontSize = 15.0f;

    @SerializedName("search_btn_font_color")
    public String searchBtnFontColor = "#E6FFFFFF";

    @SerializedName("search_btn_show")
    public int searchBtnShow = 1;

    @SerializedName("search_icon_show")
    public int searchIconShow = 1;

    public final float getSearchBarAlpha() {
        return this.searchBarAlpha;
    }

    public final int getSearchBarBorderStyle() {
        return this.searchBarBorderStyle;
    }

    public final float getSearchBarHeight() {
        return this.searchBarHeight;
    }

    public final int getSearchBarStyle() {
        return this.searchBarStyle;
    }

    public final String getSearchBtnFontColor() {
        return this.searchBtnFontColor;
    }

    public final float getSearchBtnFontSize() {
        return this.searchBtnFontSize;
    }

    public final int getSearchBtnShow() {
        return this.searchBtnShow;
    }

    public final int getSearchFontShadow() {
        return this.searchFontShadow;
    }

    public final int getSearchIconShow() {
        return this.searchIconShow;
    }

    public final String getSuggestWordFontColor() {
        return this.suggestWordFontColor;
    }

    public final float getSuggestWordFontSize() {
        return this.suggestWordFontSize;
    }

    public final void setSearchBarAlpha(float f) {
        this.searchBarAlpha = f;
    }

    public final void setSearchBarBorderStyle(int i) {
        this.searchBarBorderStyle = i;
    }

    public final void setSearchBarHeight(float f) {
        this.searchBarHeight = f;
    }

    public final void setSearchBarStyle(int i) {
        this.searchBarStyle = i;
    }

    public final void setSearchBtnFontColor(String str) {
        this.searchBtnFontColor = str;
    }

    public final void setSearchBtnFontSize(float f) {
        this.searchBtnFontSize = f;
    }

    public final void setSearchBtnShow(int i) {
        this.searchBtnShow = i;
    }

    public final void setSearchFontShadow(int i) {
        this.searchFontShadow = i;
    }

    public final void setSearchIconShow(int i) {
        this.searchIconShow = i;
    }

    public final void setSuggestWordFontColor(String str) {
        this.suggestWordFontColor = str;
    }

    public final void setSuggestWordFontSize(float f) {
        this.suggestWordFontSize = f;
    }
}
