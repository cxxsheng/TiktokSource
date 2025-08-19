package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GuessLikeUserDiggInfo {

    @SerializedName("digg_count")
    public long diggCount;

    @SerializedName("user_digged")
    public int userDigged;

    public final long getDiggCount() {
        return this.diggCount;
    }

    public final int getUserDigged() {
        return this.userDigged;
    }

    public final void setDiggCount(long j) {
        this.diggCount = j;
    }

    public final void setUserDigged(int i) {
        this.userDigged = i;
    }
}
