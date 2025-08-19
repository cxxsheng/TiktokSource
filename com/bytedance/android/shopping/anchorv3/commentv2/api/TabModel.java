package com.bytedance.android.shopping.anchorv3.commentv2.api;

import X.C15QB;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentStatIdEnum;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentTabTypeEnum;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class TabModel implements Serializable {
    public static final C15QB Companion = new Object() { // from class: X.15QB
    };

    @SerializedName("tag_version")
    public long tagVersion;

    @SerializedName("id")
    public long id = 1;

    @SerializedName("tag_name")
    public String tagName = "全部";

    @SerializedName("tag_type")
    public long tagType = CommentTabTypeEnum.STAT.getType();

    @SerializedName("sentiment")
    public long sentiment = 1;

    public final long getId() {
        return this.id;
    }

    public final long getSentiment() {
        return this.sentiment;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final long getTagType() {
        return this.tagType;
    }

    public final long getTagVersion() {
        return this.tagVersion;
    }

    public final boolean isStat() {
        if (this.tagType == CommentTabTypeEnum.STAT.getType()) {
            return true;
        }
        return false;
    }

    public final boolean isAllTab() {
        if (isStat() && this.id == CommentStatIdEnum.ALL.getStatId()) {
            return true;
        }
        return false;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setSentiment(long j) {
        this.sentiment = j;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }

    public final void setTagType(long j) {
        this.tagType = j;
    }

    public final void setTagVersion(long j) {
        this.tagVersion = j;
    }
}
