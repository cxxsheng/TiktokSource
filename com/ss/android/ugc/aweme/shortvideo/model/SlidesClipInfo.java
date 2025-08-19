package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SlidesClipInfo {

    @SerializedName("clip_type")
    public Integer clipType;

    @SerializedName("cover_tsp")
    public Float coverTsp;

    @SerializedName("height")
    public Integer height;

    @SerializedName("image_sticker_id")
    public String imageStickerId;

    @SerializedName("image_template_id")
    public String imageTemplateId;

    @SerializedName("uri")
    public String imageUri;

    @SerializedName("is_cover")
    public Boolean isCover;

    @SerializedName("is_new_text_mode")
    public Integer isNewTextMode;

    @SerializedName("live_photo_type")
    public Integer livePhotoType;

    @SerializedName("read_text")
    public Boolean readText;

    @SerializedName("template_type")
    public Integer templateType;
    public final transient String uuid;

    @SerializedName("cover_uri")
    public String videoCoverUri;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("width")
    public Integer width;

    public final Integer getClipType() {
        return this.clipType;
    }

    public final Float getCoverTsp() {
        return this.coverTsp;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getImageStickerId() {
        return this.imageStickerId;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final Integer getLivePhotoType() {
        return this.livePhotoType;
    }

    public final Boolean getReadText() {
        return this.readText;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final String getVideoCoverUri() {
        return this.videoCoverUri;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Boolean isCover() {
        return this.isCover;
    }

    public final Integer isNewTextMode() {
        return this.isNewTextMode;
    }

    public final void setClipType(Integer num) {
        this.clipType = num;
    }

    public final void setCover(Boolean bool) {
        this.isCover = bool;
    }

    public final void setCoverTsp(Float f) {
        this.coverTsp = f;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setImageStickerId(String str) {
        this.imageStickerId = str;
    }

    public final void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public final void setImageUri(String str) {
        this.imageUri = str;
    }

    public final void setLivePhotoType(Integer num) {
        this.livePhotoType = num;
    }

    public final void setNewTextMode(Integer num) {
        this.isNewTextMode = num;
    }

    public final void setReadText(Boolean bool) {
        this.readText = bool;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public final void setVideoCoverUri(String str) {
        this.videoCoverUri = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public SlidesClipInfo(String uuid, String str, String str2, String str3, Integer num, Integer num2, Boolean bool, Float f, Integer num3, Boolean bool2, String str4, String str5, Integer num4, Integer num5, Integer num6) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.uuid = uuid;
        this.videoId = str;
        this.videoCoverUri = str2;
        this.imageUri = str3;
        this.height = num;
        this.width = num2;
        this.isCover = bool;
        this.coverTsp = f;
        this.clipType = num3;
        this.readText = bool2;
        this.imageStickerId = str4;
        this.imageTemplateId = str5;
        this.templateType = num4;
        this.livePhotoType = num5;
        this.isNewTextMode = num6;
    }
}
