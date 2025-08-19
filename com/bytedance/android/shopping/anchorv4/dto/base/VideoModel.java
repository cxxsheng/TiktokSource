package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.ec.model.response.VideoExtraInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoModel implements Serializable {

    @SerializedName("auto_play")
    public boolean autoPlay;

    @SerializedName("auto_play_for_biz")
    public boolean autoPlayForBiz;

    @SerializedName("backup_url")
    public final String backupUrl;

    @SerializedName("duration")
    public final Integer duration;

    @SerializedName("extra_info")
    public final VideoExtraInfo extraInfo;

    @SerializedName("height")
    public final int height;

    @SerializedName("start_time")
    public long initialStartTimeMs;

    @SerializedName("is_mute")
    public boolean isMute;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("main_url")
    public final String mainUrl;

    @SerializedName("play_opt_model")
    public final ECPDPBaseVideo playMeta;

    @SerializedName("poster_image")
    public final ImageModel posterImage;

    @SerializedName("poster_url")
    public final String posterUrl;

    @SerializedName("source_type")
    public final Integer sourceType;

    @SerializedName("url_expire")
    public final Integer urlExpire;

    @SerializedName("vid")
    public final String vid;

    @SerializedName("width")
    public final int width;

    public final VideoModel copy(String str, String str2, String str3, int i, int i2, Integer num, Integer num2, ImageModel imageModel, Integer num3, ECPDPBaseVideo eCPDPBaseVideo, String str4, long j, boolean z, boolean z2, boolean z3, String str5, VideoExtraInfo videoExtraInfo) {
        return new VideoModel(str, str2, str3, i, i2, num, num2, imageModel, num3, eCPDPBaseVideo, str4, j, z, z2, z3, str5, videoExtraInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoModel)) {
            return false;
        }
        VideoModel videoModel = (VideoModel) obj;
        return Intrinsics.areEqual(this.vid, videoModel.vid) && Intrinsics.areEqual(this.mainUrl, videoModel.mainUrl) && Intrinsics.areEqual(this.backupUrl, videoModel.backupUrl) && this.width == videoModel.width && this.height == videoModel.height && Intrinsics.areEqual(this.duration, videoModel.duration) && Intrinsics.areEqual(this.urlExpire, videoModel.urlExpire) && Intrinsics.areEqual(this.posterImage, videoModel.posterImage) && Intrinsics.areEqual(this.sourceType, videoModel.sourceType) && Intrinsics.areEqual(this.playMeta, videoModel.playMeta) && Intrinsics.areEqual(this.posterUrl, videoModel.posterUrl) && this.initialStartTimeMs == videoModel.initialStartTimeMs && this.autoPlay == videoModel.autoPlay && this.isMute == videoModel.isMute && this.autoPlayForBiz == videoModel.autoPlayForBiz && Intrinsics.areEqual(this.itemId, videoModel.itemId) && Intrinsics.areEqual(this.extraInfo, videoModel.extraInfo);
    }

    public int hashCode() {
        String str = this.vid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mainUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backupUrl;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.width) * 31) + this.height) * 31;
        Integer num = this.duration;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.urlExpire;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ImageModel imageModel = this.posterImage;
        int iHashCode6 = (iHashCode5 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        Integer num3 = this.sourceType;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ECPDPBaseVideo eCPDPBaseVideo = this.playMeta;
        int iHashCode8 = (iHashCode7 + (eCPDPBaseVideo == null ? 0 : eCPDPBaseVideo.hashCode())) * 31;
        String str4 = this.posterUrl;
        int iHashCode9 = str4 == null ? 0 : str4.hashCode();
        long j = this.initialStartTimeMs;
        int i = (((((((((iHashCode8 + iHashCode9) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.autoPlay ? 1231 : 1237)) * 31) + (this.isMute ? 1231 : 1237)) * 31) + (this.autoPlayForBiz ? 1231 : 1237)) * 31;
        String str5 = this.itemId;
        int iHashCode10 = (i + (str5 == null ? 0 : str5.hashCode())) * 31;
        VideoExtraInfo videoExtraInfo = this.extraInfo;
        return iHashCode10 + (videoExtraInfo != null ? videoExtraInfo.hashCode() : 0);
    }

    public String toString() {
        return "VideoModel(vid=" + this.vid + ", mainUrl=" + this.mainUrl + ", backupUrl=" + this.backupUrl + ", width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", urlExpire=" + this.urlExpire + ", posterImage=" + this.posterImage + ", sourceType=" + this.sourceType + ", playMeta=" + this.playMeta + ", posterUrl=" + this.posterUrl + ", initialStartTimeMs=" + this.initialStartTimeMs + ", autoPlay=" + this.autoPlay + ", isMute=" + this.isMute + ", autoPlayForBiz=" + this.autoPlayForBiz + ", itemId=" + this.itemId + ", extraInfo=" + this.extraInfo + ')';
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final boolean getAutoPlayForBiz() {
        return this.autoPlayForBiz;
    }

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final VideoExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getInitialStartTimeMs() {
        return this.initialStartTimeMs;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getMainUrl() {
        return this.mainUrl;
    }

    public final ECPDPBaseVideo getPlayMeta() {
        return this.playMeta;
    }

    public final ImageModel getPosterImage() {
        return this.posterImage;
    }

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final Integer getUrlExpire() {
        return this.urlExpire;
    }

    public final String getVid() {
        return this.vid;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public VideoModel() {
        this(null, null, null, 0, 0, null, null, null, null, null, null, 0L, false, true, false, null, null);
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setAutoPlayForBiz(boolean z) {
        this.autoPlayForBiz = z;
    }

    public final void setInitialStartTimeMs(long j) {
        this.initialStartTimeMs = j;
    }

    public final void setMute(boolean z) {
        this.isMute = z;
    }

    public VideoModel(String str, String str2, String str3, int i, int i2, Integer num, Integer num2, ImageModel imageModel, Integer num3, ECPDPBaseVideo eCPDPBaseVideo, String str4, long j, boolean z, boolean z2, boolean z3, String str5, VideoExtraInfo videoExtraInfo) {
        this.vid = str;
        this.mainUrl = str2;
        this.backupUrl = str3;
        this.width = i;
        this.height = i2;
        this.duration = num;
        this.urlExpire = num2;
        this.posterImage = imageModel;
        this.sourceType = num3;
        this.playMeta = eCPDPBaseVideo;
        this.posterUrl = str4;
        this.initialStartTimeMs = j;
        this.autoPlay = z;
        this.isMute = z2;
        this.autoPlayForBiz = z3;
        this.itemId = str5;
        this.extraInfo = videoExtraInfo;
    }
}
