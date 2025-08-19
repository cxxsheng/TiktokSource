package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeaderMediaModel implements Serializable {

    @SerializedName("find_same_url")
    public final String findSameUrl;

    @SerializedName("find_same_url_v2")
    public final String findSameUrlForScreenShot;

    @SerializedName("image")
    public final ImageModel image;

    @SerializedName("pre_image_url")
    public final String previewImageUrl;

    @SerializedName("preview_index")
    public final int previewIndex;

    @SerializedName("preview_type")
    public final int previewType;

    @SerializedName("preview_video")
    public final VideoModel previewVideo;

    @SerializedName("support_nav_blur")
    public final boolean supportNavBlur;

    @SerializedName("support_preview")
    public final boolean supportPreview;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModel video;

    @SerializedName("video_button_new_style")
    public final boolean videoButtonNewStyle;

    public final HeaderMediaModel copy(VideoModel videoModel, VideoModel videoModel2, ImageModel imageModel, String str, boolean z, int i, String str2, String str3, boolean z2, int i2, boolean z3) {
        return new HeaderMediaModel(videoModel, videoModel2, imageModel, str, z, i, str2, str3, z2, i2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderMediaModel)) {
            return false;
        }
        HeaderMediaModel headerMediaModel = (HeaderMediaModel) obj;
        return Intrinsics.areEqual(this.video, headerMediaModel.video) && Intrinsics.areEqual(this.previewVideo, headerMediaModel.previewVideo) && Intrinsics.areEqual(this.image, headerMediaModel.image) && Intrinsics.areEqual(this.previewImageUrl, headerMediaModel.previewImageUrl) && this.supportPreview == headerMediaModel.supportPreview && this.previewType == headerMediaModel.previewType && Intrinsics.areEqual(this.findSameUrl, headerMediaModel.findSameUrl) && Intrinsics.areEqual(this.findSameUrlForScreenShot, headerMediaModel.findSameUrlForScreenShot) && this.supportNavBlur == headerMediaModel.supportNavBlur && this.previewIndex == headerMediaModel.previewIndex && this.videoButtonNewStyle == headerMediaModel.videoButtonNewStyle;
    }

    public int hashCode() {
        VideoModel videoModel = this.video;
        int iHashCode = (videoModel == null ? 0 : videoModel.hashCode()) * 31;
        VideoModel videoModel2 = this.previewVideo;
        int iHashCode2 = (iHashCode + (videoModel2 == null ? 0 : videoModel2.hashCode())) * 31;
        ImageModel imageModel = this.image;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.previewImageUrl;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + (this.supportPreview ? 1231 : 1237)) * 31) + this.previewType) * 31;
        String str2 = this.findSameUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.findSameUrlForScreenShot;
        return ((((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.supportNavBlur ? 1231 : 1237)) * 31) + this.previewIndex) * 31) + (this.videoButtonNewStyle ? 1231 : 1237);
    }

    public String toString() {
        return "HeaderMediaModel(video=" + this.video + ", previewVideo=" + this.previewVideo + ", image=" + this.image + ", previewImageUrl=" + this.previewImageUrl + ", supportPreview=" + this.supportPreview + ", previewType=" + this.previewType + ", findSameUrl=" + this.findSameUrl + ", findSameUrlForScreenShot=" + this.findSameUrlForScreenShot + ", supportNavBlur=" + this.supportNavBlur + ", previewIndex=" + this.previewIndex + ", videoButtonNewStyle=" + this.videoButtonNewStyle + ')';
    }

    public final String getFindSameUrl() {
        return this.findSameUrl;
    }

    public final String getFindSameUrlForScreenShot() {
        return this.findSameUrlForScreenShot;
    }

    public final ImageModel getImage() {
        return this.image;
    }

    public final String getPreviewImageUrl() {
        return this.previewImageUrl;
    }

    public final int getPreviewIndex() {
        return this.previewIndex;
    }

    public final int getPreviewType() {
        return this.previewType;
    }

    public final VideoModel getPreviewVideo() {
        return this.previewVideo;
    }

    public final boolean getSupportNavBlur() {
        return this.supportNavBlur;
    }

    public final boolean getSupportPreview() {
        return this.supportPreview;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public final boolean getVideoButtonNewStyle() {
        return this.videoButtonNewStyle;
    }

    public HeaderMediaModel() {
        this(null, null, null, null, false, 0, null, null, false, 0, false);
    }

    public final ECUrlModel getImageUrl() {
        ImageModel posterImage;
        ImageModel imageModel = this.image;
        if (imageModel != null) {
            return imageModel.getRemote();
        }
        VideoModel videoModel = this.video;
        if (videoModel == null || (posterImage = videoModel.getPosterImage()) == null) {
            return null;
        }
        return posterImage.getRemote();
    }

    public HeaderMediaModel(VideoModel videoModel, VideoModel videoModel2, ImageModel imageModel, String str, boolean z, int i, String str2, String str3, boolean z2, int i2, boolean z3) {
        this.video = videoModel;
        this.previewVideo = videoModel2;
        this.image = imageModel;
        this.previewImageUrl = str;
        this.supportPreview = z;
        this.previewType = i;
        this.findSameUrl = str2;
        this.findSameUrlForScreenShot = str3;
        this.supportNavBlur = z2;
        this.previewIndex = i2;
        this.videoButtonNewStyle = z3;
    }
}
