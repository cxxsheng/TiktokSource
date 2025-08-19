package com.ss.android.ugc.aweme.follow;

import X.C188H;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes39.dex */
public final class AnnouncementCard implements Serializable {
    public static final C188H Companion = new Object() { // from class: X.188H
    };

    @SerializedName("profile_photo")
    public ImageModel avatar;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName("type")
    public long type;
    public User user;

    @SerializedName("uid")
    public long userId;

    @SerializedName("nick_name")
    public String nickName = "";

    @SerializedName("show_text")
    public String showText = "";

    public final ImageModel getAvatar() {
        return this.avatar;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getShowText() {
        return this.showText;
    }

    public final long getType() {
        return this.type;
    }

    public final User getUser() {
        return this.user;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final boolean isNoticeAnnouncement() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public final boolean isVideoAnnouncement() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public final void setAvatar(ImageModel imageModel) {
        this.avatar = imageModel;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public final void setShowText(String str) {
        this.showText = str;
    }

    public final void setType(long j) {
        this.type = j;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }
}
