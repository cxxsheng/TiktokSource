package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class VideoEffectResource implements Serializable {

    @SerializedName("autoplay")
    public boolean autoplay = true;

    @SerializedName("background_image")
    public BackGroundImageResource backgroundImageResource;

    @SerializedName("buttons")
    public List<ButtonResource> buttons;

    @SerializedName("default_input_config")
    public DefaultInputConfig defaultInputConfig;

    @SerializedName("effect_id")
    public int effectId;

    @SerializedName("video_height")
    public long height;

    @SerializedName("image_comment_surprise_config")
    public ImageCommentSurpriseConfig imageCommentSurpriseConfig;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("loop")
    public boolean loop;

    @SerializedName("loop_count")
    public int loopCount;

    @SerializedName("video_src")
    public String src;

    @SerializedName("surprise_type")
    public String surpriseType;

    @SerializedName("effect_type")
    public int type;

    @SerializedName("video_width")
    public long width;

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final BackGroundImageResource getBackgroundImageResource() {
        return this.backgroundImageResource;
    }

    public final List<ButtonResource> getButtons() {
        return this.buttons;
    }

    public final DefaultInputConfig getDefaultInputConfig() {
        return this.defaultInputConfig;
    }

    public final int getEffectId() {
        return this.effectId;
    }

    public final long getHeight() {
        return this.height;
    }

    public final ImageCommentSurpriseConfig getImageCommentSurpriseConfig() {
        return this.imageCommentSurpriseConfig;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final int getLoopCount() {
        return this.loopCount;
    }

    public final String getSrc() {
        return this.src;
    }

    public final String getSurpriseType() {
        return this.surpriseType;
    }

    public final int getType() {
        return this.type;
    }

    public final long getWidth() {
        return this.width;
    }

    public final void setAutoplay(boolean z) {
        this.autoplay = z;
    }

    public final void setBackgroundImageResource(BackGroundImageResource backGroundImageResource) {
        this.backgroundImageResource = backGroundImageResource;
    }

    public final void setButtons(List<ButtonResource> list) {
        this.buttons = list;
    }

    public final void setDefaultInputConfig(DefaultInputConfig defaultInputConfig) {
        this.defaultInputConfig = defaultInputConfig;
    }

    public final void setEffectId(int i) {
        this.effectId = i;
    }

    public final void setHeight(long j) {
        this.height = j;
    }

    public final void setImageCommentSurpriseConfig(ImageCommentSurpriseConfig imageCommentSurpriseConfig) {
        this.imageCommentSurpriseConfig = imageCommentSurpriseConfig;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final void setLoopCount(int i) {
        this.loopCount = i;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public final void setSurpriseType(String str) {
        this.surpriseType = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setWidth(long j) {
        this.width = j;
    }
}
