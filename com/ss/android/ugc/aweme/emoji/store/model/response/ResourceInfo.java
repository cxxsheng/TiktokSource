package com.ss.android.ugc.aweme.emoji.store.model.response;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class ResourceInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String desc = "";

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("emoji_count")
    public Integer emojiCount;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("sticker_type")
    public Integer stickerType;

    public final String getDesc() {
        return this.desc;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Integer getEmojiCount() {
        return this.emojiCount;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Integer getStickerType() {
        return this.stickerType;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setEmojiCount(Integer num) {
        this.emojiCount = num;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setStickerType(Integer num) {
        this.stickerType = num;
    }
}
