package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class SearchMiddlePageSettingDetail {

    @SerializedName("enable_show_search_middle_page_guess_view_setting")
    public final boolean enableShowSearchMiddlePageGuessViewSetting;

    @SerializedName("setting_search_middle_page_guess_view_title_text")
    public final String setGuessViewTitleText = "搜索中间页默认导航";

    @SerializedName("setting_search_middle_page_show_guess_view_title_text")
    public final String showGuessViewTitleText = "搜索中间页展示猜你想看";

    @SerializedName("setting_search_middle_page_default_landing_tab_items")
    public final String[] defaultLandingTabItems = {"猜你想看", "抖音热榜"};

    @SerializedName("setting_select_guess_view_tab_img")
    public final String selectGuessViewTabImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_select_guess_view_tab_img.png";

    @SerializedName("setting_select_guess_view_tab_night_img")
    public final String selectGuessViewTabNightImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_select_guess_view_tab_night_img.png";

    @SerializedName("setting_select_hot_tab_with_guess_view_img")
    public final String selectHotTabWithGuessViewImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_select_hot_tab_with_guess_view_img.png";

    @SerializedName("setting_select_hot_tab_with_guess_view_night_img")
    public final String selectHotTabWithGuessViewNightImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_select_hot_tab_with_guess_view_night_img.png";

    @SerializedName("setting_select_hot_tab_without_guess_view_img")
    public final String selectHotTabWithoutGuessViewImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_select_hot_tab_without_guess_view_img.png";

    @SerializedName("setting_select_hot_tab_without_guess_view_night_img")
    public final String selectHotTabWithoutGuessViewNightImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_select_hot_tab_without_guess_view_night_img.png";

    @SerializedName("setting_no_default_landing_tab_img")
    public final String noDefaultLandingTabImg = "https://lf3-static.bytednsdoc.com/obj/eden-cn/27eh7uhopgnuhd/setting_no_default_landing_tab_img.png";

    @SerializedName("setting_no_default_landing_tab_night_img")
    public final String noDefaultLandingTabNightImg = "https://www.img8.com";

    public final String[] getDefaultLandingTabItems() {
        return this.defaultLandingTabItems;
    }

    public final boolean getEnableShowSearchMiddlePageGuessViewSetting() {
        return this.enableShowSearchMiddlePageGuessViewSetting;
    }

    public final String getNoDefaultLandingTabImg() {
        return this.noDefaultLandingTabImg;
    }

    public final String getNoDefaultLandingTabNightImg() {
        return this.noDefaultLandingTabNightImg;
    }

    public final String getSelectGuessViewTabImg() {
        return this.selectGuessViewTabImg;
    }

    public final String getSelectGuessViewTabNightImg() {
        return this.selectGuessViewTabNightImg;
    }

    public final String getSelectHotTabWithGuessViewImg() {
        return this.selectHotTabWithGuessViewImg;
    }

    public final String getSelectHotTabWithGuessViewNightImg() {
        return this.selectHotTabWithGuessViewNightImg;
    }

    public final String getSelectHotTabWithoutGuessViewImg() {
        return this.selectHotTabWithoutGuessViewImg;
    }

    public final String getSelectHotTabWithoutGuessViewNightImg() {
        return this.selectHotTabWithoutGuessViewNightImg;
    }

    public final String getSetGuessViewTitleText() {
        return this.setGuessViewTitleText;
    }

    public final String getShowGuessViewTitleText() {
        return this.showGuessViewTitleText;
    }
}
