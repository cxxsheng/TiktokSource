package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VideoInfo implements Serializable {

    @SerializedName("cover_image")
    public final ImageInfo coverImage;

    @SerializedName("cover_image_blur")
    public final ImageInfo coverImageBlur;

    @SerializedName("duration")
    public final double duration;

    @SerializedName("file_name")
    public final String fileName;

    @SerializedName("height")
    public final long height;

    @SerializedName("size")
    public final int size;

    @SerializedName("url_list")
    public final List<Object> urlList;

    @SerializedName("uri")
    public final String vid;

    @SerializedName("video_model")
    public final String videoModel;

    @SerializedName("big_thumbs")
    public final List<JsonElement> videoThumbs;

    @SerializedName("width")
    public final long width;

    public final VideoInfo copy(String str, ImageInfo imageInfo, ImageInfo imageInfo2, double d, long j, long j2, String str2, List<? extends JsonElement> list, List<Object> list2, String str3, int i) {
        return new VideoInfo(str, imageInfo, imageInfo2, d, j, j2, str2, list, list2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) obj;
        return Intrinsics.areEqual(this.vid, videoInfo.vid) && Intrinsics.areEqual(this.coverImage, videoInfo.coverImage) && Intrinsics.areEqual(this.coverImageBlur, videoInfo.coverImageBlur) && Double.compare(this.duration, videoInfo.duration) == 0 && this.width == videoInfo.width && this.height == videoInfo.height && Intrinsics.areEqual(this.videoModel, videoInfo.videoModel) && Intrinsics.areEqual(this.videoThumbs, videoInfo.videoThumbs) && Intrinsics.areEqual(this.urlList, videoInfo.urlList) && Intrinsics.areEqual(this.fileName, videoInfo.fileName) && this.size == videoInfo.size;
    }

    public int hashCode() {
        String str = this.vid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ImageInfo imageInfo = this.coverImage;
        int iHashCode2 = (iHashCode + (imageInfo == null ? 0 : imageInfo.hashCode())) * 31;
        ImageInfo imageInfo2 = this.coverImageBlur;
        int iHashCode3 = (iHashCode2 + (imageInfo2 == null ? 0 : imageInfo2.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.duration);
        int i = (iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j = this.width;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.height;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.videoModel;
        int iHashCode4 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<JsonElement> list = this.videoThumbs;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.urlList;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.fileName;
        return ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.size;
    }

    public String toString() {
        return "VideoInfo(vid=" + this.vid + ", coverImage=" + this.coverImage + ", coverImageBlur=" + this.coverImageBlur + ", duration=" + this.duration + ", width=" + this.width + ", height=" + this.height + ", videoModel=" + this.videoModel + ", videoThumbs=" + this.videoThumbs + ", urlList=" + this.urlList + ", fileName=" + this.fileName + ", size=" + this.size + ')';
    }

    public final ImageInfo getCoverImage() {
        return this.coverImage;
    }

    public final ImageInfo getCoverImageBlur() {
        return this.coverImageBlur;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final long getHeight() {
        return this.height;
    }

    public final int getSize() {
        return this.size;
    }

    public final List<Object> getUrlList() {
        return this.urlList;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getVideoModel() {
        return this.videoModel;
    }

    public final List<JsonElement> getVideoThumbs() {
        return this.videoThumbs;
    }

    public final long getWidth() {
        return this.width;
    }

    public VideoInfo() {
        this(null, null, null, 0.0d, 0L, 0L, null, null, null, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoInfo(String str, ImageInfo imageInfo, ImageInfo imageInfo2, double d, long j, long j2, String str2, List<? extends JsonElement> list, List<Object> list2, String str3, int i) {
        this.vid = str;
        this.coverImage = imageInfo;
        this.coverImageBlur = imageInfo2;
        this.duration = d;
        this.width = j;
        this.height = j2;
        this.videoModel = str2;
        this.videoThumbs = list;
        this.urlList = list2;
        this.fileName = str3;
        this.size = i;
    }
}
