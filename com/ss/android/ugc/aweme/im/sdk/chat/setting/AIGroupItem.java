package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIGroupItem implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("jump_config")
    public List<AITemplateJumpConfig> jumpConfig;

    @SerializedName("member_count")
    public int memberCount;

    @SerializedName("show_tag")
    public String showTag;

    @SerializedName("style_type")
    public int type;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("tag")
    public String tag = "";

    @SerializedName("subtitle")
    public String subTitle = "";

    @SerializedName("effect_id")
    public String styleId = "";

    @SerializedName("style_id")
    public String legacyStyleId = "";

    @SerializedName("image_url")
    public String imageUrl = "";

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final List<AITemplateJumpConfig> getJumpConfig() {
        return this.jumpConfig;
    }

    public final String getLegacyStyleId() {
        return this.legacyStyleId;
    }

    public final int getMemberCount() {
        return this.memberCount;
    }

    public final String getShowTag() {
        return this.showTag;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isGanTemplate() {
        if (this.type == 0) {
            return true;
        }
        return false;
    }

    public final boolean isLoraTemplate() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public final String getStyleId() {
        if (this.styleId.length() > 0) {
            return this.styleId;
        }
        return this.legacyStyleId;
    }

    public final boolean showDuoShan() {
        String str;
        if (((Number) ImShootShowDuoShanSetting.LIZ.getValue()).intValue() != 1 || (str = this.showTag) == null || !Intrinsics.areEqual(str, "duoshan")) {
            return false;
        }
        return true;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setJumpConfig(List<AITemplateJumpConfig> list) {
        this.jumpConfig = list;
    }

    public final void setMemberCount(int i) {
        this.memberCount = i;
    }

    public final void setShowTag(String str) {
        this.showTag = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setLegacyStyleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.legacyStyleId = str;
    }

    public final void setStyleId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.styleId = id;
    }

    public final void setSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
