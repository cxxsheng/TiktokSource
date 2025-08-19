package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.discover.model.CategoryCoverStruct;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.hotsearch.model.BillboardWeeklyInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.model.ChallengeGuide;
import com.ss.ugc.aweme.ChorusStructV3;
import com.ss.ugc.aweme.MusicAnchorStruct;
import com.ss.ugc.aweme.MusicImageBeatsStruct;
import com.ss.ugc.aweme.SongStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class Music implements Serializable, Parcelable {

    @SerializedName("album")
    public String album;

    @SerializedName("artist_user_infos")
    public List<User> artistUserInfos;

    @SerializedName("audio_track")
    public UrlModel audioTrack;

    @SerializedName("audition_duration")
    public int auditionDuration;

    @SerializedName("author")
    public String authorName;

    @SerializedName("author_position")
    public List<Position> authorPosition;

    @SerializedName("author_status")
    public int authorStatus;

    @SerializedName("avatar_large")
    public UrlModel avatarLarge;

    @SerializedName("avatar_medium")
    public UrlModel avatarMedium;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("billboard_rank")
    public int billboardRank;

    @SerializedName("music_billboard_type")
    public int billboardType;

    @SerializedName("binded_challenge_id")
    public long bindChallengeId;

    @SerializedName("bit_rate")
    public List<BitRate> bitRate;

    @SerializedName("bodydance_challenge")
    public Challenge bodyDanceChallenge;

    @SerializedName("bodydance_url")
    public UrlModel bodyDanceUrl;

    @SerializedName("bodydance_challenge_id")
    public UrlModel bodydanceChallengeId;

    @SerializedName("can_background_play")
    public boolean canBackgroundPlay;

    @SerializedName("category_cover_info")
    public CategoryCoverStruct categoryCover;

    @SerializedName("cdn_url_expired")
    public long cdnUrlExpired;

    @SerializedName("challenge")
    public Challenge challenge;

    @SerializedName("challenge_guide")
    public ChallengeGuide challengeGuide;

    @SerializedName("challenge_name")
    public String challengeName;

    @SerializedName("climax")
    public ClimaxClip climaxClip;

    @SerializedName("clip_id")
    public long clipId;

    @SerializedName("clip_material_id")
    public long clipMaterialId;

    @SerializedName("cluster_id")
    public long clusterId;

    @SerializedName("collect_stat")
    public int collectStatus;

    @SerializedName("cover_hd")
    public UrlModel converHd;

    @SerializedName("cover_large")
    public UrlModel coverLarge;

    @SerializedName("cover_medium")
    public UrlModel coverMedium;

    @SerializedName("cover_thumb")
    public UrlModel coverThumb;

    @SerializedName("diversion_code")
    public int diversionCode;

    @SerializedName("dmv_auto_show")
    public boolean dmvAutoShow;

    @SerializedName("dsp_status")
    public Long dspStatus;

    @SerializedName("duration")
    public int duration;

    @SerializedName("effects_data")
    public UrlModel effectsData;

    @SerializedName("end_time")
    public int endTime;

    @SerializedName("external_song_subtitle")
    public String exclusiveSubTitle;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("id")
    public long id;

    @SerializedName("is_author_artist")
    public boolean isArtistMusic;

    @SerializedName("author_deleted")
    public boolean isAuthorDeleted;

    @SerializedName("is_commerce_music")
    public boolean isCommercialMusic;

    @SerializedName("is_del_video")
    public Boolean isDelVideo;

    @SerializedName("is_exempt_for_reply")
    public boolean isExemptForReply;
    public boolean isForceUseDownloader;

    @SerializedName("is_matched_metadata")
    public boolean isMatchMetadata;

    @SerializedName("is_only_owner_use")
    public Boolean isOnlyOwnerUse;

    @SerializedName("is_original")
    public boolean isOriginMusic;

    @SerializedName("is_original_sound")
    public boolean isOriginalSound;

    @SerializedName("is_pgc")
    public boolean isPgc;

    @SerializedName("is_restricted")
    public Boolean isRestricted;

    @SerializedName("vcd_not_auth")
    public boolean isVcdNotAuth;

    @SerializedName("is_video_not_recommend")
    public Boolean isVideoNotRecommend;

    @SerializedName("is_video_self_see")
    public Boolean isVideoSelfSee;

    @SerializedName("karaoke")
    public KtvMusic ktvMusic;

    @SerializedName("relevant_linkmic_webcast")
    public LiveKtvInfo liveKtvInfo;

    @SerializedName("local_music_id")
    public int localMusicId;

    @SerializedName("lyric_type")
    public int lrcType;

    @SerializedName("lyric_url")
    public String lrcUrl;

    @SerializedName("luna_color")
    public Map<String, String> lunaColor;

    @SerializedName("luna_song")
    public LunaSong lunaSong;

    @SerializedName("luna_info")
    public LunaUserInfo lunaUserInfo;

    @SerializedName("lyric_short")
    public String lyricShort;

    @SerializedName("lyric_short_position")
    public List<Position> lyricShortPosition;

    @SerializedName("external_song_info")
    public List<ExternalMusicInfo> mExternalMusicInfos;

    @SerializedName("artists")
    public List<MusicOwnerInfo> mMusicOwnerInfos;

    @SerializedName("owner_ban_show_info")
    public String mOwnerBanShowInfo;

    @SerializedName("mask_cover")
    public int maskCover;

    @SerializedName("matched_pgc_sound")
    public MatchedPGCSoundInfo matchedPGCSoundInfo;

    @SerializedName("matched_song")
    public MatchedSongStruct matchedSongStruct;

    @SerializedName("matched_sound_id")
    public String matchedSoundId;

    @SerializedName("material_source")
    public int materialSource;

    @SerializedName("material_use_count")
    public long materialUseCount;

    @SerializedName(MetaBox.TYPE)
    public String meta;

    @SerializedName("id_str")
    public String mid;

    @SerializedName("music_anchor")
    public MusicAnchorStruct musicAnchor;

    @SerializedName("music_chart_ranks")
    public List<MusicChartRankInfo> musicChartRanks;

    @SerializedName("music_decorate_tag")
    public MusicDecorateTagStruct musicDecorateTag;

    @SerializedName("music_diversion")
    public MusicDiversion musicDiversion;

    @SerializedName("music_image_beats")
    public MusicImageBeatsStruct musicImageBeats;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String musicName;

    @SerializedName("status")
    public int musicStatus;

    @SerializedName("tag_list")
    public List<MusicTag> musicTags;

    @SerializedName("music_title")
    public String musicTitle;

    @SerializedName("musician_user_infos")
    public List<User> musicianUserInfos;

    @SerializedName("mute_share")
    public boolean muteShare;

    @SerializedName("is_audio_url_with_cookie")
    public boolean needSetCookie;

    @SerializedName("offline_desc")
    public String offlineDesc;

    @SerializedName("original_musician_display_name")
    public String originalMusicianDisplayName;

    @SerializedName("owner_follow_status")
    public int ownerFollowStatus;

    @SerializedName("owner_handle")
    public String ownerHandle;

    @SerializedName("owner_id")
    public String ownerId;

    @SerializedName("owner_nickname")
    public String ownerNickName;

    @SerializedName("owner_thumb")
    public UrlModel ownerThumb;

    @SerializedName("pass_through")
    public String passThrough;
    public String path;

    @SerializedName("pgc_music_type")
    public int pgcMusicType;

    @SerializedName("play_url")
    public UrlModel playUrl;

    @SerializedName("position")
    public List<Position> positions;

    @SerializedName("prevent_download")
    public boolean preventDownload;

    @SerializedName("prevent_item_download_status")
    public Integer preventItemDownloadStatus;

    @SerializedName("preview_end_time")
    public Double previewEndTime;

    @SerializedName("preview_info")
    public MusicPreviewInfoStruct previewInfo;

    @SerializedName("preview_start_time")
    public double previewStartTime;

    @SerializedName("promote_music_tag")
    public PromotedMusicTagStruct promotedMusicTag;

    @SerializedName("recall_source")
    public String recallSource;

    @SerializedName("redirect")
    public boolean redirect;

    @SerializedName("related_musics")
    public List<Music> relatedMusics;
    public String requestId;

    @SerializedName("schema_url")
    public String schema;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("shoot_duration")
    public int shootDuration;

    @SerializedName("show_origin_clip")
    public boolean showOriginClip;

    @SerializedName("song")
    public SongStruct song;

    @SerializedName("source_platform")
    public int source;

    @SerializedName("start_time")
    public int startTime;

    @SerializedName("strong_beat_url")
    public UrlModel strongBeatUrl;

    @SerializedName("trend_music_start_time")
    public int trendMusicStartTime;

    @SerializedName("unshelve_countries")
    public List<String> unshelveCountries;

    @SerializedName("use_count_desc")
    public String useCountDesc;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("video_duration")
    public int videoDuration;

    @SerializedName("music_billboard_weekly_info")
    public BillboardWeeklyInfo weeklyBillInfo;
    public static final Parcelable.Creator<Music> CREATOR = new C445510HSg(Music.class);
    public static final ProtoAdapter<Music> ADAPTER = new ProtobufMusicStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.mid);
        parcel.writeString(this.album);
        parcel.writeString(this.musicName);
        parcel.writeParcelable(this.converHd, i);
        parcel.writeParcelable(this.coverLarge, i);
        parcel.writeParcelable(this.coverMedium, i);
        parcel.writeParcelable(this.coverThumb, i);
        parcel.writeParcelable(this.playUrl, i);
        parcel.writeString(this.authorName);
        parcel.writeString(this.schema);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeInt(this.source);
        parcel.writeInt(this.startTime);
        parcel.writeInt(this.endTime);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.auditionDuration);
        parcel.writeInt(this.shootDuration);
        parcel.writeInt(this.videoDuration);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeParcelable(this.effectsData, i);
        parcel.writeInt(this.collectStatus);
        parcel.writeInt(this.userCount);
        parcel.writeInt(this.musicStatus);
        parcel.writeLong(this.clusterId);
        parcel.writeByte(this.isCommercialMusic ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOriginalSound ? (byte) 1 : (byte) 0);
        parcel.writeString(this.offlineDesc);
        parcel.writeByte(this.dmvAutoShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPgc ? (byte) 1 : (byte) 0);
        parcel.writeString(this.path);
        parcel.writeTypedList(this.musicTags);
        parcel.writeString(this.ownerId);
        parcel.writeInt(this.ownerFollowStatus);
        parcel.writeString(this.secUid);
        parcel.writeString(this.ownerNickName);
        parcel.writeString(this.challengeName);
        parcel.writeByte(this.redirect ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.relatedMusics);
        parcel.writeParcelable(this.audioTrack, i);
        parcel.writeParcelable(this.bodyDanceUrl, i);
        parcel.writeParcelable(this.bodyDanceChallenge, i);
        parcel.writeByte(this.isOriginMusic ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isArtistMusic ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.positions);
        parcel.writeString(this.ownerHandle);
        parcel.writeParcelable(this.challenge, i);
        parcel.writeByte(this.isAuthorDeleted ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isVcdNotAuth ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.billboardRank);
        parcel.writeInt(this.billboardType);
        parcel.writeParcelable(this.weeklyBillInfo, i);
        parcel.writeByte(this.preventDownload ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.categoryCover, i);
        parcel.writeParcelable(this.previewInfo, i);
        if (this.dspStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.dspStatus.longValue());
        }
        parcel.writeTypedList(this.bitRate);
        parcel.writeLong(this.cdnUrlExpired);
        parcel.writeParcelable(this.lunaUserInfo, i);
        parcel.writeParcelable(this.lunaSong, i);
        parcel.writeParcelable(this.ownerThumb, i);
        parcel.writeString(this.meta);
        parcel.writeParcelable(this.strongBeatUrl, i);
        parcel.writeString(this.requestId);
        parcel.writeTypedList(this.mExternalMusicInfos);
        parcel.writeString(this.lrcUrl);
        parcel.writeDouble(this.previewStartTime);
        parcel.writeInt(this.lrcType);
        parcel.writeString(this.mOwnerBanShowInfo);
        parcel.writeTypedList(this.mMusicOwnerInfos);
        parcel.writeString(this.lyricShort);
        parcel.writeTypedList(this.lyricShortPosition);
        parcel.writeByte(this.muteShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMatchMetadata ? (byte) 1 : (byte) 0);
        parcel.writeString(this.matchedSoundId);
        parcel.writeParcelable(this.challengeGuide, i);
        parcel.writeLong(this.bindChallengeId);
        parcel.writeParcelable(this.matchedPGCSoundInfo, i);
        parcel.writeByte(this.needSetCookie ? (byte) 1 : (byte) 0);
        parcel.writeString(this.exclusiveSubTitle);
        parcel.writeParcelable(this.matchedSongStruct, i);
        parcel.writeParcelable(this.climaxClip, i);
        parcel.writeTypedList(this.musicChartRanks);
        parcel.writeByte(this.canBackgroundPlay ? (byte) 1 : (byte) 0);
        parcel.writeString(this.originalMusicianDisplayName);
        parcel.writeInt(this.authorStatus);
        parcel.writeByte(this.isForceUseDownloader ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.ktvMusic, i);
        parcel.writeParcelable(this.liveKtvInfo, i);
        parcel.writeInt(this.localMusicId);
        parcel.writeString(this.useCountDesc);
        parcel.writeParcelable(this.bodydanceChallengeId, i);
        if (this.isRestricted == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isRestricted.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isDelVideo == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isDelVideo.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isVideoSelfSee == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isVideoSelfSee.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeTypedList(this.authorPosition);
        if (this.isOnlyOwnerUse == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isOnlyOwnerUse.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isVideoNotRecommend == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isVideoNotRecommend.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeStringList(this.unshelveCountries);
        if (this.preventItemDownloadStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.preventItemDownloadStatus.intValue());
        }
        parcel.writeParcelable(this.avatarMedium, i);
        parcel.writeParcelable(this.avatarLarge, i);
        if (this.previewEndTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.previewEndTime.doubleValue());
        }
        parcel.writeParcelable(this.musicAnchor, i);
        parcel.writeParcelable(this.song, i);
        parcel.writeTypedList(this.artistUserInfos);
        parcel.writeString(this.musicTitle);
        parcel.writeTypedList(this.musicianUserInfos);
        parcel.writeParcelable(this.musicImageBeats, i);
        parcel.writeInt(this.diversionCode);
        parcel.writeByte(this.isExemptForReply ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.musicDiversion, i);
        parcel.writeMap(this.lunaColor);
        parcel.writeParcelable(this.musicDecorateTag, i);
        parcel.writeInt(this.pgcMusicType);
        parcel.writeInt(this.maskCover);
        parcel.writeParcelable(this.promotedMusicTag, i);
        parcel.writeInt(this.materialSource);
        parcel.writeInt(this.trendMusicStartTime);
        parcel.writeString(this.recallSource);
        parcel.writeString(this.passThrough);
        parcel.writeLong(this.clipMaterialId);
        parcel.writeLong(this.clipId);
        parcel.writeLong(this.materialUseCount);
        parcel.writeByte(this.showOriginClip ? (byte) 1 : (byte) 0);
    }

    public float getPreviewStartTime() {
        return (float) this.previewStartTime;
    }

    public String getAlbum() {
        return this.album;
    }

    public UrlModel getAudioTrack() {
        return this.audioTrack;
    }

    public int getAuditionDuration() {
        return this.auditionDuration;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public int getAuthorStatus() {
        return this.authorStatus;
    }

    public UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public int getBillboardRank() {
        return this.billboardRank;
    }

    public int getBillboardType() {
        return this.billboardType;
    }

    public List<BitRate> getBitRate() {
        return this.bitRate;
    }

    public Challenge getBodyDanceChallenge() {
        return this.bodyDanceChallenge;
    }

    public UrlModel getBodyDanceUrl() {
        return this.bodyDanceUrl;
    }

    public CategoryCoverStruct getCategoryCover() {
        return this.categoryCover;
    }

    public long getCdnUrlExpired() {
        return this.cdnUrlExpired;
    }

    public Challenge getChallenge() {
        return this.challenge;
    }

    public ChallengeGuide getChallengeGuide() {
        return this.challengeGuide;
    }

    public String getChallengeName() {
        return this.challengeName;
    }

    public ClimaxClip getClimaxClip() {
        return this.climaxClip;
    }

    public long getClusterId() {
        return this.clusterId;
    }

    public int getCollectStatus() {
        return this.collectStatus;
    }

    public UrlModel getConverHd() {
        return this.converHd;
    }

    public UrlModel getCoverLarge() {
        return this.coverLarge;
    }

    public UrlModel getCoverMedium() {
        return this.coverMedium;
    }

    public UrlModel getCoverThumb() {
        return this.coverThumb;
    }

    public boolean getDmvAutoShow() {
        return this.dmvAutoShow;
    }

    public Long getDspStatus() {
        return this.dspStatus;
    }

    public int getDuration() {
        return this.duration;
    }

    public UrlModel getEffectsData() {
        return this.effectsData;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public String getExclusiveSubTitle() {
        return this.exclusiveSubTitle;
    }

    public List<ExternalMusicInfo> getExternalMusicInfos() {
        return this.mExternalMusicInfos;
    }

    public String getExtra() {
        return this.extra;
    }

    public long getId() {
        return this.id;
    }

    public KtvMusic getKtvMusic() {
        return this.ktvMusic;
    }

    public LiveKtvInfo getLiveKtvInfo() {
        return this.liveKtvInfo;
    }

    public int getLocalMusicId() {
        return this.localMusicId;
    }

    public int getLrcType() {
        return this.lrcType;
    }

    public String getLrcUrl() {
        return this.lrcUrl;
    }

    public LunaSong getLunaSong() {
        return this.lunaSong;
    }

    public LunaUserInfo getLunaUserInfo() {
        return this.lunaUserInfo;
    }

    public String getLyricShort() {
        return this.lyricShort;
    }

    public List<Position> getLyricShortPosition() {
        return this.lyricShortPosition;
    }

    public MatchedPGCSoundInfo getMatchedPGCSoundInfo() {
        return this.matchedPGCSoundInfo;
    }

    public String getMatchedSoundId() {
        return this.matchedSoundId;
    }

    public String getMid() {
        return this.mid;
    }

    public List<MusicChartRankInfo> getMusicChartRanks() {
        return this.musicChartRanks;
    }

    public String getMusicName() {
        return this.musicName;
    }

    public List<MusicOwnerInfo> getMusicOwnerInfos() {
        return this.mMusicOwnerInfos;
    }

    public int getMusicStatus() {
        return this.musicStatus;
    }

    public List<MusicTag> getMusicTags() {
        return this.musicTags;
    }

    public String getOfflineDesc() {
        return this.offlineDesc;
    }

    public String getOriginalMusicianDisplayName() {
        return this.originalMusicianDisplayName;
    }

    public String getOwnerBanShowInfo() {
        return this.mOwnerBanShowInfo;
    }

    public int getOwnerFollowStatus() {
        return this.ownerFollowStatus;
    }

    public String getOwnerHandle() {
        return this.ownerHandle;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerNickName() {
        return this.ownerNickName;
    }

    public UrlModel getOwnerThumb() {
        return this.ownerThumb;
    }

    public String getPath() {
        return this.path;
    }

    public UrlModel getPlayUrl() {
        return this.playUrl;
    }

    public List<Position> getPositions() {
        return this.positions;
    }

    public MusicPreviewInfoStruct getPreviewInfo() {
        return this.previewInfo;
    }

    public List<Music> getRelatedMusics() {
        return this.relatedMusics;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public int getShootDuration() {
        return this.shootDuration;
    }

    public int getSource() {
        return this.source;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public UrlModel getStrongBeatUrl() {
        return this.strongBeatUrl;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public BillboardWeeklyInfo getWeeklyBillInfo() {
        return this.weeklyBillInfo;
    }

    public boolean isArtistMusic() {
        return this.isArtistMusic;
    }

    public boolean isAuthorDeleted() {
        return this.isAuthorDeleted;
    }

    public boolean isCanBackgroundPlay() {
        return this.canBackgroundPlay;
    }

    public boolean isCommercialMusic() {
        return this.isCommercialMusic;
    }

    public boolean isForceUseDownloader() {
        return this.isForceUseDownloader;
    }

    public boolean isMatchMetadata() {
        return this.isMatchMetadata;
    }

    public boolean isMuteShare() {
        return this.muteShare;
    }

    public boolean isNeedSetCookie() {
        return this.needSetCookie;
    }

    public boolean isOriginMusic() {
        return this.isOriginMusic;
    }

    public boolean isOriginalSound() {
        return this.isOriginalSound;
    }

    public boolean isPgc() {
        return this.isPgc;
    }

    public boolean isPreventDownload() {
        return this.preventDownload;
    }

    public boolean isRedirect() {
        return this.redirect;
    }

    public boolean isVcdNotAuth() {
        return this.isVcdNotAuth;
    }

    public int getPresenterDuration() {
        int i = this.shootDuration;
        if (i > 0) {
            return i;
        }
        return this.duration;
    }

    public boolean isCollected() {
        if (this.collectStatus == 1) {
            return true;
        }
        return false;
    }

    public MusicModel convertToMusicModel() {
        MusicModel musicModel = new MusicModel();
        convertToMusicModel(musicModel);
        return musicModel;
    }

    public String getBindChallengeId() {
        long j = this.bindChallengeId;
        if (j == 0) {
            return "";
        }
        return String.valueOf(j);
    }

    public MatchedSongStruct getMatchedSongStructValid() {
        MatchedSongStruct matchedSongStruct = this.matchedSongStruct;
        if (matchedSongStruct != null && matchedSongStruct.isValid()) {
            return this.matchedSongStruct;
        }
        return null;
    }

    public int getRealAuditionDuration() {
        int i = this.auditionDuration;
        if (i > 0) {
            return i;
        }
        return getPresenterDuration();
    }

    public String getSongId() {
        SongStruct songStruct = this.song;
        if (songStruct == null) {
            return null;
        }
        return songStruct.idStr;
    }

    public Music() {
        this.relatedMusics = new ArrayList();
        this.canBackgroundPlay = true;
        this.isForceUseDownloader = false;
    }

    public int hashCode() {
        if (getMid() != null) {
            return getMid().hashCode();
        }
        return this.localMusicId;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setArtistMusic(boolean z) {
        this.isArtistMusic = z;
    }

    public void setAuthorDeleted(boolean z) {
        this.isAuthorDeleted = z;
    }

    public void setAuthorName(String str) {
        this.authorName = str;
    }

    public void setAuthorStatus(int i) {
        this.authorStatus = i;
    }

    public void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public void setBillboardRank(int i) {
        this.billboardRank = i;
    }

    public void setBillboardType(int i) {
        this.billboardType = i;
    }

    public void setBitRate(List<BitRate> list) {
        this.bitRate = list;
    }

    public void setBodyDanceChallenge(Challenge challenge) {
        this.bodyDanceChallenge = challenge;
    }

    public void setBodyDanceUrl(UrlModel urlModel) {
        this.bodyDanceUrl = urlModel;
    }

    public void setCanBackgroundPlay(boolean z) {
        this.canBackgroundPlay = z;
    }

    public void setCdnUrlExpired(long j) {
        this.cdnUrlExpired = j;
    }

    public void setChallenge(Challenge challenge) {
        this.challenge = challenge;
    }

    public void setChallengeGuide(ChallengeGuide challengeGuide) {
        this.challengeGuide = challengeGuide;
    }

    public void setChallengeName(String str) {
        this.challengeName = str;
    }

    public void setClimaxClip(ClimaxClip climaxClip) {
        this.climaxClip = climaxClip;
    }

    public void setClusterId(long j) {
        this.clusterId = j;
    }

    public void setCollectStatus(int i) {
        this.collectStatus = i;
    }

    public void setCommercialMusic(boolean z) {
        this.isCommercialMusic = z;
    }

    public void setConverHd(UrlModel urlModel) {
        this.converHd = urlModel;
    }

    public void setCoverLarge(UrlModel urlModel) {
        this.coverLarge = urlModel;
    }

    public void setCoverMedium(UrlModel urlModel) {
        this.coverMedium = urlModel;
    }

    public void setCoverThumb(UrlModel urlModel) {
        this.coverThumb = urlModel;
    }

    public void setDmvAutoShow(boolean z) {
        this.dmvAutoShow = z;
    }

    public void setDspStatus(Long l) {
        this.dspStatus = l;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public Music setEffectsData(UrlModel urlModel) {
        this.effectsData = urlModel;
        return this;
    }

    public void setEndTime(int i) {
        this.endTime = i;
    }

    public void setExclusiveSubTitle(String str) {
        this.exclusiveSubTitle = str;
    }

    public void setExternalMusicInfos(List<ExternalMusicInfo> list) {
        this.mExternalMusicInfos = list;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIsForceUseDownloader(boolean z) {
        this.isForceUseDownloader = z;
    }

    public void setKtvMusic(KtvMusic ktvMusic) {
        this.ktvMusic = ktvMusic;
    }

    public void setLiveKtvInfo(LiveKtvInfo liveKtvInfo) {
        this.liveKtvInfo = liveKtvInfo;
    }

    public void setLocalMusicId(int i) {
        this.localMusicId = i;
    }

    public void setLrcType(int i) {
        this.lrcType = i;
    }

    public void setLrcUrl(String str) {
        this.lrcUrl = str;
    }

    public void setLunaSong(LunaSong lunaSong) {
        this.lunaSong = lunaSong;
    }

    public void setLunaUserInfo(LunaUserInfo lunaUserInfo) {
        this.lunaUserInfo = lunaUserInfo;
    }

    public void setLyricShort(String str) {
        this.lyricShort = str;
    }

    public void setLyricShortPosition(List<Position> list) {
        this.lyricShortPosition = list;
    }

    public void setMatchMetadata(boolean z) {
        this.isMatchMetadata = z;
    }

    public void setMatchedPGCSoundInfo(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        this.matchedPGCSoundInfo = matchedPGCSoundInfo;
    }

    public void setMatchedSongStruct(MatchedSongStruct matchedSongStruct) {
        this.matchedSongStruct = matchedSongStruct;
    }

    public void setMatchedSoundId(String str) {
        this.matchedSoundId = str;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setMusicChartRanks(List<MusicChartRankInfo> list) {
        this.musicChartRanks = list;
    }

    public void setMusicName(String str) {
        this.musicName = str;
    }

    public void setMusicOwnerInfos(List<MusicOwnerInfo> list) {
        this.mMusicOwnerInfos = list;
    }

    public void setMusicStatus(int i) {
        this.musicStatus = i;
    }

    public void setMusicTags(List<MusicTag> list) {
        this.musicTags = list;
    }

    public void setMuteShare(boolean z) {
        this.muteShare = z;
    }

    public void setNeedSetCookie(boolean z) {
        this.needSetCookie = z;
    }

    public void setOfflineDesc(String str) {
        this.offlineDesc = str;
    }

    public void setOriginMusic(boolean z) {
        this.isOriginMusic = z;
    }

    public void setOriginalMusicianDisplayName(String str) {
        this.originalMusicianDisplayName = str;
    }

    public void setOriginalSound(boolean z) {
        this.isOriginalSound = z;
    }

    public void setOwnerFollowStatus(int i) {
        this.ownerFollowStatus = i;
    }

    public void setOwnerHandle(String str) {
        this.ownerHandle = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setOwnerNickName(String str) {
        this.ownerNickName = str;
    }

    public void setOwnerThumb(UrlModel urlModel) {
        this.ownerThumb = urlModel;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPgc(boolean z) {
        this.isPgc = z;
    }

    public void setPlayUrl(UrlModel urlModel) {
        this.playUrl = urlModel;
    }

    public void setPreventDownload(boolean z) {
        this.preventDownload = z;
    }

    public void setPreviewInfo(MusicPreviewInfoStruct musicPreviewInfoStruct) {
        this.previewInfo = musicPreviewInfoStruct;
    }

    public void setPreviewStartTime(double d) {
        this.previewStartTime = d;
    }

    public void setRedirect(boolean z) {
        this.redirect = z;
    }

    public void setRelatedMusics(List<Music> list) {
        this.relatedMusics = list;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setStartTime(int i) {
        this.startTime = i;
    }

    public void setStrongBeatUrl(UrlModel urlModel) {
        this.strongBeatUrl = urlModel;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public void setVcdNotAuth(boolean z) {
        this.isVcdNotAuth = z;
    }

    public void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public void setWeeklyBillInfo(BillboardWeeklyInfo billboardWeeklyInfo) {
        this.weeklyBillInfo = billboardWeeklyInfo;
    }

    public void setAuditionDuration(Integer num) {
        this.auditionDuration = num.intValue();
    }

    public void setShootDuration(Integer num) {
        this.shootDuration = num.intValue();
    }

    public void setBindChallengeId(String str) {
        try {
            this.bindChallengeId = Long.getLong(str).longValue();
        } catch (IllegalArgumentException | NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.mo.Music", "setBindChallengeId", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            this.bindChallengeId = 0L;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Music)) {
            return false;
        }
        Music music = (Music) obj;
        if (music.getMid() != null && this.mid != null) {
            return TextUtils.equals(music.getMid(), getMid());
        }
        if (this.localMusicId != music.localMusicId) {
            return false;
        }
        return true;
    }

    public MusicModel convertToMusicModel(MusicModel musicModel) {
        MusicModel.MusicType musicType;
        String string;
        List<ChorusStructV3> list;
        String str = ProfileManager.VERSION;
        musicModel.setMusic(this);
        if (getCoverMedium() != null && getCoverMedium().getUrlList() != null && getCoverMedium().getUrlList().size() > 0) {
            musicModel.setPicPremium(getCoverMedium().getUrlList().get(0));
        }
        if (getCoverThumb() != null && getCoverThumb().getUrlList() != null && getCoverThumb().getUrlList().size() > 0) {
            musicModel.setPicSmall(getCoverThumb().getUrlList().get(0));
        }
        if (getCoverLarge() != null && getCoverLarge().getUrlList() != null && getCoverLarge().getUrlList().size() > 0) {
            musicModel.setPicBig(getCoverLarge().getUrlList().get(0));
        }
        if (getCollectStatus() == 1) {
            musicModel.setCollectionType(MusicModel.CollectionType.COLLECTED);
        } else {
            musicModel.setCollectionType(MusicModel.CollectionType.NOT_COLLECTED);
        }
        MusicModel.MusicType musicType2 = MusicModel.MusicType.ONLINE;
        if (getSource() == 4) {
            musicType = MusicModel.MusicType.BAIDU;
        } else {
            musicType = musicType2;
        }
        musicModel.setSinger(getAuthorName());
        if (musicType == musicType2) {
            musicModel.setUrl(getPlayUrl());
        } else if (getExtra() != null) {
            String extra = getExtra();
            musicModel.setExtra(extra);
            try {
                string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(extra), MetaBox.TYPE), "song_id");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.mo.Music", "convertToMusicModel", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = "12345";
            }
            if (string != null) {
                str = string;
            }
            musicModel.setLocalPath(str);
        } else {
            musicModel.setLocalPath(getPath());
        }
        musicModel.setLocalPath(getPath());
        SongStruct songStruct = this.song;
        if (songStruct != null && (list = songStruct.chorusV3) != null) {
            musicModel.setChorus(list);
        }
        LunaSong lunaSong = this.lunaSong;
        if (lunaSong != null) {
            musicModel.setLunaSong(lunaSong);
        }
        musicModel.setMusicType(musicType);
        musicModel.setName(getMusicName());
        musicModel.setMusicId(getMid());
        musicModel.setDuration(getDuration() * 1000);
        musicModel.setShootDuration(Integer.valueOf(getShootDuration() * 1000));
        musicModel.setAuditionDuration(Integer.valueOf(getAuditionDuration() * 1000));
        musicModel.setVideoDuration(getVideoDuration() * 1000);
        musicModel.setOfflineDesc(getOfflineDesc());
        musicModel.setMusicStatus(getMusicStatus());
        musicModel.setUserCount(this.userCount);
        musicModel.setOriginal(isOriginMusic());
        musicModel.setArtist(isArtistMusic());
        musicModel.setBillboardRank(getBillboardRank());
        musicModel.setId(getId());
        musicModel.setLrcUrl(this.lrcUrl);
        musicModel.setLrcType(this.lrcType);
        musicModel.setPreviewStartTime(this.previewStartTime);
        musicModel.setCommerceMusic(this.isCommercialMusic);
        musicModel.setOriginalSound(this.isOriginalSound);
        musicModel.setLyricShort(this.lyricShort);
        musicModel.setLyricShortPosition(this.lyricShortPosition);
        if (getEffectsData() != null && getEffectsData().getUrlList() != null && !getEffectsData().getUrlList().isEmpty()) {
            musicModel.setMusicEffects(getEffectsData().getUrlList().get(0));
        }
        musicModel.setRedirect(isRedirect());
        musicModel.setStrongBeatUrl(this.strongBeatUrl);
        musicModel.setPreventDownload(isPreventDownload());
        musicModel.setDmvAutoShow(this.dmvAutoShow);
        musicModel.setNeedSetCookie(isNeedSetCookie());
        musicModel.setBindChallengeId(String.valueOf(this.bindChallengeId));
        musicModel.setMatchedPGCSoundInfo(this.matchedPGCSoundInfo);
        musicModel.setForceUseDownloader(this.isForceUseDownloader);
        musicModel.setClimaxClip(this.climaxClip);
        musicModel.setPgc(this.isPgc);
        musicModel.setLocalMusicId(this.localMusicId);
        musicModel.setKtvMusic(this.ktvMusic);
        musicModel.setLunaColor(this.lunaColor);
        musicModel.setExtra(this.extra);
        return musicModel;
    }

    public Music(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        this.relatedMusics = new ArrayList();
        this.canBackgroundPlay = true;
        this.isForceUseDownloader = false;
        this.id = parcel.readLong();
        this.mid = parcel.readString();
        this.album = parcel.readString();
        this.musicName = parcel.readString();
        this.converHd = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.playUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.authorName = parcel.readString();
        this.schema = parcel.readString();
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.source = parcel.readInt();
        this.startTime = parcel.readInt();
        this.endTime = parcel.readInt();
        this.duration = parcel.readInt();
        this.auditionDuration = parcel.readInt();
        this.shootDuration = parcel.readInt();
        this.videoDuration = parcel.readInt();
        this.extra = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.effectsData = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.collectStatus = parcel.readInt();
        this.userCount = parcel.readInt();
        this.musicStatus = parcel.readInt();
        this.clusterId = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isCommercialMusic = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isOriginalSound = z2;
        this.offlineDesc = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.dmvAutoShow = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isPgc = z4;
        this.path = parcel.readString();
        this.musicTags = parcel.createTypedArrayList(MusicTag.CREATOR);
        this.ownerId = parcel.readString();
        this.ownerFollowStatus = parcel.readInt();
        this.secUid = parcel.readString();
        this.ownerNickName = parcel.readString();
        this.challengeName = parcel.readString();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.redirect = z5;
        this.relatedMusics = parcel.createTypedArrayList(CREATOR);
        this.audioTrack = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bodyDanceUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bodyDanceChallenge = (Challenge) parcel.readParcelable(Challenge.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isOriginMusic = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.isArtistMusic = z7;
        Parcelable.Creator<Position> creator = Position.CREATOR;
        this.positions = parcel.createTypedArrayList(creator);
        this.ownerHandle = parcel.readString();
        this.challenge = (Challenge) parcel.readParcelable(Challenge.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.isAuthorDeleted = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.isVcdNotAuth = z9;
        this.billboardRank = parcel.readInt();
        this.billboardType = parcel.readInt();
        this.weeklyBillInfo = (BillboardWeeklyInfo) parcel.readParcelable(BillboardWeeklyInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.preventDownload = z10;
        this.categoryCover = (CategoryCoverStruct) parcel.readParcelable(CategoryCoverStruct.class.getClassLoader());
        this.previewInfo = (MusicPreviewInfoStruct) parcel.readParcelable(MusicPreviewInfoStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.dspStatus = null;
        } else {
            this.dspStatus = Long.valueOf(parcel.readLong());
        }
        this.bitRate = parcel.createTypedArrayList(BitRate.CREATOR);
        this.cdnUrlExpired = parcel.readLong();
        this.lunaUserInfo = (LunaUserInfo) parcel.readParcelable(LunaUserInfo.class.getClassLoader());
        this.lunaSong = (LunaSong) parcel.readParcelable(LunaSong.class.getClassLoader());
        this.ownerThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.meta = parcel.readString();
        this.strongBeatUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.requestId = parcel.readString();
        this.mExternalMusicInfos = parcel.createTypedArrayList(ExternalMusicInfo.CREATOR);
        this.lrcUrl = parcel.readString();
        this.previewStartTime = parcel.readDouble();
        this.lrcType = parcel.readInt();
        this.mOwnerBanShowInfo = parcel.readString();
        this.mMusicOwnerInfos = parcel.createTypedArrayList(MusicOwnerInfo.CREATOR);
        this.lyricShort = parcel.readString();
        this.lyricShortPosition = parcel.createTypedArrayList(creator);
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.muteShare = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.isMatchMetadata = z12;
        this.matchedSoundId = parcel.readString();
        this.challengeGuide = (ChallengeGuide) parcel.readParcelable(ChallengeGuide.class.getClassLoader());
        this.bindChallengeId = parcel.readLong();
        this.matchedPGCSoundInfo = (MatchedPGCSoundInfo) parcel.readParcelable(MatchedPGCSoundInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.needSetCookie = z13;
        this.exclusiveSubTitle = parcel.readString();
        this.matchedSongStruct = (MatchedSongStruct) parcel.readParcelable(MatchedSongStruct.class.getClassLoader());
        this.climaxClip = (ClimaxClip) parcel.readParcelable(ClimaxClip.class.getClassLoader());
        this.musicChartRanks = parcel.createTypedArrayList(MusicChartRankInfo.CREATOR);
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.canBackgroundPlay = z14;
        this.originalMusicianDisplayName = parcel.readString();
        this.authorStatus = parcel.readInt();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.isForceUseDownloader = z15;
        this.ktvMusic = (KtvMusic) parcel.readParcelable(KtvMusic.class.getClassLoader());
        this.liveKtvInfo = (LiveKtvInfo) parcel.readParcelable(LiveKtvInfo.class.getClassLoader());
        this.localMusicId = parcel.readInt();
        this.useCountDesc = parcel.readString();
        this.bodydanceChallengeId = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isRestricted = null;
        } else {
            if (parcel.readByte() != 0) {
                z16 = true;
            } else {
                z16 = false;
            }
            this.isRestricted = Boolean.valueOf(z16);
        }
        if (parcel.readByte() == 0) {
            this.isDelVideo = null;
        } else {
            if (parcel.readByte() != 0) {
                z17 = true;
            } else {
                z17 = false;
            }
            this.isDelVideo = Boolean.valueOf(z17);
        }
        if (parcel.readByte() == 0) {
            this.isVideoSelfSee = null;
        } else {
            if (parcel.readByte() != 0) {
                z18 = true;
            } else {
                z18 = false;
            }
            this.isVideoSelfSee = Boolean.valueOf(z18);
        }
        this.authorPosition = parcel.createTypedArrayList(creator);
        if (parcel.readByte() == 0) {
            this.isOnlyOwnerUse = null;
        } else {
            if (parcel.readByte() != 0) {
                z19 = true;
            } else {
                z19 = false;
            }
            this.isOnlyOwnerUse = Boolean.valueOf(z19);
        }
        if (parcel.readByte() == 0) {
            this.isVideoNotRecommend = null;
        } else {
            if (parcel.readByte() != 0) {
                z20 = true;
            } else {
                z20 = false;
            }
            this.isVideoNotRecommend = Boolean.valueOf(z20);
        }
        this.unshelveCountries = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            this.preventItemDownloadStatus = null;
        } else {
            this.preventItemDownloadStatus = Integer.valueOf(parcel.readInt());
        }
        this.avatarMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.previewEndTime = null;
        } else {
            this.previewEndTime = Double.valueOf(parcel.readDouble());
        }
        this.musicAnchor = (MusicAnchorStruct) parcel.readParcelable(MusicAnchorStruct.class.getClassLoader());
        this.song = (SongStruct) parcel.readParcelable(SongStruct.class.getClassLoader());
        Parcelable.Creator<User> creator2 = User.CREATOR;
        this.artistUserInfos = parcel.createTypedArrayList(creator2);
        this.musicTitle = parcel.readString();
        this.musicianUserInfos = parcel.createTypedArrayList(creator2);
        this.musicImageBeats = (MusicImageBeatsStruct) parcel.readParcelable(MusicImageBeatsStruct.class.getClassLoader());
        this.diversionCode = parcel.readInt();
        if (parcel.readByte() != 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.isExemptForReply = z21;
        this.musicDiversion = (MusicDiversion) parcel.readParcelable(MusicDiversion.class.getClassLoader());
        this.lunaColor = parcel.readHashMap(Music.class.getClassLoader());
        this.musicDecorateTag = (MusicDecorateTagStruct) parcel.readParcelable(MusicDecorateTagStruct.class.getClassLoader());
        this.pgcMusicType = parcel.readInt();
        this.maskCover = parcel.readInt();
        this.promotedMusicTag = (PromotedMusicTagStruct) parcel.readParcelable(PromotedMusicTagStruct.class.getClassLoader());
        this.materialSource = parcel.readInt();
        this.trendMusicStartTime = parcel.readInt();
        this.recallSource = parcel.readString();
        this.passThrough = parcel.readString();
        this.clipMaterialId = parcel.readLong();
        this.clipId = parcel.readLong();
        this.materialUseCount = parcel.readLong();
        this.showOriginClip = parcel.readByte() != 0;
    }
}
