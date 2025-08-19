package com.ss.android.ugc.aweme.shortvideo.publisher.imagegroup;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PublishImageBean {

    @SerializedName("clip_type")
    public Integer clipType;

    @SerializedName("height")
    public final int height;

    @SerializedName("image_template_id")
    public String imageTemplateId;

    @SerializedName("is_new_text_mode")
    public Integer isNewTextMode;

    @SerializedName("live_photo_type")
    public Integer livePhotoType;

    @SerializedName("read_text")
    public final boolean readText;

    @SerializedName("image_sticker_id")
    public final String stickerId;

    @SerializedName("template_type")
    public Integer templateType;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("video_id")
    public final String videoId;

    @SerializedName("width")
    public final int width;

    public final Integer getClipType() {
        return this.clipType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final Integer getLivePhotoType() {
        return this.livePhotoType;
    }

    public final boolean getReadText() {
        return this.readText;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Integer isNewTextMode() {
        return this.isNewTextMode;
    }

    public final void setClipType(Integer num) {
        this.clipType = num;
    }

    public final void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public final void setLivePhotoType(Integer num) {
        this.livePhotoType = num;
    }

    public final void setNewTextMode(Integer num) {
        this.isNewTextMode = num;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public PublishImageBean(String uri, int i, int i2, String str, boolean z, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.height = i;
        this.width = i2;
        this.videoId = str;
        this.readText = z;
        this.stickerId = str2;
        this.imageTemplateId = str3;
        this.templateType = num;
        this.clipType = num2;
        this.livePhotoType = num3;
        this.isNewTextMode = num4;
    }
}
