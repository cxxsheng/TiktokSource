package com.ss.android.ugc.aweme.sticker.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.abmock.ABManager;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.ugc.aweme.AppointmentStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.GrootInteractionStickerStruct;
import com.ss.ugc.aweme.ImGroupStickerStruct;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import com.ss.ugc.aweme.MusicStickerStruct;
import com.ss.ugc.aweme.QuestionStickerStruct;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import com.ss.ugc.aweme.ScanInteractionStruct;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes28.dex */
public class InteractStickerStruct implements Serializable, Parcelable {

    @SerializedName("appointment_info")
    public AppointmentStickerStruct appointmentInfo;

    @SerializedName("attr")
    public String attr;

    @SerializedName("clip_key")
    public String clipKey;

    @SerializedName("clip_scope")
    public int clipScope;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("filePath")
    public String filePath;

    @SerializedName("flash_mob_info")
    public FlashMobInfoStruct flashMobInfo;

    @SerializedName("groot_interaction")
    public GrootInteractionStickerStruct grootInteraction;

    @SerializedName("hashtag_info")
    public HashtagStruct hashtagInfo;

    @SerializedName("im_group_info")
    public ImGroupStickerStruct imGroupInfo;

    @SerializedName("image_index")
    public Integer imageIndex;

    @SerializedName("index")
    public int index;

    @SerializedName("is_follow_entry")
    public int isFollowEntry;

    @SerializedName("live_preview_info")
    public LiveNoticeStruct liveNoticeStruct;

    @SerializedName("live_share_info")
    public LiveShareInfoStruct liveShareInfo;

    @SerializedName("text_info")
    public String mTextStruct;

    @SerializedName("mention_info")
    public MentionStruct mentionInfo;

    @SerializedName("music_info")
    public MusicStickerStruct musicInfo;

    @SerializedName("params")
    public HashMap<String, String> params;

    @SerializedName("poi_info")
    public PoiStruct poiStruct;

    @SerializedName("post_share_info")
    public VideoShareInfoStruct postShareInfo;

    @SerializedName("question_info")
    public QuestionStickerStruct questionInfo;

    @SerializedName("video_red_packet_info")
    public TCVideoRedPacketStruct redPacketExtra;

    @SerializedName("reply_to_aweme")
    public ReplyToAwemeStruct replyToAweme;

    @SerializedName("reply_to_comment")
    public ReplyToCommentStruct replyToComment;

    @SerializedName("scan_interaction")
    public ScanInteractionStruct scanInteraction;

    @SerializedName("sticker_config")
    public String stickerConfig;

    @SerializedName("tag_interaction")
    public TagInteractionStickerStruct tagInteraction;

    @SerializedName("text_interaction")
    public List<TextInteractionStickerStruct> textInteraction;

    @SerializedName("track_events")
    public String trackEvents;

    @SerializedName("track_info")
    public String trackList;
    public transient NormalTrackTimeStamp trackTimeStampCache;

    @SerializedName("type")
    public int type;

    @SerializedName("video_share_info")
    public VideoShareInfoStruct videoShareInfo;

