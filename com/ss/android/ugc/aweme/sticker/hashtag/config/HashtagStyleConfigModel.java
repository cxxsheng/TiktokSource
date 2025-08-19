package com.ss.android.ugc.aweme.sticker.hashtag.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class HashtagStyleConfigModel {

    @SerializedName("hashtag_sticker_style")
    public HashtagStickerStyleConfig hashtagStickerStyleConfig = new HashtagStickerStyleConfig();

    @SerializedName("hashtag_title_style")
    public HashtagTitleStyleConfig hashtagTitleStyleConfig = new HashtagTitleStyleConfig();

    public final HashtagStickerStyleConfig getHashtagStickerStyleConfig() {
        return this.hashtagStickerStyleConfig;
    }

    public final HashtagTitleStyleConfig getHashtagTitleStyleConfig() {
        return this.hashtagTitleStyleConfig;
    }

    public final void setHashtagStickerStyleConfig(HashtagStickerStyleConfig hashtagStickerStyleConfig) {
        Intrinsics.checkNotNullParameter(hashtagStickerStyleConfig, "<set-?>");
        this.hashtagStickerStyleConfig = hashtagStickerStyleConfig;
    }

    public final void setHashtagTitleStyleConfig(HashtagTitleStyleConfig hashtagTitleStyleConfig) {
        Intrinsics.checkNotNullParameter(hashtagTitleStyleConfig, "<set-?>");
        this.hashtagTitleStyleConfig = hashtagTitleStyleConfig;
    }
}
