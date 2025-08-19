package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AVNationalTask implements Serializable {

    @SerializedName("anchor")
    public TaskAnchorInfo anchor;

    @SerializedName("challenge_names")
    public List<String> challengeNames;

    @SerializedName("connect_music")
    public List<? extends AVMusic> connectMusic;

    @SerializedName("dynamic_activity_info")
    public String dynamicRecordActivityInfo;

    @SerializedName("mentioned_users")
    public List<? extends TaskMentionedUser> mentionedUsers;

    @SerializedName("mv_ids")
    public List<String> mvIds;

    @SerializedName("mv_type")
    public Integer mvType;

    @SerializedName("optional_materials")
    public List<Integer> optionalMaterials;

    @SerializedName("reward_type")
    public Integer rewardType;

    @SerializedName("star_atlas_extra")
    public String starAtlasExtra;

    @SerializedName("sticker_ids")
    public List<String> stickerIds;

    @SerializedName("sticker_text")
    public String stickerText;

    @SerializedName("task_type")
    public Integer taskType;

    @SerializedName("id")
    public String id = "";

    @SerializedName("mission_id")
    public String missionId = "";

    @SerializedName("mission_type")
    public String missionType = "";

    @SerializedName("mission_name")
    public String missionName = "";

    @SerializedName("has_shopping_cart_authority")
    public String hasShoppingCartAuthority = ProfileManager.VERSION;

    @SerializedName("is_limited")
    public String isLimited = "0";

    public final TaskAnchorInfo getAnchor() {
        return this.anchor;
    }

    public final List<String> getChallengeNames() {
        return this.challengeNames;
    }

    public final List<AVMusic> getConnectMusic() {
        return this.connectMusic;
    }

    public final String getDynamicRecordActivityInfo() {
        return this.dynamicRecordActivityInfo;
    }

    public final String getHasShoppingCartAuthority() {
        return this.hasShoppingCartAuthority;
    }

    public final String getId() {
        return this.id;
    }

    public final List<TaskMentionedUser> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public final String getMissionId() {
        return this.missionId;
    }

    public final String getMissionName() {
        return this.missionName;
    }

    public final String getMissionType() {
        return this.missionType;
    }

    public final List<String> getMvIds() {
        return this.mvIds;
    }

    public final Integer getMvType() {
        return this.mvType;
    }

    public final List<Integer> getOptionalMaterials() {
        return this.optionalMaterials;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public final String getStarAtlasExtra() {
        return this.starAtlasExtra;
    }

    public final List<String> getStickerIds() {
        return this.stickerIds;
    }

    public final String getStickerText() {
        return this.stickerText;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public final String isLimited() {
        return this.isLimited;
    }

    public final void setAnchor(TaskAnchorInfo taskAnchorInfo) {
        this.anchor = taskAnchorInfo;
    }

    public final void setChallengeNames(List<String> list) {
        this.challengeNames = list;
    }

    public final void setConnectMusic(List<? extends AVMusic> list) {
        this.connectMusic = list;
    }

    public final void setDynamicRecordActivityInfo(String str) {
        this.dynamicRecordActivityInfo = str;
    }

    public final void setMentionedUsers(List<? extends TaskMentionedUser> list) {
        this.mentionedUsers = list;
    }

    public final void setMvIds(List<String> list) {
        this.mvIds = list;
    }

    public final void setMvType(Integer num) {
        this.mvType = num;
    }

    public final void setOptionalMaterials(List<Integer> list) {
        this.optionalMaterials = list;
    }

    public final void setRewardType(Integer num) {
        this.rewardType = num;
    }

    public final void setStarAtlasExtra(String str) {
        this.starAtlasExtra = str;
    }

    public final void setStickerIds(List<String> list) {
        this.stickerIds = list;
    }

    public final void setStickerText(String str) {
        this.stickerText = str;
    }

    public final void setTaskType(Integer num) {
        this.taskType = num;
    }

    public final void setHasShoppingCartAuthority(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hasShoppingCartAuthority = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setLimited(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isLimited = str;
    }

    public final void setMissionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.missionId = str;
    }

    public final void setMissionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.missionName = str;
    }

    public final void setMissionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.missionType = str;
    }
}
