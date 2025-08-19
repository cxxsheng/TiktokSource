package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class InteractiveVideoInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<InteractiveVideoInfo> CREATOR = new C445510HSg(InteractiveVideoInfo.class);
    public String aid;

    @SerializedName("alpha_video_list")
    public final List<UrlSectionInfo> alphaVideoModel;

    @SerializedName("item_video_map")
    public final Map<String, List<String>> itemVideoMap;

    @SerializedName("loading")
    public final PlayableLoadingModel loading;

    @SerializedName("mask")
    public final MaskModel maskModel;

    @SerializedName("original_video_info")
    public final InteractiveVideo originalVideoInfo;

    @SerializedName("playable_scene_url")
    public final String playableSceneUrl;

    @SerializedName("skip_btn")
    public final SkipBtnModel skipBtn;

    @SerializedName("transform_bar")
    public final TransformBarModel transformBarModel;

    @SerializedName("video_length")
    public final Long videoLength;

    @SerializedName("video_list")
    public final List<InteractiveVideo> videoList;

    public final InteractiveVideoInfo copy(String str, InteractiveVideo interactiveVideo, List<InteractiveVideo> list, PlayableLoadingModel playableLoadingModel, TransformBarModel transformBarModel, SkipBtnModel skipBtnModel, MaskModel maskModel, Map<String, ? extends List<String>> map, List<UrlSectionInfo> list2, Long l) {
        return new InteractiveVideoInfo(str, interactiveVideo, list, playableLoadingModel, transformBarModel, skipBtnModel, maskModel, map, list2, l);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractiveVideoInfo)) {
            return false;
        }
        InteractiveVideoInfo interactiveVideoInfo = (InteractiveVideoInfo) obj;
        return Intrinsics.areEqual(this.playableSceneUrl, interactiveVideoInfo.playableSceneUrl) && Intrinsics.areEqual(this.originalVideoInfo, interactiveVideoInfo.originalVideoInfo) && Intrinsics.areEqual(this.videoList, interactiveVideoInfo.videoList) && Intrinsics.areEqual(this.loading, interactiveVideoInfo.loading) && Intrinsics.areEqual(this.transformBarModel, interactiveVideoInfo.transformBarModel) && Intrinsics.areEqual(this.skipBtn, interactiveVideoInfo.skipBtn) && Intrinsics.areEqual(this.maskModel, interactiveVideoInfo.maskModel) && Intrinsics.areEqual(this.itemVideoMap, interactiveVideoInfo.itemVideoMap) && Intrinsics.areEqual(this.alphaVideoModel, interactiveVideoInfo.alphaVideoModel) && Intrinsics.areEqual(this.videoLength, interactiveVideoInfo.videoLength);
    }

    public int hashCode() {
        String str = this.playableSceneUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InteractiveVideo interactiveVideo = this.originalVideoInfo;
        int iHashCode2 = (iHashCode + (interactiveVideo == null ? 0 : interactiveVideo.hashCode())) * 31;
        List<InteractiveVideo> list = this.videoList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        PlayableLoadingModel playableLoadingModel = this.loading;
        int iHashCode4 = (iHashCode3 + (playableLoadingModel == null ? 0 : playableLoadingModel.hashCode())) * 31;
        TransformBarModel transformBarModel = this.transformBarModel;
        int iHashCode5 = (iHashCode4 + (transformBarModel == null ? 0 : transformBarModel.hashCode())) * 31;
        SkipBtnModel skipBtnModel = this.skipBtn;
        int iHashCode6 = (iHashCode5 + (skipBtnModel == null ? 0 : skipBtnModel.hashCode())) * 31;
        MaskModel maskModel = this.maskModel;
        int iHashCode7 = (iHashCode6 + (maskModel == null ? 0 : maskModel.hashCode())) * 31;
        Map<String, List<String>> map = this.itemVideoMap;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        List<UrlSectionInfo> list2 = this.alphaVideoModel;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.videoLength;
        return iHashCode9 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractiveVideoInfo(playableSceneUrl=");
        sb.append(this.playableSceneUrl);
        sb.append(", originalVideoInfo=");
        sb.append(this.originalVideoInfo);
        sb.append(", videoList=");
        sb.append(this.videoList);
        sb.append(", loading=");
        sb.append(this.loading);
        sb.append(", transformBarModel=");
        sb.append(this.transformBarModel);
        sb.append(", skipBtn=");
        sb.append(this.skipBtn);
        sb.append(", maskModel=");
        sb.append(this.maskModel);
        sb.append(", itemVideoMap=");
        sb.append(this.itemVideoMap);
        sb.append(", alphaVideoModel=");
        sb.append(this.alphaVideoModel);
        sb.append(", videoLength=");
        sb.append(this.videoLength);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.playableSceneUrl);
        parcel.writeParcelable(this.originalVideoInfo, i);
        parcel.writeTypedList(this.videoList);
        parcel.writeParcelable(this.loading, i);
        parcel.writeParcelable(this.transformBarModel, i);
        parcel.writeParcelable(this.skipBtn, i);
        parcel.writeParcelable(this.maskModel, i);
        parcel.writeMap(this.itemVideoMap);
        parcel.writeTypedList(this.alphaVideoModel);
        if (this.videoLength == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.videoLength.longValue());
        }
        parcel.writeString(this.aid);
    }

    public final String getAid() {
        return this.aid;
    }

    public final List<UrlSectionInfo> getAlphaVideoModel() {
        return this.alphaVideoModel;
    }

    public final Map<String, List<String>> getItemVideoMap() {
        return this.itemVideoMap;
    }

    public final PlayableLoadingModel getLoading() {
        return this.loading;
    }

    public final MaskModel getMaskModel() {
        return this.maskModel;
    }

    public final InteractiveVideo getOriginalVideoInfo() {
        return this.originalVideoInfo;
    }

    public final String getPlayableSceneUrl() {
        return this.playableSceneUrl;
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

    public final List<InteractiveVideo> getVideoList() {
        return this.videoList;
    }

    public InteractiveVideoInfo() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public InteractiveVideoInfo(Parcel parcel) {
        Long lValueOf;
        this(null, null, null, null, null, null, null, null, null, null);
        this.playableSceneUrl = parcel.readString();
        this.originalVideoInfo = (InteractiveVideo) parcel.readParcelable(InteractiveVideo.class.getClassLoader());
        this.videoList = parcel.createTypedArrayList(InteractiveVideo.CREATOR);
        this.loading = (PlayableLoadingModel) parcel.readParcelable(PlayableLoadingModel.class.getClassLoader());
        this.transformBarModel = (TransformBarModel) parcel.readParcelable(TransformBarModel.class.getClassLoader());
        this.skipBtn = (SkipBtnModel) parcel.readParcelable(SkipBtnModel.class.getClassLoader());
        this.maskModel = (MaskModel) parcel.readParcelable(MaskModel.class.getClassLoader());
        this.itemVideoMap = parcel.readHashMap(InteractiveVideoInfo.class.getClassLoader());
        this.alphaVideoModel = parcel.createTypedArrayList(UrlSectionInfo.CREATOR);
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.videoLength = lValueOf;
        this.aid = parcel.readString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InteractiveVideoInfo(String str, InteractiveVideo interactiveVideo, List<InteractiveVideo> list, PlayableLoadingModel playableLoadingModel, TransformBarModel transformBarModel, SkipBtnModel skipBtnModel, MaskModel maskModel, Map<String, ? extends List<String>> map, List<UrlSectionInfo> list2, Long l) {
        this.playableSceneUrl = str;
        this.originalVideoInfo = interactiveVideo;
        this.videoList = list;
        this.loading = playableLoadingModel;
        this.transformBarModel = transformBarModel;
        this.skipBtn = skipBtnModel;
        this.maskModel = maskModel;
        this.itemVideoMap = map;
        this.alphaVideoModel = list2;
        this.videoLength = l;
    }
}
