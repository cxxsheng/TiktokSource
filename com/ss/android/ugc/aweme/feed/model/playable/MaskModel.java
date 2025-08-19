package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MaskModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<MaskModel> CREATOR = new C445510HSg(MaskModel.class);

    @SerializedName("app_info_list")
    public final List<AppInfoModel> appInfoList;

    @SerializedName("background_info")
    public final BackgroundInfo backgroundInfo;

    @SerializedName("fallback_image")
    public final UrlModel fallbackImage;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("picture_info")
    public final PictureInfo pictureInfo;

    @SerializedName("rating")
    public final RatingModel ratingModel;

    @SerializedName("reward_info")
    public final RewardInfoModel rewardInfo;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("tag_list")
    public final List<TagModel> tagList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("transform_info")
    public final TransformInfo transformInfo;

    public final MaskModel copy(UrlModel urlModel, String str, String str2, RewardInfoModel rewardInfoModel, List<TagModel> list, RatingModel ratingModel, List<AppInfoModel> list2, TransformInfo transformInfo, PictureInfo pictureInfo, BackgroundInfo backgroundInfo, UrlModel urlModel2) {
        return new MaskModel(urlModel, str, str2, rewardInfoModel, list, ratingModel, list2, transformInfo, pictureInfo, backgroundInfo, urlModel2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaskModel)) {
            return false;
        }
        MaskModel maskModel = (MaskModel) obj;
        return Intrinsics.areEqual(this.icon, maskModel.icon) && Intrinsics.areEqual(this.title, maskModel.title) && Intrinsics.areEqual(this.subtitle, maskModel.subtitle) && Intrinsics.areEqual(this.rewardInfo, maskModel.rewardInfo) && Intrinsics.areEqual(this.tagList, maskModel.tagList) && Intrinsics.areEqual(this.ratingModel, maskModel.ratingModel) && Intrinsics.areEqual(this.appInfoList, maskModel.appInfoList) && Intrinsics.areEqual(this.transformInfo, maskModel.transformInfo) && Intrinsics.areEqual(this.pictureInfo, maskModel.pictureInfo) && Intrinsics.areEqual(this.backgroundInfo, maskModel.backgroundInfo) && Intrinsics.areEqual(this.fallbackImage, maskModel.fallbackImage);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        RewardInfoModel rewardInfoModel = this.rewardInfo;
        int iHashCode4 = (iHashCode3 + (rewardInfoModel == null ? 0 : rewardInfoModel.hashCode())) * 31;
        List<TagModel> list = this.tagList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        RatingModel ratingModel = this.ratingModel;
        int iHashCode6 = (iHashCode5 + (ratingModel == null ? 0 : ratingModel.hashCode())) * 31;
        List<AppInfoModel> list2 = this.appInfoList;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        TransformInfo transformInfo = this.transformInfo;
        int iHashCode8 = (iHashCode7 + (transformInfo == null ? 0 : transformInfo.hashCode())) * 31;
        PictureInfo pictureInfo = this.pictureInfo;
        int iHashCode9 = (iHashCode8 + (pictureInfo == null ? 0 : pictureInfo.hashCode())) * 31;
        BackgroundInfo backgroundInfo = this.backgroundInfo;
        int iHashCode10 = (iHashCode9 + (backgroundInfo == null ? 0 : backgroundInfo.hashCode())) * 31;
        UrlModel urlModel2 = this.fallbackImage;
        return iHashCode10 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        return "MaskModel(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", rewardInfo=" + this.rewardInfo + ", tagList=" + this.tagList + ", ratingModel=" + this.ratingModel + ", appInfoList=" + this.appInfoList + ", transformInfo=" + this.transformInfo + ", pictureInfo=" + this.pictureInfo + ", backgroundInfo=" + this.backgroundInfo + ", fallbackImage=" + this.fallbackImage + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeParcelable(this.rewardInfo, i);
        parcel.writeTypedList(this.tagList);
        parcel.writeParcelable(this.ratingModel, i);
        parcel.writeTypedList(this.appInfoList);
        parcel.writeParcelable(this.transformInfo, i);
        parcel.writeParcelable(this.pictureInfo, i);
        parcel.writeParcelable(this.backgroundInfo, i);
        parcel.writeParcelable(this.fallbackImage, i);
    }

    public final List<AppInfoModel> getAppInfoList() {
        return this.appInfoList;
    }

    public final BackgroundInfo getBackgroundInfo() {
        return this.backgroundInfo;
    }

    public final UrlModel getFallbackImage() {
        return this.fallbackImage;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final PictureInfo getPictureInfo() {
        return this.pictureInfo;
    }

    public final RatingModel getRatingModel() {
        return this.ratingModel;
    }

    public final RewardInfoModel getRewardInfo() {
        return this.rewardInfo;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<TagModel> getTagList() {
        return this.tagList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TransformInfo getTransformInfo() {
        return this.transformInfo;
    }

    public MaskModel() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public MaskModel(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.rewardInfo = (RewardInfoModel) parcel.readParcelable(RewardInfoModel.class.getClassLoader());
        this.tagList = parcel.createTypedArrayList(TagModel.CREATOR);
        this.ratingModel = (RatingModel) parcel.readParcelable(RatingModel.class.getClassLoader());
        this.appInfoList = parcel.createTypedArrayList(AppInfoModel.CREATOR);
        this.transformInfo = (TransformInfo) parcel.readParcelable(TransformInfo.class.getClassLoader());
        this.pictureInfo = (PictureInfo) parcel.readParcelable(PictureInfo.class.getClassLoader());
        this.backgroundInfo = (BackgroundInfo) parcel.readParcelable(BackgroundInfo.class.getClassLoader());
        this.fallbackImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public MaskModel(UrlModel urlModel, String str, String str2, RewardInfoModel rewardInfoModel, List<TagModel> list, RatingModel ratingModel, List<AppInfoModel> list2, TransformInfo transformInfo, PictureInfo pictureInfo, BackgroundInfo backgroundInfo, UrlModel urlModel2) {
        this.icon = urlModel;
        this.title = str;
        this.subtitle = str2;
        this.rewardInfo = rewardInfoModel;
        this.tagList = list;
        this.ratingModel = ratingModel;
        this.appInfoList = list2;
        this.transformInfo = transformInfo;
        this.pictureInfo = pictureInfo;
        this.backgroundInfo = backgroundInfo;
        this.fallbackImage = urlModel2;
    }
}
