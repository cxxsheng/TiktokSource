package com.bytedance.ies.ui_for_d.viewModel;

import android.graphics.Bitmap;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.services.clonex.ProfileAnchorInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviPublishState implements State {
    public String actionName;
    public String actionPoseApplyKey;
    public String activityExtraJson;
    public String activityVideoType;
    public ProfileAnchorInfo anchorInfo;
    public String autoSave;
    public String avatarPicLocalPath;
    public String backgroundName;
    public Bitmap bodyPicBitmap;
    public String checkDaily;
    public String dailyHint;
    public ArrayList<ProfileNaviFeatureDataModel> effectList;
    public String emotionIconUrl;
    public String emotionText;
    public boolean enableDailyForce;
    public int enterFrom;
    public boolean enterPublishPage;
    public boolean hidePublishToDaily;
    public Boolean landingFriendPageFlag;
    public String missionInfoJson;
    public String musicId;
    public String otherNickname;
    public String otherUserId;
    public String otherUserSecId;
    public String previewHint;
    public String publishButtonTitle;
    public String videoPath;

    public final ProfileNaviPublishState copy(String avatarPicLocalPath, Bitmap bitmap, String videoPath, String emotionIconUrl, String emotionText, String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, ArrayList<ProfileNaviFeatureDataModel> arrayList, String str7, Boolean bool, ProfileAnchorInfo profileAnchorInfo, String str8, String str9, boolean z2, String str10, String str11, String str12, String str13, String str14, String str15, boolean z3) {
        Intrinsics.checkNotNullParameter(avatarPicLocalPath, "avatarPicLocalPath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(emotionIconUrl, "emotionIconUrl");
        Intrinsics.checkNotNullParameter(emotionText, "emotionText");
        return new ProfileNaviPublishState(avatarPicLocalPath, bitmap, videoPath, emotionIconUrl, emotionText, str, str2, str3, str4, str5, str6, i, z, arrayList, str7, bool, profileAnchorInfo, str8, str9, z2, str10, str11, str12, str13, str14, str15, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviPublishState)) {
            return false;
        }
        ProfileNaviPublishState profileNaviPublishState = (ProfileNaviPublishState) obj;
        return Intrinsics.areEqual(this.avatarPicLocalPath, profileNaviPublishState.avatarPicLocalPath) && Intrinsics.areEqual(this.bodyPicBitmap, profileNaviPublishState.bodyPicBitmap) && Intrinsics.areEqual(this.videoPath, profileNaviPublishState.videoPath) && Intrinsics.areEqual(this.emotionIconUrl, profileNaviPublishState.emotionIconUrl) && Intrinsics.areEqual(this.emotionText, profileNaviPublishState.emotionText) && Intrinsics.areEqual(this.otherUserId, profileNaviPublishState.otherUserId) && Intrinsics.areEqual(this.otherUserSecId, profileNaviPublishState.otherUserSecId) && Intrinsics.areEqual(this.otherNickname, profileNaviPublishState.otherNickname) && Intrinsics.areEqual(this.backgroundName, profileNaviPublishState.backgroundName) && Intrinsics.areEqual(this.actionName, profileNaviPublishState.actionName) && Intrinsics.areEqual(this.musicId, profileNaviPublishState.musicId) && this.enterFrom == profileNaviPublishState.enterFrom && this.enterPublishPage == profileNaviPublishState.enterPublishPage && Intrinsics.areEqual(this.effectList, profileNaviPublishState.effectList) && Intrinsics.areEqual(this.activityVideoType, profileNaviPublishState.activityVideoType) && Intrinsics.areEqual(this.landingFriendPageFlag, profileNaviPublishState.landingFriendPageFlag) && Intrinsics.areEqual(this.anchorInfo, profileNaviPublishState.anchorInfo) && Intrinsics.areEqual(this.actionPoseApplyKey, profileNaviPublishState.actionPoseApplyKey) && Intrinsics.areEqual(this.activityExtraJson, profileNaviPublishState.activityExtraJson) && this.hidePublishToDaily == profileNaviPublishState.hidePublishToDaily && Intrinsics.areEqual(this.missionInfoJson, profileNaviPublishState.missionInfoJson) && Intrinsics.areEqual(this.publishButtonTitle, profileNaviPublishState.publishButtonTitle) && Intrinsics.areEqual(this.dailyHint, profileNaviPublishState.dailyHint) && Intrinsics.areEqual(this.checkDaily, profileNaviPublishState.checkDaily) && Intrinsics.areEqual(this.autoSave, profileNaviPublishState.autoSave) && Intrinsics.areEqual(this.previewHint, profileNaviPublishState.previewHint) && this.enableDailyForce == profileNaviPublishState.enableDailyForce;
    }

    public int hashCode() {
        int iHashCode = this.avatarPicLocalPath.hashCode() * 31;
        Bitmap bitmap = this.bodyPicBitmap;
        int iHashCode2 = (((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.videoPath.hashCode()) * 31) + this.emotionIconUrl.hashCode()) * 31) + this.emotionText.hashCode()) * 31;
        String str = this.otherUserId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.otherUserSecId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otherNickname;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.actionName;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.musicId;
        int iHashCode8 = (((((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.enterFrom) * 31) + (this.enterPublishPage ? 1231 : 1237)) * 31;
        ArrayList<ProfileNaviFeatureDataModel> arrayList = this.effectList;
        int iHashCode9 = (iHashCode8 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str7 = this.activityVideoType;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.landingFriendPageFlag;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        ProfileAnchorInfo profileAnchorInfo = this.anchorInfo;
        int iHashCode12 = (iHashCode11 + (profileAnchorInfo == null ? 0 : profileAnchorInfo.hashCode())) * 31;
        String str8 = this.actionPoseApplyKey;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.activityExtraJson;
        int iHashCode14 = (((iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.hidePublishToDaily ? 1231 : 1237)) * 31;
        String str10 = this.missionInfoJson;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.publishButtonTitle;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.dailyHint;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.checkDaily;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.autoSave;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.previewHint;
        return ((iHashCode19 + (str15 != null ? str15.hashCode() : 0)) * 31) + (this.enableDailyForce ? 1231 : 1237);
    }

    public String toString() {
        return "ProfileNaviPublishState(avatarPicLocalPath=" + this.avatarPicLocalPath + ", bodyPicBitmap=" + this.bodyPicBitmap + ", videoPath=" + this.videoPath + ", emotionIconUrl=" + this.emotionIconUrl + ", emotionText=" + this.emotionText + ", otherUserId=" + this.otherUserId + ", otherUserSecId=" + this.otherUserSecId + ", otherNickname=" + this.otherNickname + ", backgroundName=" + this.backgroundName + ", actionName=" + this.actionName + ", musicId=" + this.musicId + ", enterFrom=" + this.enterFrom + ", enterPublishPage=" + this.enterPublishPage + ", effectList=" + this.effectList + ", activityVideoType=" + this.activityVideoType + ", landingFriendPageFlag=" + this.landingFriendPageFlag + ", anchorInfo=" + this.anchorInfo + ", actionPoseApplyKey=" + this.actionPoseApplyKey + ", activityExtraJson=" + this.activityExtraJson + ", hidePublishToDaily=" + this.hidePublishToDaily + ", missionInfoJson=" + this.missionInfoJson + ", publishButtonTitle=" + this.publishButtonTitle + ", dailyHint=" + this.dailyHint + ", checkDaily=" + this.checkDaily + ", autoSave=" + this.autoSave + ", previewHint=" + this.previewHint + ", enableDailyForce=" + this.enableDailyForce + ')';
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final String getActionPoseApplyKey() {
        return this.actionPoseApplyKey;
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public final ProfileAnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public final String getAutoSave() {
        return this.autoSave;
    }

    public final String getAvatarPicLocalPath() {
        return this.avatarPicLocalPath;
    }

    public final String getBackgroundName() {
        return this.backgroundName;
    }

    public final Bitmap getBodyPicBitmap() {
        return this.bodyPicBitmap;
    }

    public final String getCheckDaily() {
        return this.checkDaily;
    }

    public final String getDailyHint() {
        return this.dailyHint;
    }

    public final ArrayList<ProfileNaviFeatureDataModel> getEffectList() {
        return this.effectList;
    }

    public final String getEmotionIconUrl() {
        return this.emotionIconUrl;
    }

    public final String getEmotionText() {
        return this.emotionText;
    }

    public final boolean getEnableDailyForce() {
        return this.enableDailyForce;
    }

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getEnterPublishPage() {
        return this.enterPublishPage;
    }

    public final boolean getHidePublishToDaily() {
        return this.hidePublishToDaily;
    }

    public final Boolean getLandingFriendPageFlag() {
        return this.landingFriendPageFlag;
    }

    public final String getMissionInfoJson() {
        return this.missionInfoJson;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOtherNickname() {
        return this.otherNickname;
    }

    public final String getOtherUserId() {
        return this.otherUserId;
    }

    public final String getOtherUserSecId() {
        return this.otherUserSecId;
    }

    public final String getPreviewHint() {
        return this.previewHint;
    }

    public final String getPublishButtonTitle() {
        return this.publishButtonTitle;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public ProfileNaviPublishState() {
        this("", null, "", "", "", "", "", null, null, null, null, 0, false, null, null, null, null, null, null, false, null, null, null, null, null, null, false);
    }

    public final void setActionName(String str) {
        this.actionName = str;
    }

    public final void setActionPoseApplyKey(String str) {
        this.actionPoseApplyKey = str;
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityVideoType(String str) {
        this.activityVideoType = str;
    }

    public final void setAnchorInfo(ProfileAnchorInfo profileAnchorInfo) {
        this.anchorInfo = profileAnchorInfo;
    }

    public final void setAutoSave(String str) {
        this.autoSave = str;
    }

    public final void setBackgroundName(String str) {
        this.backgroundName = str;
    }

    public final void setBodyPicBitmap(Bitmap bitmap) {
        this.bodyPicBitmap = bitmap;
    }

    public final void setCheckDaily(String str) {
        this.checkDaily = str;
    }

    public final void setDailyHint(String str) {
        this.dailyHint = str;
    }

    public final void setEffectList(ArrayList<ProfileNaviFeatureDataModel> arrayList) {
        this.effectList = arrayList;
    }

    public final void setEnableDailyForce(boolean z) {
        this.enableDailyForce = z;
    }

    public final void setEnterFrom(int i) {
        this.enterFrom = i;
    }

    public final void setEnterPublishPage(boolean z) {
        this.enterPublishPage = z;
    }

    public final void setHidePublishToDaily(boolean z) {
        this.hidePublishToDaily = z;
    }

    public final void setLandingFriendPageFlag(Boolean bool) {
        this.landingFriendPageFlag = bool;
    }

    public final void setMissionInfoJson(String str) {
        this.missionInfoJson = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setOtherNickname(String str) {
        this.otherNickname = str;
    }

    public final void setOtherUserId(String str) {
        this.otherUserId = str;
    }

    public final void setOtherUserSecId(String str) {
        this.otherUserSecId = str;
    }

    public final void setPreviewHint(String str) {
        this.previewHint = str;
    }

    public final void setPublishButtonTitle(String str) {
        this.publishButtonTitle = str;
    }

    public final void setAvatarPicLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarPicLocalPath = str;
    }

    public final void setEmotionIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.emotionIconUrl = str;
    }

    public final void setEmotionText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.emotionText = str;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoPath = str;
    }

    public ProfileNaviPublishState(String avatarPicLocalPath, Bitmap bitmap, String videoPath, String emotionIconUrl, String emotionText, String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, ArrayList<ProfileNaviFeatureDataModel> arrayList, String str7, Boolean bool, ProfileAnchorInfo profileAnchorInfo, String str8, String str9, boolean z2, String str10, String str11, String str12, String str13, String str14, String str15, boolean z3) {
        Intrinsics.checkNotNullParameter(avatarPicLocalPath, "avatarPicLocalPath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(emotionIconUrl, "emotionIconUrl");
        Intrinsics.checkNotNullParameter(emotionText, "emotionText");
        this.avatarPicLocalPath = avatarPicLocalPath;
        this.bodyPicBitmap = bitmap;
        this.videoPath = videoPath;
        this.emotionIconUrl = emotionIconUrl;
        this.emotionText = emotionText;
        this.otherUserId = str;
        this.otherUserSecId = str2;
        this.otherNickname = str3;
        this.backgroundName = str4;
        this.actionName = str5;
        this.musicId = str6;
        this.enterFrom = i;
        this.enterPublishPage = z;
        this.effectList = arrayList;
        this.activityVideoType = str7;
        this.landingFriendPageFlag = bool;
        this.anchorInfo = profileAnchorInfo;
        this.actionPoseApplyKey = str8;
        this.activityExtraJson = str9;
        this.hidePublishToDaily = z2;
        this.missionInfoJson = str10;
        this.publishButtonTitle = str11;
        this.dailyHint = str12;
        this.checkDaily = str13;
        this.autoSave = str14;
        this.previewHint = str15;
        this.enableDailyForce = z3;
    }
}
