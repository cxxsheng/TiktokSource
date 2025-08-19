package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class GroupAssistantAIDialogConfigModel implements Serializable {

    @SerializedName("action_text")
    public final String action;

    @SerializedName("subtitle_text")
    public final String subTitle;

    @SerializedName("title_text")
    public final String title;

    public final String getAction() {
        return this.action;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public GroupAssistantAIDialogConfigModel() {
        this(null, null, null);
    }

    public GroupAssistantAIDialogConfigModel(String str, String str2, String str3) {
        this.title = str;
        this.subTitle = str2;
        this.action = str3;
    }
}
