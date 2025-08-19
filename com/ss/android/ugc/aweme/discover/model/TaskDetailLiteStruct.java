package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class TaskDetailLiteStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<TaskDetailLiteStruct> CREATOR = new C445510HSg(TaskDetailLiteStruct.class);

    @SerializedName("anchor")
    public TaskAnchorInfo anchor;

    @SerializedName("challenge_ids")
    public List<String> challengeIds;

    @SerializedName("challenge_names")
    public List<String> challengeNames;

    @SerializedName("connect_music")
    public List<? extends Music> connectMusic;

    @SerializedName("desc")
    public String desc;

    @SerializedName("duet_aweme")
    public List<? extends Aweme> duetAwemes;

    @SerializedName("dynamic_activity_info")
    public String dynamicActivityInfo;

    @SerializedName("elastic_layer_title")
    public String elasticLayerTitle;

    @SerializedName("example_awemes")
    @JsonAdapter(JsonToStringAdapter.class)
    public String exampleAwemes;

    @SerializedName("flash_id")
    public String flashId;

    @SerializedName("id")
    public String id;

    @SerializedName("mentioned_users")
    public List<? extends TaskMentionedUser> mentionedUsers;

    @SerializedName("mission_name")
    public String missionName;

    @SerializedName("mission_type")
    public String missionType;

    @SerializedName("music_ids")
    public List<String> musicIds;

    @SerializedName("mv_ids")
    public List<String> mvIds;

    @SerializedName("name")
    public String name;

    @SerializedName("optional_materials")
    public List<Integer> optionalMaterials;

    @SerializedName("participate_count")
    public int participateCount;

    @SerializedName("sticker_ids")
    public List<String> stickerIds;

    @SerializedName("sticker_text")
    public String stickerText;

    @SerializedName("task_button")
    public TaskButtonStruct taskButtonStruct;

    @SerializedName("task_elastic_layer")
    public List<? extends ChallengeElasticLayer> taskElasticLayer;

    @SerializedName("task_info_card")
    public TaskInfoCardStruct taskInfoCardStruct;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.desc);
        parcel.writeString(this.name);
        parcel.writeString(this.exampleAwemes);
        parcel.writeStringList(this.challengeIds);
        parcel.writeStringList(this.stickerIds);
        parcel.writeString(this.stickerText);
        parcel.writeStringList(this.musicIds);
        parcel.writeStringList(this.mvIds);
        parcel.writeStringList(this.challengeNames);
        parcel.writeTypedList(this.mentionedUsers);
        parcel.writeParcelable(this.anchor, i);
        parcel.writeTypedList(this.duetAwemes);
        parcel.writeTypedList(this.connectMusic);
        parcel.writeInt(this.participateCount);
        parcel.writeList(this.optionalMaterials);
        parcel.writeTypedList(this.taskElasticLayer);
        parcel.writeString(this.elasticLayerTitle);
        parcel.writeString(this.missionType);
        parcel.writeString(this.missionName);
        parcel.writeParcelable(this.taskInfoCardStruct, i);
        parcel.writeParcelable(this.taskButtonStruct, i);
        parcel.writeString(this.dynamicActivityInfo);
        parcel.writeString(this.flashId);
    }

    public final TaskAnchorInfo getAnchor() {
        return this.anchor;
    }

    public final List<String> getChallengeIds() {
        return this.challengeIds;
    }

    public final List<String> getChallengeNames() {
        return this.challengeNames;
    }

    public final List<Music> getConnectMusic() {
        return this.connectMusic;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<Aweme> getDuetAwemes() {
        return this.duetAwemes;
    }

    public final String getDynamicActivityInfo() {
        return this.dynamicActivityInfo;
    }

    public final String getElasticLayerTitle() {
        return this.elasticLayerTitle;
    }

    public final String getExampleAwemes() {
        return this.exampleAwemes;
    }

    public final String getFlashId() {
        return this.flashId;
    }

    public final String getId() {
        return this.id;
    }

    public final List<TaskMentionedUser> getMentionedUsers() {
        return this.mentionedUsers;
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

    public final String getName() {
        return this.name;
    }

    public final List<Integer> getOptionalMaterials() {
        return this.optionalMaterials;
    }

    public final int getParticipateCount() {
        return this.participateCount;
    }

    public final List<String> getStickerIds() {
        return this.stickerIds;
    }

    public final String getStickerText() {
        return this.stickerText;
    }

    public final TaskButtonStruct getTaskButtonStruct() {
        return this.taskButtonStruct;
    }

    public final List<ChallengeElasticLayer> getTaskElasticLayer() {
        return this.taskElasticLayer;
    }

    public final TaskInfoCardStruct getTaskInfoCardStruct() {
        return this.taskInfoCardStruct;
    }

    public TaskDetailLiteStruct() {
        this.id = "";
        this.desc = "";
        this.name = "";
        this.participateCount = -1;
        this.elasticLayerTitle = "";
        this.missionType = "";
        this.missionName = "";
    }

    public final void setAnchor(TaskAnchorInfo taskAnchorInfo) {
        this.anchor = taskAnchorInfo;
    }

    public final void setChallengeIds(List<String> list) {
        this.challengeIds = list;
    }

    public final void setChallengeNames(List<String> list) {
        this.challengeNames = list;
    }

    public final void setConnectMusic(List<? extends Music> list) {
        this.connectMusic = list;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDuetAwemes(List<? extends Aweme> list) {
        this.duetAwemes = list;
    }

    public final void setDynamicActivityInfo(String str) {
        this.dynamicActivityInfo = str;
    }

    public final void setElasticLayerTitle(String str) {
        this.elasticLayerTitle = str;
    }

    public final void setExampleAwemes(String str) {
        this.exampleAwemes = str;
    }

    public final void setFlashId(String str) {
        this.flashId = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMentionedUsers(List<? extends TaskMentionedUser> list) {
        this.mentionedUsers = list;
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

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOptionalMaterials(List<Integer> list) {
        this.optionalMaterials = list;
    }

    public final void setParticipateCount(int i) {
        this.participateCount = i;
    }

    public final void setStickerIds(List<String> list) {
        this.stickerIds = list;
    }

    public final void setStickerText(String str) {
        this.stickerText = str;
    }

    public final void setTaskButtonStruct(TaskButtonStruct taskButtonStruct) {
        this.taskButtonStruct = taskButtonStruct;
    }

    public final void setTaskElasticLayer(List<? extends ChallengeElasticLayer> list) {
        this.taskElasticLayer = list;
    }

    public final void setTaskInfoCardStruct(TaskInfoCardStruct taskInfoCardStruct) {
        this.taskInfoCardStruct = taskInfoCardStruct;
    }

    public TaskDetailLiteStruct(Parcel parcel) {
        this.id = "";
        this.desc = "";
        this.name = "";
        this.participateCount = -1;
        this.elasticLayerTitle = "";
        this.missionType = "";
        this.missionName = "";
        this.id = parcel.readString();
        this.desc = parcel.readString();
        this.name = parcel.readString();
        this.exampleAwemes = parcel.readString();
        this.challengeIds = parcel.createStringArrayList();
        this.stickerIds = parcel.createStringArrayList();
        this.stickerText = parcel.readString();
        this.musicIds = parcel.createStringArrayList();
        this.mvIds = parcel.createStringArrayList();
        this.challengeNames = parcel.createStringArrayList();
        this.mentionedUsers = parcel.createTypedArrayList(TaskMentionedUser.CREATOR);
        this.anchor = (TaskAnchorInfo) parcel.readParcelable(TaskAnchorInfo.class.getClassLoader());
        this.duetAwemes = parcel.createTypedArrayList(Aweme.CREATOR);
        this.connectMusic = parcel.createTypedArrayList(Music.CREATOR);
        this.participateCount = parcel.readInt();
        this.optionalMaterials = parcel.readArrayList(TaskDetailLiteStruct.class.getClassLoader());
        this.taskElasticLayer = parcel.createTypedArrayList(ChallengeElasticLayer.CREATOR);
        this.elasticLayerTitle = parcel.readString();
        this.missionType = parcel.readString();
        this.missionName = parcel.readString();
        this.taskInfoCardStruct = (TaskInfoCardStruct) parcel.readParcelable(TaskInfoCardStruct.class.getClassLoader());
        this.taskButtonStruct = (TaskButtonStruct) parcel.readParcelable(TaskButtonStruct.class.getClassLoader());
        this.dynamicActivityInfo = parcel.readString();
        this.flashId = parcel.readString();
    }
}
