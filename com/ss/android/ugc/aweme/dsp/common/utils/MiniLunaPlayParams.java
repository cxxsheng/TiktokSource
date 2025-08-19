package com.ss.android.ugc.aweme.dsp.common.utils;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaPlayParams implements Serializable {

    @SerializedName("artist_id")
    public final List<String> artistId;

    @SerializedName("audio_type")
    public final String audioType;

    @SerializedName("copyright_type")
    public final String copyRightType;

    @SerializedName("group_download_level")
    public final String groupDownloadLevel;

    @SerializedName("group_payment_type")
    public final String groupPaymentType;

    @SerializedName("group_playable_level")
    public final String groupPlayableLevel;

    @SerializedName("group_type")
    public final String groupType;

    @SerializedName("is_red_collected")
    public final boolean isRedCollected;

    @SerializedName("media_type")
    public final String mediaType;

    @SerializedName("meta_song_id")
    public final String metaSongId;

    @SerializedName("media_id")
    public final String musicId;

    @SerializedName("play_action_type")
    public final String playActionType;

    @SerializedName("play_mode")
    public final String playMode;

    @SerializedName("pre_risk_result")
    public final String preRiskResult;

    @SerializedName("queue_type")
    public final String queueType;

    public final MiniLunaPlayParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, String str12, String str13, List<String> list) {
        return new MiniLunaPlayParams(str, str2, str3, str4, str5, str6, str7, z, str8, str9, str10, str11, str12, str13, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaPlayParams)) {
            return false;
        }
        MiniLunaPlayParams miniLunaPlayParams = (MiniLunaPlayParams) obj;
        return Intrinsics.areEqual(this.copyRightType, miniLunaPlayParams.copyRightType) && Intrinsics.areEqual(this.audioType, miniLunaPlayParams.audioType) && Intrinsics.areEqual(this.mediaType, miniLunaPlayParams.mediaType) && Intrinsics.areEqual(this.metaSongId, miniLunaPlayParams.metaSongId) && Intrinsics.areEqual(this.musicId, miniLunaPlayParams.musicId) && Intrinsics.areEqual(this.preRiskResult, miniLunaPlayParams.preRiskResult) && Intrinsics.areEqual(this.groupPaymentType, miniLunaPlayParams.groupPaymentType) && this.isRedCollected == miniLunaPlayParams.isRedCollected && Intrinsics.areEqual(this.playMode, miniLunaPlayParams.playMode) && Intrinsics.areEqual(this.playActionType, miniLunaPlayParams.playActionType) && Intrinsics.areEqual(this.groupPlayableLevel, miniLunaPlayParams.groupPlayableLevel) && Intrinsics.areEqual(this.groupDownloadLevel, miniLunaPlayParams.groupDownloadLevel) && Intrinsics.areEqual(this.queueType, miniLunaPlayParams.queueType) && Intrinsics.areEqual(this.groupType, miniLunaPlayParams.groupType) && Intrinsics.areEqual(this.artistId, miniLunaPlayParams.artistId);
    }

    public int hashCode() {
        String str = this.copyRightType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.audioType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mediaType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metaSongId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.musicId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.preRiskResult;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.groupPaymentType;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.isRedCollected ? 1231 : 1237)) * 31;
        String str8 = this.playMode;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.playActionType;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.groupPlayableLevel;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.groupDownloadLevel;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.queueType;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.groupType;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<String> list = this.artistId;
        return iHashCode13 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MiniLunaPlayParams(copyRightType=" + this.copyRightType + ", audioType=" + this.audioType + ", mediaType=" + this.mediaType + ", metaSongId=" + this.metaSongId + ", musicId=" + this.musicId + ", preRiskResult=" + this.preRiskResult + ", groupPaymentType=" + this.groupPaymentType + ", isRedCollected=" + this.isRedCollected + ", playMode=" + this.playMode + ", playActionType=" + this.playActionType + ", groupPlayableLevel=" + this.groupPlayableLevel + ", groupDownloadLevel=" + this.groupDownloadLevel + ", queueType=" + this.queueType + ", groupType=" + this.groupType + ", artistId=" + this.artistId + ')';
    }

    public final List<String> getArtistId() {
        return this.artistId;
    }

    public final String getAudioType() {
        return this.audioType;
    }

    public final String getCopyRightType() {
        return this.copyRightType;
    }

    public final String getGroupDownloadLevel() {
        return this.groupDownloadLevel;
    }

    public final String getGroupPaymentType() {
        return this.groupPaymentType;
    }

    public final String getGroupPlayableLevel() {
        return this.groupPlayableLevel;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getMetaSongId() {
        return this.metaSongId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getPlayActionType() {
        return this.playActionType;
    }

    public final String getPlayMode() {
        return this.playMode;
    }

    public final String getPreRiskResult() {
        return this.preRiskResult;
    }

    public final String getQueueType() {
        return this.queueType;
    }

    public final boolean isRedCollected() {
        return this.isRedCollected;
    }

    public MiniLunaPlayParams() {
        this(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
    }

    public MiniLunaPlayParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, String str12, String str13, List<String> list) {
        this.copyRightType = str;
        this.audioType = str2;
        this.mediaType = str3;
        this.metaSongId = str4;
        this.musicId = str5;
        this.preRiskResult = str6;
        this.groupPaymentType = str7;
        this.isRedCollected = z;
        this.playMode = str8;
        this.playActionType = str9;
        this.groupPlayableLevel = str10;
        this.groupDownloadLevel = str11;
        this.queueType = str12;
        this.groupType = str13;
        this.artistId = list;
    }
}
