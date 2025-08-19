package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GuessLikeUserArea {

    @SerializedName("author_info")
    public GuessLikeAuthorInfo author;

    @SerializedName("digg_info")
    public GuessLikeUserDiggInfo digg;

    public final GuessLikeAuthorInfo getAuthor() {
        return this.author;
    }

    public final GuessLikeUserDiggInfo getDigg() {
        return this.digg;
    }

    public final void setAuthor(GuessLikeAuthorInfo guessLikeAuthorInfo) {
        this.author = guessLikeAuthorInfo;
    }

    public final void setDigg(GuessLikeUserDiggInfo guessLikeUserDiggInfo) {
        this.digg = guessLikeUserDiggInfo;
    }
}
