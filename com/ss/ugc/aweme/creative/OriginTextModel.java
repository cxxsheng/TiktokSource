package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class OriginTextModel implements Serializable {

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_effect_id")
    public String bgEffectId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("hashtag_text")
    public String hashtagText;

    @SerializedName("init_type")
    public Integer initType;

    @SerializedName("is_ai_text")
    public Boolean isAiText;

    @SerializedName("is_origin_text")
    public boolean isOriginText;

    @SerializedName("placeholder_text")
    public String placeholderText;

    @SerializedName("tab_type")
    public Integer tabType;

    @SerializedName("text_color")
    public String textColor;

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBgEffectId() {
        return this.bgEffectId;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHashtagText() {
        return this.hashtagText;
    }

    public final Integer getInitType() {
        return this.initType;
    }

    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Boolean isAiText() {
        return this.isAiText;
    }

    public final boolean isOriginText() {
        return this.isOriginText;
    }

    public OriginTextModel() {
        this("", "", "", false, "", null, null, null, null, null);
    }

    public final void setAiText(Boolean bool) {
        this.isAiText = bool;
    }

    public final void setHashtagText(String str) {
        this.hashtagText = str;
    }

    public final void setInitType(Integer num) {
        this.initType = num;
    }

    public final void setOriginText(boolean z) {
        this.isOriginText = z;
    }

    public final void setPlaceholderText(String str) {
        this.placeholderText = str;
    }

    public final void setTabType(Integer num) {
        this.tabType = num;
    }

    public final void setBgColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgColor = str;
    }

    public final void setBgEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgEffectId = str;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setTextColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.textColor = str;
    }

    public OriginTextModel(String bgColor, String textColor, String content, boolean z, String bgEffectId, Integer num, String str, String str2, Boolean bool, Integer num2) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(bgEffectId, "bgEffectId");
        this.bgColor = bgColor;
        this.textColor = textColor;
        this.content = content;
        this.isOriginText = z;
        this.bgEffectId = bgEffectId;
        this.initType = num;
        this.hashtagText = str;
        this.placeholderText = str2;
        this.isAiText = bool;
        this.tabType = num2;
    }
}
