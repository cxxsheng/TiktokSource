package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;

/* loaded from: classes22.dex */
public final class VideoBindMaterial {

    @SerializedName("challenge_names")
    public List<String> challengeNames;

    @SerializedName("connect_music")
    public List<? extends AVMusic> connectMusic;

    @SerializedName("duet_id")
    public String duetId;

    @SerializedName("mentioned_users")
    public List<? extends TaskMentionedUser> mentionedUsers;

    @SerializedName("music_ids")
    public List<String> musicIds;

    @SerializedName("mv_ids")
    public List<String> mvIds;

    @SerializedName("mv_type")
    public Integer mvType;

    @SerializedName("optional_materials")
    public List<Integer> optionalMaterials;

    @SerializedName("sticker_ids")
    public List<String> stickerIds;

    @SerializedName("sticker_text")
    public String stickerText;

    @SerializedName("sticker_texts")
    public List<String> stickerTextList;

    public final List<String> getChallengeNames() {
        return this.challengeNames;
    }

    public final List<AVMusic> getConnectMusic() {
        return this.connectMusic;
    }

    public final String getDuetId() {
        return this.duetId;
    }

    public final List<TaskMentionedUser> getMentionedUsers() {
        return this.mentionedUsers;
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

    public final List<Integer> getOptionalMaterials() {
        return this.optionalMaterials;
    }

    public final List<String> getStickerIds() {
        return this.stickerIds;
    }

    public final String getStickerText() {
        return this.stickerText;
    }

    public final List<String> getStickerTextList() {
        return this.stickerTextList;
    }

    public final void setChallengeNames(List<String> list) {
        this.challengeNames = list;
    }

    public final void setConnectMusic(List<? extends AVMusic> list) {
        this.connectMusic = list;
    }

    public final void setDuetId(String str) {
        this.duetId = str;
    }

    public final void setMentionedUsers(List<? extends TaskMentionedUser> list) {
        this.mentionedUsers = list;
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

    public final void setOptionalMaterials(List<Integer> list) {
        this.optionalMaterials = list;
    }

    public final void setStickerIds(List<String> list) {
        this.stickerIds = list;
    }

    public final void setStickerText(String str) {
        this.stickerText = str;
    }

    public final void setStickerTextList(List<String> list) {
        this.stickerTextList = list;
    }
}
