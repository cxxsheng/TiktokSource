package com.ss.android.ugc.aweme.services.clonex;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class NaviPublishMediaInfo {
    public final String actionName;
    public String actionPoseApplyKey;
    public String activityExtraJson;
    public final String activityVideoType;
    public ProfileAnchorInfo anchorInfo;
    public final String avatarPicturePath;
    public final String bodyPicturePath;
    public final String emotionText;
    public final Map<String, String> events;
    public final List<String> hashtags;
    public final boolean hidePublishToDaily;
    public Boolean landingFriendPageFlag;
    public final List<PublishMentionUser> mentionUsers;
    public final String missionInfoJson;
    public final String musicId;
    public final String otherUserId;
    public final String otherUserNickname;
    public final String otherUserSecId;
    public final Map<String, Effect> selectedEffectMap;
    public final int type;
    public final String videoPath;

    public final NaviPublishMediaInfo copy(String avatarPicturePath, String bodyPicturePath, String videoPath, int i, String str, String str2, String str3, String str4, String str5, List<PublishMentionUser> mentionUsers, List<String> hashtags, String str6, Map<String, String> events, Boolean bool, String str7, ProfileAnchorInfo profileAnchorInfo, String str8, String str9, Map<String, ? extends Effect> map, boolean z, String str10) {
        Intrinsics.checkNotNullParameter(avatarPicturePath, "avatarPicturePath");
        Intrinsics.checkNotNullParameter(bodyPicturePath, "bodyPicturePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(mentionUsers, "mentionUsers");
        Intrinsics.checkNotNullParameter(hashtags, "hashtags");
        Intrinsics.checkNotNullParameter(events, "events");
        return new NaviPublishMediaInfo(avatarPicturePath, bodyPicturePath, videoPath, i, str, str2, str3, str4, str5, mentionUsers, hashtags, str6, events, bool, str7, profileAnchorInfo, str8, str9, map, z, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NaviPublishMediaInfo)) {
            return false;
        }
        NaviPublishMediaInfo naviPublishMediaInfo = (NaviPublishMediaInfo) obj;
        return Intrinsics.areEqual(this.avatarPicturePath, naviPublishMediaInfo.avatarPicturePath) && Intrinsics.areEqual(this.bodyPicturePath, naviPublishMediaInfo.bodyPicturePath) && Intrinsics.areEqual(this.videoPath, naviPublishMediaInfo.videoPath) && this.type == naviPublishMediaInfo.type && Intrinsics.areEqual(this.emotionText, naviPublishMediaInfo.emotionText) && Intrinsics.areEqual(this.otherUserId, naviPublishMediaInfo.otherUserId) && Intrinsics.areEqual(this.otherUserSecId, naviPublishMediaInfo.otherUserSecId) && Intrinsics.areEqual(this.otherUserNickname, naviPublishMediaInfo.otherUserNickname) && Intrinsics.areEqual(this.actionName, naviPublishMediaInfo.actionName) && Intrinsics.areEqual(this.mentionUsers, naviPublishMediaInfo.mentionUsers) && Intrinsics.areEqual(this.hashtags, naviPublishMediaInfo.hashtags) && Intrinsics.areEqual(this.musicId, naviPublishMediaInfo.musicId) && Intrinsics.areEqual(this.events, naviPublishMediaInfo.events) && Intrinsics.areEqual(this.landingFriendPageFlag, naviPublishMediaInfo.landingFriendPageFlag) && Intrinsics.areEqual(this.activityVideoType, naviPublishMediaInfo.activityVideoType) && Intrinsics.areEqual(this.anchorInfo, naviPublishMediaInfo.anchorInfo) && Intrinsics.areEqual(this.actionPoseApplyKey, naviPublishMediaInfo.actionPoseApplyKey) && Intrinsics.areEqual(this.activityExtraJson, naviPublishMediaInfo.activityExtraJson) && Intrinsics.areEqual(this.selectedEffectMap, naviPublishMediaInfo.selectedEffectMap) && this.hidePublishToDaily == naviPublishMediaInfo.hidePublishToDaily && Intrinsics.areEqual(this.missionInfoJson, naviPublishMediaInfo.missionInfoJson);
    }

    public int hashCode() {
        int iHashCode = ((((((this.avatarPicturePath.hashCode() * 31) + this.bodyPicturePath.hashCode()) * 31) + this.videoPath.hashCode()) * 31) + this.type) * 31;
        String str = this.emotionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.otherUserId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otherUserSecId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.otherUserNickname;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.actionName;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.mentionUsers.hashCode()) * 31) + this.hashtags.hashCode()) * 31;
        String str6 = this.musicId;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.events.hashCode()) * 31;
        Boolean bool = this.landingFriendPageFlag;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.activityVideoType;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ProfileAnchorInfo profileAnchorInfo = this.anchorInfo;
        int iHashCode10 = (iHashCode9 + (profileAnchorInfo == null ? 0 : profileAnchorInfo.hashCode())) * 31;
        String str8 = this.actionPoseApplyKey;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.activityExtraJson;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Map<String, Effect> map = this.selectedEffectMap;
        int iHashCode13 = (((iHashCode12 + (map == null ? 0 : map.hashCode())) * 31) + (this.hidePublishToDaily ? 1231 : 1237)) * 31;
        String str10 = this.missionInfoJson;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "NaviPublishMediaInfo(avatarPicturePath=" + this.avatarPicturePath + ", bodyPicturePath=" + this.bodyPicturePath + ", videoPath=" + this.videoPath + ", type=" + this.type + ", emotionText=" + this.emotionText + ", otherUserId=" + this.otherUserId + ", otherUserSecId=" + this.otherUserSecId + ", otherUserNickname=" + this.otherUserNickname + ", actionName=" + this.actionName + ", mentionUsers=" + this.mentionUsers + ", hashtags=" + this.hashtags + ", musicId=" + this.musicId + ", events=" + this.events + ", landingFriendPageFlag=" + this.landingFriendPageFlag + ", activityVideoType=" + this.activityVideoType + ", anchorInfo=" + this.anchorInfo + ", actionPoseApplyKey=" + this.actionPoseApplyKey + ", activityExtraJson=" + this.activityExtraJson + ", selectedEffectMap=" + this.selectedEffectMap + ", hidePublishToDaily=" + this.hidePublishToDaily + ", missionInfoJson=" + this.missionInfoJson + ')';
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

    public final String getAvatarPicturePath() {
        return this.avatarPicturePath;
    }

    public final String getBodyPicturePath() {
        return this.bodyPicturePath;
    }

    public final String getEmotionText() {
        return this.emotionText;
    }

    public final Map<String, String> getEvents() {
        return this.events;
    }

    public final List<String> getHashtags() {
        return this.hashtags;
    }

    public final boolean getHidePublishToDaily() {
        return this.hidePublishToDaily;
    }

    public final Boolean getLandingFriendPageFlag() {
        return this.landingFriendPageFlag;
    }

    public final List<PublishMentionUser> getMentionUsers() {
        return this.mentionUsers;
    }

    public final String getMissionInfoJson() {
        return this.missionInfoJson;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOtherUserId() {
        return this.otherUserId;
    }

    public final String getOtherUserNickname() {
        return this.otherUserNickname;
    }

    public final String getOtherUserSecId() {
        return this.otherUserSecId;
    }

    public final Map<String, Effect> getSelectedEffectMap() {
        return this.selectedEffectMap;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final void setActionPoseApplyKey(String str) {
        this.actionPoseApplyKey = str;
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setAnchorInfo(ProfileAnchorInfo profileAnchorInfo) {
        this.anchorInfo = profileAnchorInfo;
    }

    public final void setLandingFriendPageFlag(Boolean bool) {
        this.landingFriendPageFlag = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NaviPublishMediaInfo(String avatarPicturePath, String bodyPicturePath, String videoPath, int i, String str, String str2, String str3, String str4, String str5, List<PublishMentionUser> mentionUsers, List<String> hashtags, String str6, Map<String, String> events, Boolean bool, String str7, ProfileAnchorInfo profileAnchorInfo, String str8, String str9, Map<String, ? extends Effect> map, boolean z, String str10) {
        Intrinsics.checkNotNullParameter(avatarPicturePath, "avatarPicturePath");
        Intrinsics.checkNotNullParameter(bodyPicturePath, "bodyPicturePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(mentionUsers, "mentionUsers");
        Intrinsics.checkNotNullParameter(hashtags, "hashtags");
        Intrinsics.checkNotNullParameter(events, "events");
        this.avatarPicturePath = avatarPicturePath;
        this.bodyPicturePath = bodyPicturePath;
        this.videoPath = videoPath;
        this.type = i;
        this.emotionText = str;
        this.otherUserId = str2;
        this.otherUserSecId = str3;
        this.otherUserNickname = str4;
        this.actionName = str5;
        this.mentionUsers = mentionUsers;
        this.hashtags = hashtags;
        this.musicId = str6;
        this.events = events;
        this.landingFriendPageFlag = bool;
        this.activityVideoType = str7;
        this.anchorInfo = profileAnchorInfo;
        this.actionPoseApplyKey = str8;
        this.activityExtraJson = str9;
        this.selectedEffectMap = map;
        this.hidePublishToDaily = z;
        this.missionInfoJson = str10;
    }
}
