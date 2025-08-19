package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupAssistantAISummaryConfigModel implements Serializable {

    @SerializedName("action_text")
    public String action;

    @SerializedName("subtitle_text")
    public String subTitle;

    @SerializedName("title_text")
    public String title;

    public final String getAction() {
        return this.action;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
