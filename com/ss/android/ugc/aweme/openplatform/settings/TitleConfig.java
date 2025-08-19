package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class TitleConfig {

    @SerializedName("hashtag_open")
    public final int hashTagOpen;

    @SerializedName("mention_open")
    public final int mentionOpen;

    @SerializedName("open")
    public final int open;

    @SerializedName("title_length")
    public final int titleLength;

    public final int getHashTagOpen() {
        return this.hashTagOpen;
    }

    public final int getMentionOpen() {
        return this.mentionOpen;
    }

    public final int getOpen() {
        return this.open;
    }

    public final int getTitleLength() {
        return this.titleLength;
    }

    public TitleConfig() {
        this(1, 1000, 1, 1);
    }

    public TitleConfig(int i, int i2, int i3, int i4) {
        this.open = i;
        this.titleLength = i2;
        this.hashTagOpen = i3;
        this.mentionOpen = i4;
    }
}
