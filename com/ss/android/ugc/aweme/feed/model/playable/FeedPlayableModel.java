package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedPlayableModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedPlayableModel> CREATOR = new C445510HSg(FeedPlayableModel.class);

    @SerializedName("alpha_video_list")
    public final List<UrlSectionInfo> alphaVideoModel;

    @SerializedName("feed_playable_url")
    public final String feedPlayableUrl;

    @SerializedName("light_task")
    public final LightTask lightTask;

    @SerializedName("loading")
    public final PlayableLoadingModel loading;

    @SerializedName("mask")
    public final MaskModel maskModel;

    @SerializedName("playable_prerender_gap")
    public final Integer playablePreRenderGap;

    @SerializedName("prerender")
    public final Integer prerender;

    @SerializedName("should_skip_loading_video")
    public final Boolean shouldSkipLoadingVideo;

    @SerializedName("skip_btn")
    public final SkipBtnModel skipBtn;

    @SerializedName("transform_bar")
    public final TransformBarModel transformBarModel;

    @SerializedName("video_length")
    public final Long videoLength;

    @SerializedName("video_model_map")
    public final Map<String, String> videoModelMap;

    @SerializedName("watermark")
    public final String watermark;

    public final FeedPlayableModel copy(Integer num, String str, Integer num2, Boolean bool, PlayableLoadingModel playableLoadingModel, TransformBarModel transformBarModel, SkipBtnModel skipBtnModel, MaskModel maskModel, String str2, List<UrlSectionInfo> list, Long l, LightTask lightTask, Map<String, String> map) {
        return new FeedPlayableModel(num, str, num2, bool, playableLoadingModel, transformBarModel, skipBtnModel, maskModel, str2, list, l, lightTask, map);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedPlayableModel)) {
            return false;
        }
        FeedPlayableModel feedPlayableModel = (FeedPlayableModel) obj;
        return Intrinsics.areEqual(this.prerender, feedPlayableModel.prerender) && Intrinsics.areEqual(this.feedPlayableUrl, feedPlayableModel.feedPlayableUrl) && Intrinsics.areEqual(this.playablePreRenderGap, feedPlayableModel.playablePreRenderGap) && Intrinsics.areEqual(this.shouldSkipLoadingVideo, feedPlayableModel.shouldSkipLoadingVideo) && Intrinsics.areEqual(this.loading, feedPlayableModel.loading) && Intrinsics.areEqual(this.transformBarModel, feedPlayableModel.transformBarModel) && Intrinsics.areEqual(this.skipBtn, feedPlayableModel.skipBtn) && Intrinsics.areEqual(this.maskModel, feedPlayableModel.maskModel) && Intrinsics.areEqual(this.watermark, feedPlayableModel.watermark) && Intrinsics.areEqual(this.alphaVideoModel, feedPlayableModel.alphaVideoModel) && Intrinsics.areEqual(this.videoLength, feedPlayableModel.videoLength) && Intrinsics.areEqual(this.lightTask, feedPlayableModel.lightTask) && Intrinsics.areEqual(this.videoModelMap, feedPlayableModel.videoModelMap);
    }

    public int hashCode() {
        Integer num = this.prerender;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.feedPlayableUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.playablePreRenderGap;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.shouldSkipLoadingVideo;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        PlayableLoadingModel playableLoadingModel = this.loading;
        int iHashCode5 = (iHashCode4 + (playableLoadingModel == null ? 0 : playableLoadingModel.hashCode())) * 31;
        TransformBarModel transformBarModel = this.transformBarModel;
        int iHashCode6 = (iHashCode5 + (transformBarModel == null ? 0 : transformBarModel.hashCode())) * 31;
        SkipBtnModel skipBtnModel = this.skipBtn;
        int iHashCode7 = (iHashCode6 + (skipBtnModel == null ? 0 : skipBtnModel.hashCode())) * 31;
        MaskModel maskModel = this.maskModel;
        int iHashCode8 = (iHashCode7 + (maskModel == null ? 0 : maskModel.hashCode())) * 31;
        String str2 = this.watermark;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<UrlSectionInfo> list = this.alphaVideoModel;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.videoLength;
        int iHashCode11 = (iHashCode10 + (l == null ? 0 : l.hashCode())) * 31;
        LightTask lightTask = this.lightTask;
        int iHashCode12 = (iHashCode11 + (lightTask == null ? 0 : lightTask.hashCode())) * 31;
        Map<String, String> map = this.videoModelMap;
        return iHashCode12 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "FeedPlayableModel(prerender=" + this.prerender + ", feedPlayableUrl=" + this.feedPlayableUrl + ", playablePreRenderGap=" + this.playablePreRenderGap + ", shouldSkipLoadingVideo=" + this.shouldSkipLoadingVideo + ", loading=" + this.loading + ", transformBarModel=" + this.transformBarModel + ", skipBtn=" + this.skipBtn + ", maskModel=" + this.maskModel + ", watermark=" + this.watermark + ", alphaVideoModel=" + this.alphaVideoModel + ", videoLength=" + this.videoLength + ", lightTask=" + this.lightTask + ", videoModelMap=" + this.videoModelMap + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.prerender == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.prerender.intValue());
        }
        parcel.writeString(this.feedPlayableUrl);
        if (this.playablePreRenderGap == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.playablePreRenderGap.intValue());
        }
        if (this.shouldSkipLoadingVideo == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.shouldSkipLoadingVideo.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.loading, i);
        parcel.writeParcelable(this.transformBarModel, i);
        parcel.writeParcelable(this.skipBtn, i);
        parcel.writeParcelable(this.maskModel, i);
        parcel.writeString(this.watermark);
        parcel.writeTypedList(this.alphaVideoModel);
        if (this.videoLength == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.videoLength.longValue());
        }
        parcel.writeParcelable(this.lightTask, i);
        parcel.writeMap(this.videoModelMap);
    }

    public final List<UrlSectionInfo> getAlphaVideoModel() {
        return this.alphaVideoModel;
    }

    public final String getFeedPlayableUrl() {
        return this.feedPlayableUrl;
    }

    public final LightTask getLightTask() {
        return this.lightTask;
    }

    public final PlayableLoadingModel getLoading() {
        return this.loading;
    }

    public final MaskModel getMaskModel() {
        return this.maskModel;
    }

    public final Integer getPlayablePreRenderGap() {
        return this.playablePreRenderGap;
    }

    public final Integer getPrerender() {
        return this.prerender;
    }

    public final Boolean getShouldSkipLoadingVideo() {
        return this.shouldSkipLoadingVideo;
    }

    public final SkipBtnModel getSkipBtn() {
        return this.skipBtn;
    }

    public final TransformBarModel getTransformBarModel() {
        return this.transformBarModel;
    }

    public final Long getVideoLength() {
        return this.videoLength;
    }

    public final Map<String, String> getVideoModelMap() {
        return this.videoModelMap;
    }

    public final String getWatermark() {
        return this.watermark;
    }

    public FeedPlayableModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public FeedPlayableModel(Parcel parcel) {
        boolean z;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.prerender = null;
        } else {
            this.prerender = Integer.valueOf(parcel.readInt());
        }
        this.feedPlayableUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.playablePreRenderGap = null;
        } else {
            this.playablePreRenderGap = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.shouldSkipLoadingVideo = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.shouldSkipLoadingVideo = Boolean.valueOf(z);
        }
        this.loading = (PlayableLoadingModel) parcel.readParcelable(PlayableLoadingModel.class.getClassLoader());
        this.transformBarModel = (TransformBarModel) parcel.readParcelable(TransformBarModel.class.getClassLoader());
        this.skipBtn = (SkipBtnModel) parcel.readParcelable(SkipBtnModel.class.getClassLoader());
        this.maskModel = (MaskModel) parcel.readParcelable(MaskModel.class.getClassLoader());
        this.watermark = parcel.readString();
        this.alphaVideoModel = parcel.createTypedArrayList(UrlSectionInfo.CREATOR);
        this.videoLength = parcel.readByte() != 0 ? Long.valueOf(parcel.readLong()) : null;
        this.lightTask = (LightTask) parcel.readParcelable(LightTask.class.getClassLoader());
        this.videoModelMap = parcel.readHashMap(FeedPlayableModel.class.getClassLoader());
    }

    public FeedPlayableModel(Integer num, String str, Integer num2, Boolean bool, PlayableLoadingModel playableLoadingModel, TransformBarModel transformBarModel, SkipBtnModel skipBtnModel, MaskModel maskModel, String str2, List<UrlSectionInfo> list, Long l, LightTask lightTask, Map<String, String> map) {
        this.prerender = num;
        this.feedPlayableUrl = str;
        this.playablePreRenderGap = num2;
        this.shouldSkipLoadingVideo = bool;
        this.loading = playableLoadingModel;
        this.transformBarModel = transformBarModel;
        this.skipBtn = skipBtnModel;
        this.maskModel = maskModel;
        this.watermark = str2;
        this.alphaVideoModel = list;
        this.videoLength = l;
        this.lightTask = lightTask;
        this.videoModelMap = map;
    }
}
