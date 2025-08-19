package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishExternalModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishExternalModel> CREATOR = new Parcelable.Creator<PublishExternalModel>() { // from class: X.0T5R
        @Override // android.os.Parcelable.Creator
        public final PublishExternalModel[] newArray(int i) {
            return new PublishExternalModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishExternalModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            LinkedHashMap linkedHashMap;
            Integer numValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MagicReportData magicReportDataCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                magicReportDataCreateFromParcel = MagicReportData.CREATOR.createFromParcel(parcel);
            }
            MagicReportData magicReportData = magicReportDataCreateFromParcel;
            String string7 = parcel.readString();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            return new PublishExternalModel(string, boolValueOf, string2, string3, string4, linkedHashMap, string5, numValueOf, boolValueOf2, numValueOf2, z3, string6, magicReportData, string7, i3, i4, string8, string9, string10, z4, z5, parcel.readString());
        }
    };

    @SerializedName("activity_extra_json_content")
    public String activityExtraJsonContent;

    @SerializedName("activity_mob_content")
    public String activityMobContent;

    @SerializedName("challenge_tasl_key")
    public String challengeTaskKey;

    @SerializedName("compiler_success_count")
    public int compilerSuccessCount;

    @SerializedName("enter_publish_page_count")
    public int enterPublishPageCount;

    @SerializedName("isAllowNearbyPublish")
    public Boolean isAllowNearbyPublish;

    @SerializedName("isOpenNearbyRecommendSwitch")
    public Boolean isOpenNearbyRecommendSwitch;

    @SerializedName("isTC21VideoLandingNearby")
    public boolean isTC21VideoLandingNearby;

    @SerializedName("magic_report_data")
    public MagicReportData magicReportData;

    @SerializedName("nearbyPublishChoseCircleId")
    public String nearbyPublishChoseCircleId;

    @SerializedName("nearbyPublishChoseCircleName")
    public String nearbyPublishChoseCircleName;

    @SerializedName("nearbyPublishDefaultChoseCircleId")
    public String nearbyPublishDefaultChoseCircleId;

    @SerializedName("nearbyPublishDesc")
    public String nearbyPublishDesc;

    @SerializedName("nearbyPublishInputGuide")
    public String nearbyPublishInputGuide;

    @SerializedName("nearbyPublishMocBundle")
    public Map<String, String> nearbyPublishMocParams;

    @SerializedName("douyin_nearby_publish_mode")
    public Integer nearbyPublishMode;

    @SerializedName("nearbyPublishIsAddCircle")
    public Integer nearbyPublishType;

    @SerializedName("aweme_notice_id")
    public String noticeId;

    @SerializedName("poi_footprint_video")
    public boolean poiFootprintVideo;

    @SerializedName("poi_landing_nearby")
    public boolean poiLandingNearBy;

    @SerializedName("searchPublishTheme")
    public String searchPublishTheme;

    @SerializedName("track_params")
    public String trackingParams;

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishChoseCircleId$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishChoseCircleName$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishDefaultChoseCircleId$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishDesc$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishInputGuide$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishMocParams$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishMode$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void getNearbyPublishType$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void isAllowNearbyPublish$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void isOpenNearbyRecommendSwitch$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "don't use this anymore", replaceWith = @ReplaceWith(expression = "NearbyModel", imports = {}))
    public static /* synthetic */ void isTC21VideoLandingNearby$annotations() {
    }

    public final PublishExternalModel copy(String str, Boolean bool, String str2, String str3, String str4, Map<String, String> map, String str5, Integer num, Boolean bool2, Integer num2, boolean z, String str6, MagicReportData magicReportData, String str7, int i, int i2, String str8, String str9, String str10, boolean z2, boolean z3, String str11) {
        return new PublishExternalModel(str, bool, str2, str3, str4, map, str5, num, bool2, num2, z, str6, magicReportData, str7, i, i2, str8, str9, str10, z2, z3, str11);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishExternalModel)) {
            return false;
        }
        PublishExternalModel publishExternalModel = (PublishExternalModel) obj;
        return Intrinsics.areEqual(this.nearbyPublishInputGuide, publishExternalModel.nearbyPublishInputGuide) && Intrinsics.areEqual(this.isOpenNearbyRecommendSwitch, publishExternalModel.isOpenNearbyRecommendSwitch) && Intrinsics.areEqual(this.nearbyPublishDefaultChoseCircleId, publishExternalModel.nearbyPublishDefaultChoseCircleId) && Intrinsics.areEqual(this.nearbyPublishChoseCircleId, publishExternalModel.nearbyPublishChoseCircleId) && Intrinsics.areEqual(this.nearbyPublishChoseCircleName, publishExternalModel.nearbyPublishChoseCircleName) && Intrinsics.areEqual(this.nearbyPublishMocParams, publishExternalModel.nearbyPublishMocParams) && Intrinsics.areEqual(this.nearbyPublishDesc, publishExternalModel.nearbyPublishDesc) && Intrinsics.areEqual(this.nearbyPublishType, publishExternalModel.nearbyPublishType) && Intrinsics.areEqual(this.isAllowNearbyPublish, publishExternalModel.isAllowNearbyPublish) && Intrinsics.areEqual(this.nearbyPublishMode, publishExternalModel.nearbyPublishMode) && this.isTC21VideoLandingNearby == publishExternalModel.isTC21VideoLandingNearby && Intrinsics.areEqual(this.searchPublishTheme, publishExternalModel.searchPublishTheme) && Intrinsics.areEqual(this.magicReportData, publishExternalModel.magicReportData) && Intrinsics.areEqual(this.activityMobContent, publishExternalModel.activityMobContent) && this.compilerSuccessCount == publishExternalModel.compilerSuccessCount && this.enterPublishPageCount == publishExternalModel.enterPublishPageCount && Intrinsics.areEqual(this.trackingParams, publishExternalModel.trackingParams) && Intrinsics.areEqual(this.challengeTaskKey, publishExternalModel.challengeTaskKey) && Intrinsics.areEqual(this.activityExtraJsonContent, publishExternalModel.activityExtraJsonContent) && this.poiFootprintVideo == publishExternalModel.poiFootprintVideo && this.poiLandingNearBy == publishExternalModel.poiLandingNearBy && Intrinsics.areEqual(this.noticeId, publishExternalModel.noticeId);
    }

    public int hashCode() {
        String str = this.nearbyPublishInputGuide;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isOpenNearbyRecommendSwitch;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.nearbyPublishDefaultChoseCircleId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nearbyPublishChoseCircleId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nearbyPublishChoseCircleName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.nearbyPublishMocParams;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.nearbyPublishDesc;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.nearbyPublishType;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.isAllowNearbyPublish;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.nearbyPublishMode;
        int iHashCode10 = (((iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.isTC21VideoLandingNearby ? 1231 : 1237)) * 31;
        String str6 = this.searchPublishTheme;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MagicReportData magicReportData = this.magicReportData;
        int iHashCode12 = (iHashCode11 + (magicReportData == null ? 0 : magicReportData.hashCode())) * 31;
        String str7 = this.activityMobContent;
        int iHashCode13 = (((((iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.compilerSuccessCount) * 31) + this.enterPublishPageCount) * 31;
        String str8 = this.trackingParams;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.challengeTaskKey;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.activityExtraJsonContent;
        int iHashCode16 = (((((iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31) + (this.poiFootprintVideo ? 1231 : 1237)) * 31) + (this.poiLandingNearBy ? 1231 : 1237)) * 31;
        String str11 = this.noticeId;
        return iHashCode16 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "PublishExternalModel(nearbyPublishInputGuide=" + this.nearbyPublishInputGuide + ", isOpenNearbyRecommendSwitch=" + this.isOpenNearbyRecommendSwitch + ", nearbyPublishDefaultChoseCircleId=" + this.nearbyPublishDefaultChoseCircleId + ", nearbyPublishChoseCircleId=" + this.nearbyPublishChoseCircleId + ", nearbyPublishChoseCircleName=" + this.nearbyPublishChoseCircleName + ", nearbyPublishMocParams=" + this.nearbyPublishMocParams + ", nearbyPublishDesc=" + this.nearbyPublishDesc + ", nearbyPublishType=" + this.nearbyPublishType + ", isAllowNearbyPublish=" + this.isAllowNearbyPublish + ", nearbyPublishMode=" + this.nearbyPublishMode + ", isTC21VideoLandingNearby=" + this.isTC21VideoLandingNearby + ", searchPublishTheme=" + this.searchPublishTheme + ", magicReportData=" + this.magicReportData + ", activityMobContent=" + this.activityMobContent + ", compilerSuccessCount=" + this.compilerSuccessCount + ", enterPublishPageCount=" + this.enterPublishPageCount + ", trackingParams=" + this.trackingParams + ", challengeTaskKey=" + this.challengeTaskKey + ", activityExtraJsonContent=" + this.activityExtraJsonContent + ", poiFootprintVideo=" + this.poiFootprintVideo + ", poiLandingNearBy=" + this.poiLandingNearBy + ", noticeId=" + this.noticeId + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.nearbyPublishInputGuide);
        Boolean bool = this.isOpenNearbyRecommendSwitch;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.nearbyPublishDefaultChoseCircleId);
        dest.writeString(this.nearbyPublishChoseCircleId);
        dest.writeString(this.nearbyPublishChoseCircleName);
        Map<String, String> map = this.nearbyPublishMocParams;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeString(this.nearbyPublishDesc);
        Integer num = this.nearbyPublishType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool2 = this.isAllowNearbyPublish;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.nearbyPublishMode;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.isTC21VideoLandingNearby ? 1 : 0);
        dest.writeString(this.searchPublishTheme);
        MagicReportData magicReportData = this.magicReportData;
        if (magicReportData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            magicReportData.writeToParcel(dest, i);
        }
        dest.writeString(this.activityMobContent);
        dest.writeInt(this.compilerSuccessCount);
        dest.writeInt(this.enterPublishPageCount);
        dest.writeString(this.trackingParams);
        dest.writeString(this.challengeTaskKey);
        dest.writeString(this.activityExtraJsonContent);
        dest.writeInt(this.poiFootprintVideo ? 1 : 0);
        dest.writeInt(this.poiLandingNearBy ? 1 : 0);
        dest.writeString(this.noticeId);
    }

    public final String getActivityExtraJsonContent() {
        return this.activityExtraJsonContent;
    }

    public final String getActivityMobContent() {
        return this.activityMobContent;
    }

    public final String getChallengeTaskKey() {
        return this.challengeTaskKey;
    }

    public final int getCompilerSuccessCount() {
        return this.compilerSuccessCount;
    }

    public final int getEnterPublishPageCount() {
        return this.enterPublishPageCount;
    }

    public final MagicReportData getMagicReportData() {
        return this.magicReportData;
    }

    public final String getNearbyPublishChoseCircleId() {
        return this.nearbyPublishChoseCircleId;
    }

    public final String getNearbyPublishChoseCircleName() {
        return this.nearbyPublishChoseCircleName;
    }

    public final String getNearbyPublishDefaultChoseCircleId() {
        return this.nearbyPublishDefaultChoseCircleId;
    }

    public final String getNearbyPublishDesc() {
        return this.nearbyPublishDesc;
    }

    public final String getNearbyPublishInputGuide() {
        return this.nearbyPublishInputGuide;
    }

    public final Map<String, String> getNearbyPublishMocParams() {
        return this.nearbyPublishMocParams;
    }

    public final Integer getNearbyPublishMode() {
        return this.nearbyPublishMode;
    }

    public final Integer getNearbyPublishType() {
        return this.nearbyPublishType;
    }

    public final String getNoticeId() {
        return this.noticeId;
    }

    public final boolean getPoiFootprintVideo() {
        return this.poiFootprintVideo;
    }

    public final boolean getPoiLandingNearBy() {
        return this.poiLandingNearBy;
    }

    public final String getSearchPublishTheme() {
        return this.searchPublishTheme;
    }

    public final String getTrackingParams() {
        return this.trackingParams;
    }

    public final Boolean isAllowNearbyPublish() {
        return this.isAllowNearbyPublish;
    }

    public final Boolean isOpenNearbyRecommendSwitch() {
        return this.isOpenNearbyRecommendSwitch;
    }

    public final boolean isTC21VideoLandingNearby() {
        return this.isTC21VideoLandingNearby;
    }

    public PublishExternalModel() {
        this(null, null, null, null, null, null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, false, false, null);
    }

    public final void setActivityExtraJsonContent(String str) {
        this.activityExtraJsonContent = str;
    }

    public final void setActivityMobContent(String str) {
        this.activityMobContent = str;
    }

    public final void setAllowNearbyPublish(Boolean bool) {
        this.isAllowNearbyPublish = bool;
    }

    public final void setChallengeTaskKey(String str) {
        this.challengeTaskKey = str;
    }

    public final void setCompilerSuccessCount(int i) {
        this.compilerSuccessCount = i;
    }

    public final void setEnterPublishPageCount(int i) {
        this.enterPublishPageCount = i;
    }

    public final void setMagicReportData(MagicReportData magicReportData) {
        this.magicReportData = magicReportData;
    }

    public final void setNearbyPublishChoseCircleId(String str) {
        this.nearbyPublishChoseCircleId = str;
    }

    public final void setNearbyPublishChoseCircleName(String str) {
        this.nearbyPublishChoseCircleName = str;
    }

    public final void setNearbyPublishDefaultChoseCircleId(String str) {
        this.nearbyPublishDefaultChoseCircleId = str;
    }

    public final void setNearbyPublishDesc(String str) {
        this.nearbyPublishDesc = str;
    }

    public final void setNearbyPublishInputGuide(String str) {
        this.nearbyPublishInputGuide = str;
    }

    public final void setNearbyPublishMocParams(Map<String, String> map) {
        this.nearbyPublishMocParams = map;
    }

    public final void setNearbyPublishMode(Integer num) {
        this.nearbyPublishMode = num;
    }

    public final void setNearbyPublishType(Integer num) {
        this.nearbyPublishType = num;
    }

    public final void setNoticeId(String str) {
        this.noticeId = str;
    }

    public final void setOpenNearbyRecommendSwitch(Boolean bool) {
        this.isOpenNearbyRecommendSwitch = bool;
    }

    public final void setPoiFootprintVideo(boolean z) {
        this.poiFootprintVideo = z;
    }

    public final void setPoiLandingNearBy(boolean z) {
        this.poiLandingNearBy = z;
    }

    public final void setSearchPublishTheme(String str) {
        this.searchPublishTheme = str;
    }

    public final void setTC21VideoLandingNearby(boolean z) {
        this.isTC21VideoLandingNearby = z;
    }

    public final void setTrackingParams(String str) {
        this.trackingParams = str;
    }

    public PublishExternalModel(String str, Boolean bool, String str2, String str3, String str4, Map<String, String> map, String str5, Integer num, Boolean bool2, Integer num2, boolean z, String str6, MagicReportData magicReportData, String str7, int i, int i2, String str8, String str9, String str10, boolean z2, boolean z3, String str11) {
        this.nearbyPublishInputGuide = str;
        this.isOpenNearbyRecommendSwitch = bool;
        this.nearbyPublishDefaultChoseCircleId = str2;
        this.nearbyPublishChoseCircleId = str3;
        this.nearbyPublishChoseCircleName = str4;
        this.nearbyPublishMocParams = map;
        this.nearbyPublishDesc = str5;
        this.nearbyPublishType = num;
        this.isAllowNearbyPublish = bool2;
        this.nearbyPublishMode = num2;
        this.isTC21VideoLandingNearby = z;
        this.searchPublishTheme = str6;
        this.magicReportData = magicReportData;
        this.activityMobContent = str7;
        this.compilerSuccessCount = i;
        this.enterPublishPageCount = i2;
        this.trackingParams = str8;
        this.challengeTaskKey = str9;
        this.activityExtraJsonContent = str10;
        this.poiFootprintVideo = z2;
        this.poiLandingNearBy = z3;
        this.noticeId = str11;
    }
}
