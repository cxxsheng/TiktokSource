package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class StoryContent implements Serializable {

    @SerializedName("cover")
    public UrlModel storyCover;

    @SerializedName("item_id")
    public String storyId;

    @SerializedName("sync_aweme")
    public int syncAweme;

    @SerializedName("video_height")
    public int videoHeight;

    @SerializedName("video_width")
    public int videoWidth;

    public final UrlModel getStoryCover() {
        return this.storyCover;
    }

    public final String getStoryId() {
        return this.storyId;
    }

    public final int getSyncAweme() {
        return this.syncAweme;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final void setStoryCover(UrlModel urlModel) {
        this.storyCover = urlModel;
    }

    public final void setStoryId(String str) {
        this.storyId = str;
    }

    public final void setSyncAweme(int i) {
        this.syncAweme = i;
    }

    public final void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public final void setVideoWidth(int i) {
        this.videoWidth = i;
    }
}
