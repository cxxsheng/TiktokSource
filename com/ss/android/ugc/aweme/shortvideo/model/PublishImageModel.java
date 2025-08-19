package com.ss.android.ugc.aweme.shortvideo.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishImageModel {
    public Integer clipType;
    public final int height;
    public String imageStickerId;
    public String imageTemplateId;
    public Boolean isImageCoverItem;
    public Integer isNewTextMode;
    public Integer livePhotoType;
    public final String orgPath;
    public final String path;
    public boolean readText;
    public String templateType;
    public String uri;
    public final String uuid;
    public String videoCoverUri;
    public String videoId;
    public final int width;

    public final Integer getClipType() {
        return this.clipType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageStickerId() {
        return this.imageStickerId;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final Integer getLivePhotoType() {
        return this.livePhotoType;
    }

    public final String getOrgPath() {
        return this.orgPath;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean getReadText() {
        return this.readText;
    }

    public final String getTemplateType() {
        return this.templateType;
    }

    public final String getUri() {
        return this.uri;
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

    public final int getWidth() {
        return this.width;
    }

    public final Boolean isImageCoverItem() {
        return this.isImageCoverItem;
    }

    public final Integer isNewTextMode() {
        return this.isNewTextMode;
    }

    public final void setClipType(Integer num) {
        this.clipType = num;
    }

    public final void setImageCoverItem(Boolean bool) {
        this.isImageCoverItem = bool;
    }

    public final void setImageStickerId(String str) {
        this.imageStickerId = str;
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

    public final void setReadText(boolean z) {
        this.readText = z;
    }

    public final void setTemplateType(String str) {
        this.templateType = str;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setVideoCoverUri(String str) {
        this.videoCoverUri = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public PublishImageModel(String uuid, String path, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(path, "path");
        this.uuid = uuid;
        this.path = path;
        this.height = i;
        this.width = i2;
        this.orgPath = str;
    }
}
