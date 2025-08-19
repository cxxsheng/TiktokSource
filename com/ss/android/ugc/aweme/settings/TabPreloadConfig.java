package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ItemPreloadConfig;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class TabPreloadConfig implements Serializable {

    @SerializedName("config")
    public ItemPreloadConfig config;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_repeat_search")
    public boolean enableRepeatSearch;

    public final ItemPreloadConfig getConfig() {
        return this.config;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableRepeatSearch() {
        return this.enableRepeatSearch;
    }

    public final void setConfig(ItemPreloadConfig itemPreloadConfig) {
        this.config = itemPreloadConfig;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableRepeatSearch(boolean z) {
        this.enableRepeatSearch = z;
    }
}
