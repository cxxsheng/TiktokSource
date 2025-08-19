package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class OriginChannelTab {

    @SerializedName("channel_tab_id")
    public Integer channelTabId;

    @SerializedName("i18n_name")
    public String i18nName;

    @SerializedName("name")
    public String name;

    public Integer getChannelTabId() {
        return this.channelTabId;
    }

    public String getI18nName() {
        return this.i18nName;
    }

    public String getName() {
        return this.name;
    }
}
