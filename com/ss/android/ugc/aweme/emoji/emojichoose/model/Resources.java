package com.ss.android.ugc.aweme.emoji.emojichoose.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.bean.AnimateIcon;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public class Resources implements Serializable {

    @SerializedName("activity_icon_url")
    public String activityIconUrl;

    @SerializedName("animate_icon")
    public AnimateIcon animateIcon;

    @SerializedName("author")
    public Author author;

    @SerializedName("copyright")
    public String copyright;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("id")
    public long id;

    @SerializedName("lean_resource_url")
    public String leanResourceUrl;

    @SerializedName("resource_url")
    public String resourceUrl;

    @SerializedName("sticker_list")
    public List<Emoji> stickerList;

    @SerializedName("sticker_type")
    public int stickerType;
    public String type;

    @SerializedName("version")
    public String version;
    public long lastFetchTimeMs = Long.MAX_VALUE;
    public boolean isAdd = true;

    public String getActivityIconUrl() {
        return this.activityIconUrl;
    }

    public AnimateIcon getAnimateIcon() {
        return this.animateIcon;
    }

    public Author getAuthor() {
        return this.author;
    }

    public String getCopyright() {
        return this.copyright;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public long getId() {
        return this.id;
    }

    public long getLastFetchTimeMs() {
        return this.lastFetchTimeMs;
    }

    public String getLeanResourceUrl() {
        return this.leanResourceUrl;
    }

    public String getResourceUrl() {
        return this.resourceUrl;
    }

    public List<Emoji> getStickerList() {
        return this.stickerList;
    }

    public int getStickerType() {
        return this.stickerType;
    }

    public String getType() {
        return this.type;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isAdd() {
        return this.isAdd;
    }

    public String getDownUrl() {
        if (isNew()) {
            return this.leanResourceUrl;
        }
        return this.resourceUrl;
    }

    public String getShowIconUrl() {
        EmojiServiceImpl.LJJJJI().LJJIL();
        return this.iconUrl;
    }

    public int hashCode() {
        return String.valueOf(this.id).hashCode();
    }

    public boolean isNew() {
        if (!TextUtils.isEmpty(this.leanResourceUrl)) {
            return true;
        }
        return false;
    }

    public void setActivityIconUrl(String str) {
        this.activityIconUrl = str;
    }

    public void setAdd(boolean z) {
        this.isAdd = z;
    }

    public void setAnimateIcon(AnimateIcon animateIcon) {
        this.animateIcon = animateIcon;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setCopyright(String str) {
        this.copyright = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setLastFetchTimeMs(long j) {
        this.lastFetchTimeMs = j;
    }

    public void setLeanResourceUrl(String str) {
        this.leanResourceUrl = str;
    }

    public void setResourceUrl(String str) {
        this.resourceUrl = str;
    }

    public void setStickerList(List<Emoji> list) {
        this.stickerList = list;
    }

    public void setStickerType(int i) {
        this.stickerType = i;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Resources) || this.id != ((Resources) obj).getId()) {
            return false;
        }
        return true;
    }
}
