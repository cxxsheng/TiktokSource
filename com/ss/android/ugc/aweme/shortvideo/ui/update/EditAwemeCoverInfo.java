package com.ss.android.ugc.aweme.shortvideo.ui.update;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class EditAwemeCoverInfo implements Serializable {

    @SerializedName("blur_cover_uri")
    public String blurCoverUri;

    @SerializedName("cover_frame")
    public int coverFrame;

    @SerializedName("cover_optimized_uri")
    public String coverOptimizedUri;

    @SerializedName("cover_selected_from")
    public String coverSelectedFrom;

    @SerializedName("cover_text_attr")
    public String coverTextAttr;

    @SerializedName("cover_text_uri")
    public String coverTextUri;

    @SerializedName("cover_title_id")
    public String coverTitleId;

    @SerializedName("custom_cover_image_height")
    public int customCoverImageHeight;

    @SerializedName("custom_cover_image_uri")
    public String customCoverImageUri;

    @SerializedName("custom_cover_image_width")
    public int customCoverImageWidth;

    @SerializedName("video_cover_url")
    public String videoCoverUri;

    @SerializedName("cover_tsp")
    public float coverTsp = -1.0f;

    @SerializedName("images_spf_cover_index")
    public int imagesSpfCoverIndex = -1;

    @SerializedName("is_cover_text")
    public int isCoverText = -1;

    @SerializedName("is_cover_positioned")
    public int isCoverPosition = -1;

    public final String getBlurCoverUri() {
        return this.blurCoverUri;
    }

    public final int getCoverFrame() {
        return this.coverFrame;
    }

    public final String getCoverOptimizedUri() {
        return this.coverOptimizedUri;
    }

    public final String getCoverSelectedFrom() {
        return this.coverSelectedFrom;
    }

    public final String getCoverTextAttr() {
        return this.coverTextAttr;
    }

    public final String getCoverTextUri() {
        return this.coverTextUri;
    }

    public final String getCoverTitleId() {
        return this.coverTitleId;
    }

    public final float getCoverTsp() {
        return this.coverTsp;
    }

    public final int getCustomCoverImageHeight() {
        return this.customCoverImageHeight;
    }

    public final String getCustomCoverImageUri() {
        return this.customCoverImageUri;
    }

    public final int getCustomCoverImageWidth() {
        return this.customCoverImageWidth;
    }

    public final int getImagesSpfCoverIndex() {
        return this.imagesSpfCoverIndex;
    }

    public final String getVideoCoverUri() {
        return this.videoCoverUri;
    }

    public final int isCoverPosition() {
        return this.isCoverPosition;
    }

    public final int isCoverText() {
        return this.isCoverText;
    }

    public final void setBlurCoverUri(String str) {
        this.blurCoverUri = str;
    }

    public final void setCoverFrame(int i) {
        this.coverFrame = i;
    }

    public final void setCoverOptimizedUri(String str) {
        this.coverOptimizedUri = str;
    }

    public final void setCoverPosition(int i) {
        this.isCoverPosition = i;
    }

    public final void setCoverSelectedFrom(String str) {
        this.coverSelectedFrom = str;
    }

    public final void setCoverText(int i) {
        this.isCoverText = i;
    }

    public final void setCoverTextAttr(String str) {
        this.coverTextAttr = str;
    }

    public final void setCoverTextUri(String str) {
        this.coverTextUri = str;
    }

    public final void setCoverTitleId(String str) {
        this.coverTitleId = str;
    }

    public final void setCoverTsp(float f) {
        this.coverTsp = f;
    }

    public final void setCustomCoverImageHeight(int i) {
        this.customCoverImageHeight = i;
    }

    public final void setCustomCoverImageUri(String str) {
        this.customCoverImageUri = str;
    }

    public final void setCustomCoverImageWidth(int i) {
        this.customCoverImageWidth = i;
    }

    public final void setImagesSpfCoverIndex(int i) {
        this.imagesSpfCoverIndex = i;
    }

    public final void setVideoCoverUri(String str) {
        this.videoCoverUri = str;
    }
}
