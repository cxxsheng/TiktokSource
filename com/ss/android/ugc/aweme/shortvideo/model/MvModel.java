package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class MvModel implements Serializable {

    @SerializedName("author")
    public User author;

    @SerializedName("desc")
    public String desc;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("hint")
    public String hint;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("is_collected")
    public boolean isCollected;

    @SerializedName("loki_id")
    public String lokiId;

    @SerializedName("id")
    public String mvId;

    @SerializedName("name")
    public String name;

    @SerializedName("new_mv_id")
    public String newMvId;

    @SerializedName("new_mv_type")
    public String newMvType;

    @SerializedName("old_mv_id")
    public String oldMvId;

    @SerializedName("old_mv_type")
    public String oldMvType;

    @SerializedName("user_count")
    public Long userCount;

    @SerializedName("activity_info")
    public WelfareActivity welfareActivity;

    public final User getAuthor() {
        return this.author;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getHint() {
        return this.hint;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getLokiId() {
        return this.lokiId;
    }

    public final String getMvId() {
        return this.mvId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNewMvId() {
        return this.newMvId;
    }

    public final String getNewMvType() {
        return this.newMvType;
    }

    public final String getOldMvId() {
        return this.oldMvId;
    }

    public final String getOldMvType() {
        return this.oldMvType;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public final WelfareActivity getWelfareActivity() {
        return this.welfareActivity;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final void setAuthor(User user) {
        this.author = user;
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setLokiId(String str) {
        this.lokiId = str;
    }

    public final void setMvId(String str) {
        this.mvId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNewMvId(String str) {
        this.newMvId = str;
    }

    public final void setNewMvType(String str) {
        this.newMvType = str;
    }

    public final void setOldMvId(String str) {
        this.oldMvId = str;
    }

    public final void setOldMvType(String str) {
        this.oldMvType = str;
    }

    public final void setUserCount(Long l) {
        this.userCount = l;
    }

    public final void setWelfareActivity(WelfareActivity welfareActivity) {
        this.welfareActivity = welfareActivity;
    }
}
