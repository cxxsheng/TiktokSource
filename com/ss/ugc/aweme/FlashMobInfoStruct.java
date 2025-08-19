package com.ss.ugc.aweme;

import X.C09E0;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class FlashMobInfoStruct implements Serializable, Parcelable {

    @SerializedName("audio_path_list")
    public List<String> audioPathList;

    @SerializedName("audio_text")
    public String audioText;

    @SerializedName("audio_track_duration")
    public int audioTrackDuration;

    @SerializedName("audio_track_file_path")
    public String audioTrackFilePath;

    @SerializedName("audio_track_index")
    public int audioTrackIndex;

    @SerializedName("commerce_hashtag_id")
    public String commerceHashtagId;

    @SerializedName("commerce_sticker_id")
    public String commerceStickerId;

    @SerializedName("config_right_button_schema")
    public String configRightButtonSchema;

    @SerializedName("count")
    public long count;

    @SerializedName("count_str")
    public String countStr;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("creator_aweme_id")
    public String creatorAwemeId;

    @SerializedName("creator_nick_name")
    public String creatorNickName;

    @SerializedName("creator_uid")
    public long creatorUid;

    @SerializedName("force_bind_hashtag")
    public int forceBindHashtag;

    @SerializedName("force_insert_inspiration_index")
    public int forceInsertInspirationIndex;

    @SerializedName("from_red_packet")
    public int fromRedPacket;

    @SerializedName("has_read_text_audio")
    public boolean hasReadTextAudio;

    @SerializedName("id")
    public String id;

    @SerializedName("inspiration_channel")
    public String inspirationChannel;

    @SerializedName("inspiration_id")
    public String inspirationId;

    @SerializedName("inspiration_type")
    public String inspirationType;

    @SerializedName("is_commerce_flashmob")
    public boolean isCommerceFlashmob;

    @SerializedName("is_follow_shoot")
    public boolean isFollowShoot;

    @SerializedName("is_join_mode")
    public boolean isJoinMode;

    @SerializedName("is_past_memory")
    public boolean isPastMemory;

    @SerializedName("is_self_tone")
    public boolean isSelfTone;

    @SerializedName("is_use_music")
    public Boolean isUseMusic;

    @SerializedName("meme_flash")
    public boolean memeFlash;

    @SerializedName("nle_audio_track_uuid")
    public String nleAudioTrackUuid;

    @SerializedName("only_title")
    public int onlyTitle;

    @SerializedName("pitaya_red_packet_info")
    public PitayaRedPacketStruct pitayaRedPacketInfo;

    @SerializedName("read_text_list")
    public List<String> readTextList;

    @SerializedName("related_music_id")
    public Long relatedMusicId;

    @SerializedName("related_sticker_id")
    public Long relatedStickerId;

    @SerializedName("select_tab_name")
    public String selectTabName;

    @SerializedName("selected_friend_ids")
    public String selectedFriendIds;

    @SerializedName("selected_friends")
    public List<User> selectedFriends;

    @SerializedName("speak_id")
    public String speakId;

    @SerializedName("start_time")
    public int startTime;

    @SerializedName("text")
    public String text;

    @SerializedName("tts_challenges")
    public List<String> ttsChallenges;

    @SerializedName("type")
    public int type;

    @SerializedName("type_extra")
    public String typeExtra;

    @SerializedName("user_avatar_list")
    public List<UrlModel> userAvatarList;

    @SerializedName("user_has_joined")
    public boolean userHasJoined;

    @SerializedName("voice_effect_id")
    public String voiceEffectId;
    public static final Parcelable.Creator<FlashMobInfoStruct> CREATOR = new C445510HSg(FlashMobInfoStruct.class);
    public static final ProtoAdapter<FlashMobInfoStruct> ADAPTER = new ProtobufFlashMobInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.creatorNickName);
        parcel.writeLong(this.creatorUid);
        parcel.writeTypedList(this.userAvatarList);
        parcel.writeLong(this.count);
        parcel.writeString(this.countStr);
        parcel.writeString(this.text);
        parcel.writeString(this.selectedFriendIds);
        parcel.writeTypedList(this.selectedFriends);
        parcel.writeInt(this.forceInsertInspirationIndex);
        parcel.writeByte(this.isJoinMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFollowShoot ? (byte) 1 : (byte) 0);
        if (this.isUseMusic == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isUseMusic.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.hasReadTextAudio ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.audioTrackIndex);
        parcel.writeString(this.nleAudioTrackUuid);
        parcel.writeInt(this.audioTrackDuration);
        parcel.writeString(this.audioTrackFilePath);
        parcel.writeString(this.audioText);
        parcel.writeStringList(this.audioPathList);
        parcel.writeStringList(this.readTextList);
        parcel.writeStringList(this.ttsChallenges);
        parcel.writeString(this.voiceEffectId);
        parcel.writeString(this.selectTabName);
        parcel.writeInt(this.startTime);
        parcel.writeInt(this.fromRedPacket);
        if (this.relatedMusicId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.relatedMusicId.longValue());
        }
        if (this.relatedStickerId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.relatedStickerId.longValue());
        }
        parcel.writeInt(this.forceBindHashtag);
        parcel.writeInt(this.onlyTitle);
        parcel.writeByte(this.memeFlash ? (byte) 1 : (byte) 0);
        parcel.writeString(this.inspirationId);
        parcel.writeString(this.inspirationType);
        parcel.writeString(this.inspirationChannel);
        parcel.writeInt(this.type);
        parcel.writeString(this.creatorAwemeId);
        parcel.writeByte(this.isCommerceFlashmob ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commerceHashtagId);
        parcel.writeString(this.commerceStickerId);
        parcel.writeParcelable(this.cover, i);
        parcel.writeByte(this.userHasJoined ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPastMemory ? (byte) 1 : (byte) 0);
        parcel.writeString(this.typeExtra);
        parcel.writeString(this.speakId);
        parcel.writeByte(this.isSelfTone ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.pitayaRedPacketInfo, i);
        parcel.writeString(this.configRightButtonSchema);
    }

    public int getAudioTrackDuration() {
        return this.audioTrackDuration;
    }

    public String getAudioTrackFilePath() {
        return this.audioTrackFilePath;
    }

    public int getForceInsertInspirationIndex() {
        return this.forceInsertInspirationIndex;
    }

    public int getFromRedPacket() {
        return this.fromRedPacket;
    }

    public boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public Boolean getIsUseMusic() {
        return this.isUseMusic;
    }

    public String getSelectedFriendIds() {
        return this.selectedFriendIds;
    }

    public List<User> getSelectedFriends() {
        return this.selectedFriends;
    }

    public String getSpeakId() {
        return this.speakId;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public boolean isFollowShoot() {
        return this.isFollowShoot;
    }

    public int isForceBindHashtag() {
        return this.forceBindHashtag;
    }

    public boolean isJoinMode() {
        return this.isJoinMode;
    }

    public int isOnlyTitle() {
        return this.onlyTitle;
    }

    public boolean isFromRedPacket() {
        if (this.fromRedPacket == 1) {
            return true;
        }
        return false;
    }

    public FlashMobInfoStruct() {
        this.isUseMusic = Boolean.FALSE;
        this.hasReadTextAudio = false;
        this.audioTrackIndex = -1;
        this.nleAudioTrackUuid = "";
        this.audioTrackDuration = 0;
        this.audioTrackFilePath = null;
        this.audioText = null;
        this.audioPathList = Collections.emptyList();
        this.readTextList = Collections.emptyList();
        this.ttsChallenges = null;
        this.voiceEffectId = null;
        this.selectTabName = "";
        this.startTime = 0;
        this.fromRedPacket = 0;
        this.relatedMusicId = null;
        this.relatedStickerId = null;
        this.forceBindHashtag = 0;
        this.onlyTitle = 0;
        this.memeFlash = false;
        this.inspirationId = "";
        this.inspirationType = "";
        this.inspirationChannel = "";
    }

    public boolean isStickerNotEdit() {
        try {
            return Boolean.parseBoolean(((HashMap) C09E0.LIZ().fromJson(this.typeExtra, HashMap.class)).get("flash_edit_type").toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.fla13", "isstinot1ed", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public void setForceBindHashtag(int i) {
        this.forceBindHashtag = i;
    }

    public void setForceInsertInspirationIndex(int i) {
        this.forceInsertInspirationIndex = i;
    }

    public void setFromRedPacket(int i) {
        this.fromRedPacket = i;
    }

    public void setIsFollowShoot(boolean z) {
        this.isFollowShoot = z;
    }

    public void setIsUseMusic(Boolean bool) {
        this.isUseMusic = bool;
    }

    public void setJoinMode(boolean z) {
        this.isJoinMode = z;
    }

    public void setOnlyTitle(int i) {
        this.onlyTitle = i;
    }

    public void setSelectedFriendIds(String str) {
        this.selectedFriendIds = str;
    }

    public void setSelectedFriends(List<User> list) {
        this.selectedFriends = list;
    }

    public void setSpeakId(String str) {
        this.speakId = str;
    }

    public void setStickerEditType(boolean z) {
        if (TextUtils.isEmpty(this.typeExtra)) {
            HashMap map = new HashMap();
            map.put("flash_edit_type", Boolean.valueOf(z));
            this.typeExtra = GsonProtectorUtils.toJson(C09E0.LIZ(), map);
        } else {
            try {
                HashMap map2 = (HashMap) C09E0.LIZ().fromJson(this.typeExtra, HashMap.class);
                map2.put("flash_edit_type", Boolean.valueOf(z));
                this.typeExtra = C09E0.LIZ().toJson(map2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.aw.fla13", "sestiedty", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public FlashMobInfoStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        this.isUseMusic = Boolean.FALSE;
        this.hasReadTextAudio = false;
        this.audioTrackIndex = -1;
        this.nleAudioTrackUuid = "";
        this.audioTrackDuration = 0;
        this.audioTrackFilePath = null;
        this.audioText = null;
        this.audioPathList = Collections.emptyList();
        this.readTextList = Collections.emptyList();
        this.ttsChallenges = null;
        this.voiceEffectId = null;
        this.selectTabName = "";
        this.startTime = 0;
        this.fromRedPacket = 0;
        this.relatedMusicId = null;
        this.relatedStickerId = null;
        this.forceBindHashtag = 0;
        this.onlyTitle = 0;
        this.memeFlash = false;
        this.inspirationId = "";
        this.inspirationType = "";
        this.inspirationChannel = "";
        this.id = parcel.readString();
        this.creatorNickName = parcel.readString();
        this.creatorUid = parcel.readLong();
        this.userAvatarList = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.count = parcel.readLong();
        this.countStr = parcel.readString();
        this.text = parcel.readString();
        this.selectedFriendIds = parcel.readString();
        this.selectedFriends = parcel.createTypedArrayList(User.CREATOR);
        this.forceInsertInspirationIndex = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isJoinMode = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isFollowShoot = z2;
        if (parcel.readByte() == 0) {
            this.isUseMusic = null;
        } else {
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.isUseMusic = Boolean.valueOf(z3);
        }
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.hasReadTextAudio = z4;
        this.audioTrackIndex = parcel.readInt();
        this.nleAudioTrackUuid = parcel.readString();
        this.audioTrackDuration = parcel.readInt();
        this.audioTrackFilePath = parcel.readString();
        this.audioText = parcel.readString();
        this.audioPathList = parcel.createStringArrayList();
        this.readTextList = parcel.createStringArrayList();
        this.ttsChallenges = parcel.createStringArrayList();
        this.voiceEffectId = parcel.readString();
        this.selectTabName = parcel.readString();
        this.startTime = parcel.readInt();
        this.fromRedPacket = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.relatedMusicId = null;
        } else {
            this.relatedMusicId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.relatedStickerId = null;
        } else {
            this.relatedStickerId = Long.valueOf(parcel.readLong());
        }
        this.forceBindHashtag = parcel.readInt();
        this.onlyTitle = parcel.readInt();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.memeFlash = z5;
        this.inspirationId = parcel.readString();
        this.inspirationType = parcel.readString();
        this.inspirationChannel = parcel.readString();
        this.type = parcel.readInt();
        this.creatorAwemeId = parcel.readString();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isCommerceFlashmob = z6;
        this.commerceHashtagId = parcel.readString();
        this.commerceStickerId = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.userHasJoined = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.isPastMemory = z8;
        this.typeExtra = parcel.readString();
        this.speakId = parcel.readString();
        this.isSelfTone = parcel.readByte() != 0;
        this.pitayaRedPacketInfo = (PitayaRedPacketStruct) parcel.readParcelable(PitayaRedPacketStruct.class.getClassLoader());
        this.configRightButtonSchema = parcel.readString();
    }

    public void setTextReadModel(String str, Boolean bool, int i, String str2, int i2, String str3, String str4, List<String> list, List<String> list2, List<String> list3, String str5, String str6) {
        this.speakId = str;
        this.hasReadTextAudio = bool.booleanValue();
        this.audioTrackIndex = i;
        this.nleAudioTrackUuid = str2;
        this.audioTrackDuration = i2;
        this.audioTrackFilePath = str3;
        this.audioText = str4;
        this.audioPathList = list;
        this.readTextList = list2;
        this.ttsChallenges = list3;
        this.voiceEffectId = str5;
        this.selectTabName = str6;
    }
}
