package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes14.dex */
public final class DppPauseModeConfig {

    @SerializedName("allow_aweme_types")
    public List<Integer> allowAwemeTypes;

    @SerializedName("enable")
    public final Integer enable;

    @SerializedName("enable_close")
    public final Integer enableClose;

    @SerializedName("enable_scroll")
    public final Integer enableScroll;

    @SerializedName("enable_show_words_count")
    public final Integer enableShowWordsCount;

    @SerializedName("position_type")
    public final Integer positionType;

    @SerializedName("setting_header_img")
    public final String settingHeaderImg;

    @SerializedName("style")
    public final Integer style;

    public final List<Integer> getAllowAwemeTypes() {
        return this.allowAwemeTypes;
    }

    public final Integer getEnable() {
        return this.enable;
    }

    public final Integer getEnableClose() {
        return this.enableClose;
    }

    public final Integer getEnableScroll() {
        return this.enableScroll;
    }

    public final Integer getEnableShowWordsCount() {
        return this.enableShowWordsCount;
    }

    public final Integer getPositionType() {
        return this.positionType;
    }

    public final String getSettingHeaderImg() {
        return this.settingHeaderImg;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final void setAllowAwemeTypes(List<Integer> list) {
        this.allowAwemeTypes = list;
    }
}
