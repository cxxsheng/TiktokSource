package com.ss.android.ugc.aweme.sticker.hashtag.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class HashtagSettingsModel {

    @SerializedName("name")
    public final String name = "话题";

    @SerializedName("hashtag_title_hint")
    public final String hashtagTitleHint = "选择话题";

    public final String getHashtagTitleHint() {
        return this.hashtagTitleHint;
    }

    public final String getName() {
        return this.name;
    }
}
