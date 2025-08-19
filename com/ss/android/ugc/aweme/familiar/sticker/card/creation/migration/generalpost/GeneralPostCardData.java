package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class GeneralPostCardData implements Serializable {

    @SerializedName("is_muted")
    public Boolean isMuted;

    @SerializedName("memory_count")
    public Integer memoryCount;

    @SerializedName("privacy_hint_icon")
    public String privacyHintIcon;

    @SerializedName("privacy_hint_text")
    public String privacyHintText;

    @SerializedName("random_music_url")
    public String randomMusicUrl;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sub_title_tpl")
    public String subTitleTpl;

    @SerializedName("sub_type")
    public Integer subType;

    @SerializedName("theme_id")
    public String themeId;

    @SerializedName("title_tpl")
    public String titleTpl;

    public final Integer getMemoryCount() {
        return this.memoryCount;
    }

    public final String getPrivacyHintIcon() {
        return this.privacyHintIcon;
    }

    public final String getPrivacyHintText() {
        return this.privacyHintText;
    }

    public final String getRandomMusicUrl() {
        return this.randomMusicUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubTitleTpl() {
        return this.subTitleTpl;
    }

    public final Integer getSubType() {
        return this.subType;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public final String getTitleTpl() {
        return this.titleTpl;
    }

    public final Boolean isMuted() {
        return this.isMuted;
    }

    public final void setMemoryCount(Integer num) {
        this.memoryCount = num;
    }

    public final void setMuted(Boolean bool) {
        this.isMuted = bool;
    }

    public final void setPrivacyHintIcon(String str) {
        this.privacyHintIcon = str;
    }

    public final void setPrivacyHintText(String str) {
        this.privacyHintText = str;
    }

    public final void setRandomMusicUrl(String str) {
        this.randomMusicUrl = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSubTitleTpl(String str) {
        this.subTitleTpl = str;
    }

    public final void setSubType(Integer num) {
        this.subType = num;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public final void setTitleTpl(String str) {
        this.titleTpl = str;
    }
}
