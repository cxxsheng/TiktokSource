package com.ss.android.ugc.aweme.search.components.media.longvideo.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class LongAwemeInfo {

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("comment_count")
    public int commentCount;

    public final String getAid() {
        return this.aid;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setCommentCount(int i) {
        this.commentCount = i;
    }
}