    @SerializedName("vote_info")
    public VoteStruct voteStruct;
    public static final Parcelable.Creator<InteractStickerStruct> CREATOR = new C445510HSg(InteractStickerStruct.class);
    public static final ProtoAdapter<InteractStickerStruct> ADAPTER = new ProtobufInteractionStickerStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.index);
        parcel.writeString(this.filePath);
        parcel.writeParcelable(this.poiStruct, i);
        parcel.writeString(this.trackList);
        parcel.writeParcelable(this.voteStruct, i);
        parcel.writeString(this.mTextStruct);
        parcel.writeParcelable(this.hashtagInfo, i);
        parcel.writeParcelable(this.mentionInfo, i);
        parcel.writeParcelable(this.redPacketExtra, i);
        parcel.writeParcelable(this.liveNoticeStruct, i);
        parcel.writeTypedList(this.textInteraction);
        parcel.writeInt(this.isFollowEntry);
        parcel.writeString(this.attr);
        parcel.writeMap(this.params);
        parcel.writeString(this.trackEvents);
        parcel.writeParcelable(this.videoShareInfo, i);
        parcel.writeParcelable(this.grootInteraction, i);
        parcel.writeParcelable(this.replyToAweme, i);
        parcel.writeParcelable(this.tagInteraction, i);
        if (this.imageIndex == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.imageIndex.intValue());
        }
        parcel.writeParcelable(this.replyToComment, i);
        parcel.writeString(this.stickerConfig);
        parcel.writeParcelable(this.postShareInfo, i);
        parcel.writeParcelable(this.scanInteraction, i);
        parcel.writeParcelable(this.flashMobInfo, i);
        parcel.writeParcelable(this.liveShareInfo, i);
        parcel.writeParcelable(this.questionInfo, i);
        parcel.writeInt(this.clipScope);
        parcel.writeString(this.clipKey);
        parcel.writeParcelable(this.musicInfo, i);
        parcel.writeParcelable(this.imGroupInfo, i);
        parcel.writeParcelable(this.appointmentInfo, i);
        parcel.writeString(this.extra);
    }

    public String getAttr() {
        return this.attr;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public GrootInteractionStickerStruct getGrootInteraction() {
        return this.grootInteraction;
    }

    public HashtagStruct getHashtagInfo() {
        return this.hashtagInfo;
    }

    public int getIndex() {
        return this.index;
    }

    public int getIsFollowEntry() {
        return this.isFollowEntry;
    }

    public LiveNoticeStruct getLiveNoticeStruct() {
        return this.liveNoticeStruct;
    }

    public MentionStruct getMentionInfo() {
        return this.mentionInfo;
    }

    public HashMap<String, String> getParams() {
        return this.params;
    }

    public PoiStruct getPoiStruct() {
        return this.poiStruct;
    }

    public TCVideoRedPacketStruct getRedPacketExtra() {
        return this.redPacketExtra;
    }

    public List<TextInteractionStickerStruct> getTextInteraction() {
        return this.textInteraction;
    }

    public String getTextStruct() {
        return this.mTextStruct;
    }

    public String getTrackEvents() {
        return this.trackEvents;
    }

    public String getTrackList() {
        return this.trackList;
    }

    public NormalTrackTimeStamp getTrackTimeStampCache() {
        return this.trackTimeStampCache;
    }

    public int getType() {
        return this.type;
    }

    public VoteStruct getVoteStruct() {
        return this.voteStruct;
    }

    public int hashCode() {
        return this.index * 31;
    }

    public boolean isPoiSticker() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public InteractStickerStruct() {
        this.params = new HashMap<>();
    }

    public boolean isGlobalStickerStruct() {
        int i;
        int i2;
        if ((ABManager.getInstance().getBooleanValue(true, "bugfix_share_story_global_stickers", 31744, true) && ((i2 = this.type) == 25 || i2 == 23 || i2 == 15)) || (i = this.type) == 24 || i == 30 || i == 3 || i == 11 || i == 29 || i == 16 || i == 4 || i == 17 || i == 27) {
            return true;
        }
        return false;
    }

    public void setAttr(String str) {
        this.attr = str;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setGrootInteraction(GrootInteractionStickerStruct grootInteractionStickerStruct) {
        this.grootInteraction = grootInteractionStickerStruct;
    }

    public void setHashtagInfo(HashtagStruct hashtagStruct) {
        this.hashtagInfo = hashtagStruct;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setIsFollowEntry(int i) {
        this.isFollowEntry = i;
    }

    public void setLiveNoticeStruct(LiveNoticeStruct liveNoticeStruct) {
        this.liveNoticeStruct = liveNoticeStruct;
    }

    public void setMentionInfo(MentionStruct mentionStruct) {
        this.mentionInfo = mentionStruct;
    }

    public void setParams(HashMap<String, String> map) {
        this.params = map;
    }

    public void setPoiStruct(PoiStruct poiStruct) {
        this.poiStruct = poiStruct;
    }

    public void setRedPacketExtra(TCVideoRedPacketStruct tCVideoRedPacketStruct) {
        this.redPacketExtra = tCVideoRedPacketStruct;
    }

    public void setTextInteraction(List<TextInteractionStickerStruct> list) {
        this.textInteraction = list;
    }

    public void setTextStruct(String str) {
        this.mTextStruct = str;
    }

    public void setTrackEvents(String str) {
        this.trackEvents = str;
    }

    public void setTrackTimeStampCache(NormalTrackTimeStamp normalTrackTimeStamp) {
        this.trackTimeStampCache = normalTrackTimeStamp;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVoteStruct(VoteStruct voteStruct) {
        this.voteStruct = voteStruct;
    }

    public void setTrackList(String str) {
        this.trackList = str;
        this.trackTimeStampCache = null;
    }

    public InteractStickerStruct(Parcel parcel) {
        Integer numValueOf;
        this.params = new HashMap<>();
        this.type = parcel.readInt();
        this.index = parcel.readInt();
        this.filePath = parcel.readString();
        this.poiStruct = (PoiStruct) parcel.readParcelable(PoiStruct.class.getClassLoader());
        this.trackList = parcel.readString();
        this.voteStruct = (VoteStruct) parcel.readParcelable(VoteStruct.class.getClassLoader());
        this.mTextStruct = parcel.readString();
        this.hashtagInfo = (HashtagStruct) parcel.readParcelable(HashtagStruct.class.getClassLoader());
        this.mentionInfo = (MentionStruct) parcel.readParcelable(MentionStruct.class.getClassLoader());
        this.redPacketExtra = (TCVideoRedPacketStruct) parcel.readParcelable(TCVideoRedPacketStruct.class.getClassLoader());
        this.liveNoticeStruct = (LiveNoticeStruct) parcel.readParcelable(LiveNoticeStruct.class.getClassLoader());
        this.textInteraction = parcel.createTypedArrayList(TextInteractionStickerStruct.CREATOR);
        this.isFollowEntry = parcel.readInt();
        this.attr = parcel.readString();
        this.params = parcel.readHashMap(InteractStickerStruct.class.getClassLoader());
        this.trackEvents = parcel.readString();
        this.videoShareInfo = (VideoShareInfoStruct) parcel.readParcelable(VideoShareInfoStruct.class.getClassLoader());
        this.grootInteraction = (GrootInteractionStickerStruct) parcel.readParcelable(GrootInteractionStickerStruct.class.getClassLoader());
        this.replyToAweme = (ReplyToAwemeStruct) parcel.readParcelable(ReplyToAwemeStruct.class.getClassLoader());
        this.tagInteraction = (TagInteractionStickerStruct) parcel.readParcelable(TagInteractionStickerStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.imageIndex = numValueOf;
        this.replyToComment = (ReplyToCommentStruct) parcel.readParcelable(ReplyToCommentStruct.class.getClassLoader());
        this.stickerConfig = parcel.readString();
        this.postShareInfo = (VideoShareInfoStruct) parcel.readParcelable(VideoShareInfoStruct.class.getClassLoader());
        this.scanInteraction = (ScanInteractionStruct) parcel.readParcelable(ScanInteractionStruct.class.getClassLoader());
        this.flashMobInfo = (FlashMobInfoStruct) parcel.readParcelable(FlashMobInfoStruct.class.getClassLoader());
        this.liveShareInfo = (LiveShareInfoStruct) parcel.readParcelable(LiveShareInfoStruct.class.getClassLoader());
        this.questionInfo = (QuestionStickerStruct) parcel.readParcelable(QuestionStickerStruct.class.getClassLoader());
        this.clipScope = parcel.readInt();
        this.clipKey = parcel.readString();
        this.musicInfo = (MusicStickerStruct) parcel.readParcelable(MusicStickerStruct.class.getClassLoader());
        this.imGroupInfo = (ImGroupStickerStruct) parcel.readParcelable(ImGroupStickerStruct.class.getClassLoader());
        this.appointmentInfo = (AppointmentStickerStruct) parcel.readParcelable(AppointmentStickerStruct.class.getClassLoader());
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
        if (this.type != interactStickerStruct.type || this.index != interactStickerStruct.index) {
            return false;
        }
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null) {
            if (!poiStruct.equals(interactStickerStruct.poiStruct)) {
                return false;
            }
        } else if (interactStickerStruct.poiStruct != null) {
            return false;
        }
        String str = this.trackList;
        if (str != null) {
            if (!str.equals(interactStickerStruct.trackList)) {
                return false;
            }
        } else if (interactStickerStruct.trackList != null) {
            return false;
        }
        VoteStruct voteStruct = this.voteStruct;
        if (voteStruct != null) {
            if (!voteStruct.equals(interactStickerStruct.voteStruct)) {
                return false;
            }
        } else if (interactStickerStruct.voteStruct != null) {
            return false;
        }
        String str2 = this.mTextStruct;
        if (str2 != null) {
            if (!str2.equals(interactStickerStruct.mTextStruct)) {
                return false;
            }
        } else if (interactStickerStruct.mTextStruct != null) {
            return false;
        }
        HashtagStruct hashtagStruct = this.hashtagInfo;
        if (hashtagStruct != null) {
            if (!hashtagStruct.equals(interactStickerStruct.hashtagInfo)) {
                return false;
            }
        } else if (interactStickerStruct.hashtagInfo != null) {
            return false;
        }
        MentionStruct mentionStruct = this.mentionInfo;
        if (mentionStruct != null) {
            if (!mentionStruct.equals(interactStickerStruct.mentionInfo)) {
                return false;
            }
        } else if (interactStickerStruct.mentionInfo != null) {
            return false;
        }
        GrootInteractionStickerStruct grootInteractionStickerStruct = this.grootInteraction;
        if (grootInteractionStickerStruct != null) {
            if (!grootInteractionStickerStruct.equals(interactStickerStruct.grootInteraction)) {
                return false;
            }
        } else if (interactStickerStruct.grootInteraction != null) {
            return false;
        }
        LiveNoticeStruct liveNoticeStruct = this.liveNoticeStruct;
        if (liveNoticeStruct != null) {
            if (!liveNoticeStruct.equals(interactStickerStruct.liveNoticeStruct)) {
                return false;
            }
        } else if (interactStickerStruct.liveNoticeStruct != null) {
            return false;
        }
        AppointmentStickerStruct appointmentStickerStruct = this.appointmentInfo;
        if (appointmentStickerStruct != null) {
            if (!appointmentStickerStruct.equals(interactStickerStruct.appointmentInfo)) {
                return false;
            }
        } else if (interactStickerStruct.appointmentInfo != null) {
            return false;
        }
        List<TextInteractionStickerStruct> list = this.textInteraction;
        if (list != null) {
            if (!list.equals(interactStickerStruct.textInteraction)) {
                return false;
            }
        } else if (interactStickerStruct.textInteraction != null) {
            return false;
        }
        ScanInteractionStruct scanInteractionStruct = this.scanInteraction;
        if (scanInteractionStruct != null) {
            if (!scanInteractionStruct.equals(interactStickerStruct.scanInteraction)) {
                return false;
            }
        } else if (interactStickerStruct.scanInteraction != null) {
            return false;
        }
        MusicStickerStruct musicStickerStruct = this.musicInfo;
        if (musicStickerStruct != null) {
            if (!musicStickerStruct.equals(interactStickerStruct.musicInfo)) {
                return false;
            }
        } else if (interactStickerStruct.musicInfo != null) {
            return false;
        }
        String str3 = this.attr;
        String str4 = interactStickerStruct.attr;
        if (str3 != null) {
            return str3.equals(str4);
        }
        if (str4 == null) {
            return true;
        }
        return false;
    }
}
