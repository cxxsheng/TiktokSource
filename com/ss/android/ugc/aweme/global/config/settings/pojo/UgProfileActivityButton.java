package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class UgProfileActivityButton {

    @SerializedName("h5_link")
    public String h5Link;

    @SerializedName("resource_url")
    public UrlModel resourceUrl;

    @SerializedName("show_scenery")
    public Integer showScenery;

    @SerializedName("tab_bubble_text")
    public String tabBubbleText;

    @SerializedName("time_limit")
    public Integer timeLimit;

    public String getH5Link() {
        return this.h5Link;
    }

    public UrlModel getResourceUrl() {
        return this.resourceUrl;
    }

    public Integer getShowScenery() throws NullValueException {
        Integer num = this.showScenery;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getTabBubbleText() throws NullValueException {
        String str = this.tabBubbleText;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getTimeLimit() throws NullValueException {
        Integer num = this.timeLimit;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
