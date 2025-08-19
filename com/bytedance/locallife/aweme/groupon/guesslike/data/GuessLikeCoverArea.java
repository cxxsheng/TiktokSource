package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes17.dex */
public final class GuessLikeCoverArea {

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("cover_bottom_info")
    public GuessLikeCoverTag coverBottom;

    @SerializedName("cover_top_info")
    public GuessLikeCoverTag coverTop;

    public final UrlModel getCover() {
        return this.cover;
    }

    public final GuessLikeCoverTag getCoverBottom() {
        return this.coverBottom;
    }

    public final GuessLikeCoverTag getCoverTop() {
        return this.coverTop;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setCoverBottom(GuessLikeCoverTag guessLikeCoverTag) {
        this.coverBottom = guessLikeCoverTag;
    }

    public final void setCoverTop(GuessLikeCoverTag guessLikeCoverTag) {
        this.coverTop = guessLikeCoverTag;
    }
}
