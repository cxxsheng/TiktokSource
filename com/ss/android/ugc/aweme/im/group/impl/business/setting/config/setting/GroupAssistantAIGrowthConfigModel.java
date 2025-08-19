package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupAssistantAIGrowthConfigModel implements Serializable {

    @SerializedName("action_text")
    public String action;

    @SerializedName("link_text")
    public String linkText;

    @SerializedName("link_schema")
    public String schema = "sslocal://webview/?url=https%3A%2F%2Flf3-cdn-tos.draftstatic.com%2Fobj%2Fies-hotsoon-draft%2FNowCN%2F3d248fad-c354-4aa4-992f-093ccaaf8693.html%3Fhide_nav_bar%3D1&mix_container_type=annie&title=%E7%BE%A4%E8%81%8AAI%E5%8A%9F%E8%83%BD%E4%BD%BF%E7%94%A8%E9%A1%BB%E7%9F%A5&show_more_button=0";

    @SerializedName("subtitle_text")
    public String subTitle;

    @SerializedName("title_text")
    public String title;

    public final String getAction() {
        return this.action;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getSchema() {
        return this.schema;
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

    public final void setLinkText(String str) {
        this.linkText = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
