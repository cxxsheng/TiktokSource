package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class NationalTask extends BaseResponse implements Serializable {

    @SerializedName("anchor")
    public TaskAnchorInfo anchor;

    @SerializedName("challenge_names")
    public List<String> challengeNames;

    @SerializedName("connect_music")
    public List<? extends Music> connectMusic;

    @SerializedName("duet_awemes")
    public List<? extends Aweme> duetAwemes;

    @SerializedName("dynamic_activity_info")
    public String dynamicActivityInfo;

    @SerializedName("dynamic_camera_schema")
    public String dynamicCameraSchema;

    @SerializedName("flash_id")
    public String flashId;

    @SerializedName("live_record")
    public LiveRecord liveRecord;

    @SerializedName("mentioned_users")
    public List<? extends TaskMentionedUser> mentionedUsers;

    @SerializedName("music_ids")
    public List<String> musicIds;

    @SerializedName("mv_ids")
    public List<String> mvIds;

    @SerializedName("mv_type")
    public Integer mvType;

    @SerializedName("name")
    public String name;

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

    @SerializedName("is_commerce_camera")
    public Boolean isCommerceCamera = Boolean.FALSE;

    @SerializedName("game_tpl_id")
    public String dynamicCommerceCameraLynxChannel = "";

    public final TaskAnchorInfo getAnchor() {
        return this.anchor;
    }

    public final List<String> getChallengeNames() {
        return this.challengeNames;
    }

    public final List<Music> getConnectMusic() {
        return this.connectMusic;
    }

    public final List<Aweme> getDuetAwemes() {
        return this.duetAwemes;
    }

    public final String getDynamicActivityInfo() {
        return this.dynamicActivityInfo;
    }

    public final String getDynamicCameraSchema() {
        return this.dynamicCameraSchema;
    }

    public final String getDynamicCommerceCameraLynxChannel() {
        return this.dynamicCommerceCameraLynxChannel;
    }

    public final String getFlashId() {
        return this.flashId;
    }

    public final String getHasShoppingCartAuthority() {
        return this.hasShoppingCartAuthority;
    }

    public final String getId() {
        return this.id;
    }

    public final LiveRecord getLiveRecord() {
        return this.liveRecord;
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

    public final List<String> getMusicIds() {
        return this.musicIds;
    }

    public final List<String> getMvIds() {
        return this.mvIds;
    }

    public final Integer getMvType() {
        return this.mvType;
    }

    public final String getName() {
        return this.name;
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

    public final Boolean isCommerceCamera() {
        return this.isCommerceCamera;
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

    public final void setCommerceCamera(Boolean bool) {
        this.isCommerceCamera = bool;
    }

    public final void setConnectMusic(List<? extends Music> list) {
        this.connectMusic = list;
    }

    public final void setDuetAwemes(List<? extends Aweme> list) {
        this.duetAwemes = list;
    }

    public final void setDynamicActivityInfo(String str) {
        this.dynamicActivityInfo = str;
    }

    public final void setDynamicCameraSchema(String str) {
        this.dynamicCameraSchema = str;
    }

    public final void setDynamicCommerceCameraLynxChannel(String str) {
        this.dynamicCommerceCameraLynxChannel = str;
    }

    public final void setFlashId(String str) {
        this.flashId = str;
    }

    public final void setHasShoppingCartAuthority(String str) {
        this.hasShoppingCartAuthority = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLimited(String str) {
        this.isLimited = str;
    }

    public final void setLiveRecord(LiveRecord liveRecord) {
        this.liveRecord = liveRecord;
    }

    public final void setMentionedUsers(List<? extends TaskMentionedUser> list) {
        this.mentionedUsers = list;
    }

    public final void setMissionId(String str) {
        this.missionId = str;
    }

    public final void setMissionName(String str) {
        this.missionName = str;
    }

    public final void setMissionType(String str) {
        this.missionType = str;
    }

    public final void setMusicIds(List<String> list) {
        this.musicIds = list;
    }

    public final void setMvIds(List<String> list) {
        this.mvIds = list;
    }

    public final void setMvType(Integer num) {
        this.mvType = num;
    }

    public final void setName(String str) {
        this.name = str;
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
}
