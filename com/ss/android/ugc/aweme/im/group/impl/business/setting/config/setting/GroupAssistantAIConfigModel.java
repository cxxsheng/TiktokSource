package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupAssistantAIConfigModel implements Serializable {

    @SerializedName("action_text")
    public String action;

    @SerializedName("link_text")
    public String linkText;

    @SerializedName("subtitle_text")
    public String subTitle;

    @SerializedName("title_text")
    public String title;

    @SerializedName("image_light")
    public String imgLight = "https://p6.douyinpic.com/aweme-client-static-resource/group_assistant_ai_guide_light.png~tplv-obj.image";

    @SerializedName("image_dark")
    public String imgDark = "https://p9.douyinpic.com/aweme-client-static-resource/group_assistant_ai_guide_dark.png~tplv-obj.image";

    @SerializedName("link_schema")
    public String linkSchema = "sslocal://webview/?url=https%3A%2F%2Flf3-cdn-tos.draftstatic.com%2Fobj%2Fies-hotsoon-draft%2FNowCN%2F3d248fad-c354-4aa4-992f-093ccaaf8693.html%3Fhide_nav_bar%3D1&mix_container_type=annie&title=%E7%BE%A4%E8%81%8AAI%E5%8A%9F%E8%83%BD%E4%BD%BF%E7%94%A8%E9%A1%BB%E7%9F%A5&show_more_button=0";

    public final String getAction() {
        return this.action;
    }

    public final String getImgDark() {
        return this.imgDark;
    }

    public final String getImgLight() {
        return this.imgLight;
    }

    public final String getLinkSchema() {
        return this.linkSchema;
    }

    public final String getLinkText() {
        return this.linkText;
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

    public final void setImgDark(String str) {
        this.imgDark = str;
    }

    public final void setImgLight(String str) {
        this.imgLight = str;
    }

    public final void setLinkSchema(String str) {
        this.linkSchema = str;
    }

    public final void setLinkText(String str) {
        this.linkText = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
