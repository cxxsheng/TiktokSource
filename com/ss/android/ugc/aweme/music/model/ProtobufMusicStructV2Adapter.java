package com.ss.android.ugc.aweme.music.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.discover.model.CategoryCoverStruct;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.hotsearch.model.BillboardWeeklyInfo;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ugc.aweme.MusicAnchorStruct;
import com.ss.ugc.aweme.MusicImageBeatsStruct;
import com.ss.ugc.aweme.SongStruct;
import java.util.List;

/* loaded from: classes44.dex */
public final class ProtobufMusicStructV2Adapter extends ProtoAdapter<Music> {

    public static final class ProtoBuilder {
        public String album;
        public UrlModel audio_track;
        public Integer audition_duration;
        public String author;
        public Boolean author_deleted;
        public UrlModel avatar_large;
        public UrlModel avatar_medium;
        public UrlModel avatar_thumb;
        public Integer billboard_rank;
        public Long binded_challenge_id;
        public Challenge bodydance_challenge;
        public UrlModel bodydance_challenge_id;
        public UrlModel bodydance_url;
        public CategoryCoverStruct category_cover_info;
        public Challenge challenge;
        public Long clip_id;
        public Long clip_material_id;
        public Long cluster_id;
        public Integer collect_stat;
        public UrlModel cover_hd;
        public UrlModel cover_large;
        public UrlModel cover_medium;
        public UrlModel cover_thumb;
        public Integer duration;
        public UrlModel effects_data;
        public Integer end_time;
        public String extra;
        public Long id;
        public String id_str;
        public Boolean is_author_artist;
        public Boolean is_del_video;
        public Boolean is_exempt_for_reply;
        public Boolean is_only_owner_use;
        public Boolean is_original;
        public Boolean is_pgc;
        public Boolean is_restricted;
        public Boolean is_video_not_recommend;
        public Boolean is_video_self_see;
        public Integer lyric_type;
        public String lyric_url;
        public Integer mask_cover;
        public MatchedPGCSoundInfo matched_pgc_sound;
        public MatchedSongStruct matched_song;
        public Integer material_source;
        public Long material_use_count;
        public String mid;
        public MusicAnchorStruct music_anchor;
        public Integer music_billboard_type;
        public BillboardWeeklyInfo music_billboard_weekly_info;
        public MusicImageBeatsStruct music_image_beats;
        public String music_title;
        public Boolean mute_share;
        public String offline_desc;
        public String owner_handle;
        public String owner_id;
        public String owner_nickname;
        public String pass_through;
        public UrlModel play_url;
        public Boolean prevent_download;
        public Integer prevent_item_download_status;
        public Double preview_end_time;
        public Double preview_start_time;
        public Boolean redirect;
        public String schema_url;
        public String sec_uid;
        public ShareInfo share_info;
        public Integer shoot_duration;
        public Boolean show_origin_clip;
        public SongStruct song;
        public Integer source_platform;
        public Integer start_time;
        public Integer status;
        public UrlModel strong_beat_url;
        public String title;
        public String use_count_desc;
        public Integer user_count;
        public Integer video_duration;
        public List<Position> position = Internal.newMutableList();
        public List<Position> author_position = Internal.newMutableList();
        public List<String> unshelve_countries = Internal.newMutableList();
        public List<ExternalMusicInfo> external_song_info = Internal.newMutableList();
        public List<User> artist_user_infos = Internal.newMutableList();
    }

    public ProtobufMusicStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Music.class);
    }

    public String album(Music music) {
        return music.album;
    }

    public List<User> artist_user_infos(Music music) {
        return music.artistUserInfos;
    }

    public UrlModel audio_track(Music music) {
        return music.audioTrack;
    }

    public String author(Music music) {
        return music.authorName;
    }

    public List<Position> author_position(Music music) {
        return music.authorPosition;
    }

    public UrlModel avatar_large(Music music) {
        return music.avatarLarge;
    }

    public UrlModel avatar_medium(Music music) {
        return music.avatarMedium;
    }

    public UrlModel avatar_thumb(Music music) {
        return music.avatarThumb;
    }

    public Challenge bodydance_challenge(Music music) {
        return music.bodyDanceChallenge;
    }

    public UrlModel bodydance_challenge_id(Music music) {
        return music.bodydanceChallengeId;
    }

    public UrlModel bodydance_url(Music music) {
        return music.bodyDanceUrl;
    }

    public CategoryCoverStruct category_cover_info(Music music) {
        return music.categoryCover;
    }

    public Challenge challenge(Music music) {
        return music.challenge;
    }

    public UrlModel cover_hd(Music music) {
        return music.converHd;
    }

    public UrlModel cover_large(Music music) {
        return music.coverLarge;
    }

    public UrlModel cover_medium(Music music) {
        return music.coverMedium;
    }

    public UrlModel cover_thumb(Music music) {
        return music.coverThumb;
    }

    public UrlModel effects_data(Music music) {
        return music.effectsData;
    }

    public List<ExternalMusicInfo> external_song_info(Music music) {
        return music.mExternalMusicInfos;
    }

    public String extra(Music music) {
        return music.extra;
    }

    public String id_str(Music music) {
        return music.mid;
    }

    public Boolean is_del_video(Music music) {
        return music.isDelVideo;
    }

    public Boolean is_only_owner_use(Music music) {
        return music.isOnlyOwnerUse;
    }

    public Boolean is_restricted(Music music) {
        return music.isRestricted;
    }

    public Boolean is_video_not_recommend(Music music) {
        return music.isVideoNotRecommend;
    }

    public Boolean is_video_self_see(Music music) {
        return music.isVideoSelfSee;
    }

    public String lyric_url(Music music) {
        return music.lrcUrl;
    }

    public MatchedPGCSoundInfo matched_pgc_sound(Music music) {
        return music.matchedPGCSoundInfo;
    }

    public MatchedSongStruct matched_song(Music music) {
        return music.matchedSongStruct;
    }

    public String mid(Music music) {
        return music.mid;
    }

    public MusicAnchorStruct music_anchor(Music music) {
        return music.musicAnchor;
    }

    public BillboardWeeklyInfo music_billboard_weekly_info(Music music) {
        return music.weeklyBillInfo;
    }

    public MusicImageBeatsStruct music_image_beats(Music music) {
        return music.musicImageBeats;
    }

    public String music_title(Music music) {
        return music.musicTitle;
    }

    public String offline_desc(Music music) {
        return music.offlineDesc;
    }

    public String owner_handle(Music music) {
        return music.ownerHandle;
    }

    public String owner_id(Music music) {
        return music.ownerId;
    }

    public String owner_nickname(Music music) {
        return music.ownerNickName;
    }

    public String pass_through(Music music) {
        return music.passThrough;
    }

    public UrlModel play_url(Music music) {
        return music.playUrl;
    }

    public List<Position> position(Music music) {
        return music.positions;
    }

    public Integer prevent_item_download_status(Music music) {
        return music.preventItemDownloadStatus;
    }

    public Double preview_end_time(Music music) {
        return music.previewEndTime;
    }

    public String schema_url(Music music) {
        return music.schema;
    }

    public String sec_uid(Music music) {
        return music.secUid;
    }

    public ShareInfo share_info(Music music) {
        return music.shareInfo;
    }

    public SongStruct song(Music music) {
        return music.song;
    }

    public UrlModel strong_beat_url(Music music) {
        return music.strongBeatUrl;
    }

    public String title(Music music) {
        return music.musicName;
    }

    public List<String> unshelve_countries(Music music) {
        return music.unshelveCountries;
    }

    public String use_count_desc(Music music) {
        return music.useCountDesc;
    }

    public Integer audition_duration(Music music) {
        return Integer.valueOf(music.auditionDuration);
    }

    public Boolean author_deleted(Music music) {
        return Boolean.valueOf(music.isAuthorDeleted);
    }

    public Integer billboard_rank(Music music) {
        return Integer.valueOf(music.billboardRank);
    }

    public Long binded_challenge_id(Music music) {
        return Long.valueOf(music.bindChallengeId);
    }

    public Long clip_id(Music music) {
        return Long.valueOf(music.clipId);
    }

    public Long clip_material_id(Music music) {
        return Long.valueOf(music.clipMaterialId);
    }

    public Long cluster_id(Music music) {
        return Long.valueOf(music.clusterId);
    }

    public Integer collect_stat(Music music) {
        return Integer.valueOf(music.collectStatus);
    }

    public Integer duration(Music music) {
        return Integer.valueOf(music.duration);
    }

    public Integer end_time(Music music) {
        return Integer.valueOf(music.endTime);
    }

    public Long id(Music music) {
        return Long.valueOf(music.id);
    }

    public Boolean is_author_artist(Music music) {
        return Boolean.valueOf(music.isArtistMusic);
    }

    public Boolean is_exempt_for_reply(Music music) {
        return Boolean.valueOf(music.isExemptForReply);
    }

    public Boolean is_original(Music music) {
        return Boolean.valueOf(music.isOriginMusic);
    }

    public Boolean is_pgc(Music music) {
        return Boolean.valueOf(music.isPgc);
    }

    public Integer lyric_type(Music music) {
        return Integer.valueOf(music.lrcType);
    }

    public Integer mask_cover(Music music) {
        return Integer.valueOf(music.maskCover);
    }

    public Integer material_source(Music music) {
        return Integer.valueOf(music.materialSource);
    }

    public Long material_use_count(Music music) {
        return Long.valueOf(music.materialUseCount);
    }

    public Integer music_billboard_type(Music music) {
        return Integer.valueOf(music.billboardType);
    }

    public Boolean mute_share(Music music) {
        return Boolean.valueOf(music.muteShare);
    }

    public Boolean prevent_download(Music music) {
        return Boolean.valueOf(music.preventDownload);
    }

    public Double preview_start_time(Music music) {
        return Double.valueOf(music.previewStartTime);
    }

    public Boolean redirect(Music music) {
        return Boolean.valueOf(music.redirect);
    }

    public Integer shoot_duration(Music music) {
        return Integer.valueOf(music.shootDuration);
    }

    public Boolean show_origin_clip(Music music) {
        return Boolean.valueOf(music.showOriginClip);
    }

    public Integer source_platform(Music music) {
        return Integer.valueOf(music.source);
    }

    public Integer start_time(Music music) {
        return Integer.valueOf(music.startTime);
    }

    public Integer status(Music music) {
        return Integer.valueOf(music.musicStatus);
    }

    public Integer user_count(Music music) {
        return Integer.valueOf(music.userCount);
    }

    public Integer video_duration(Music music) {
        return Integer.valueOf(music.videoDuration);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Music music) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, id(music));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, id_str(music)) + protoAdapter2.encodedSizeWithTag(3, title(music)) + protoAdapter2.encodedSizeWithTag(4, author(music)) + protoAdapter2.encodedSizeWithTag(5, album(music));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(6, cover_hd(music)) + protoAdapter3.encodedSizeWithTag(7, cover_large(music)) + protoAdapter3.encodedSizeWithTag(8, cover_medium(music)) + protoAdapter3.encodedSizeWithTag(9, cover_thumb(music)) + protoAdapter3.encodedSizeWithTag(10, play_url(music)) + protoAdapter2.encodedSizeWithTag(11, schema_url(music));
        ProtoAdapter<Integer> protoAdapter4 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(12, source_platform(music)) + protoAdapter4.encodedSizeWithTag(13, start_time(music)) + protoAdapter4.encodedSizeWithTag(14, end_time(music)) + protoAdapter4.encodedSizeWithTag(15, duration(music)) + protoAdapter2.encodedSizeWithTag(16, extra(music)) + protoAdapter4.encodedSizeWithTag(17, user_count(music));
        ProtoAdapter<Position> protoAdapter5 = Position.ADAPTER;
        int iEncodedSizeWithTag5 = iEncodedSizeWithTag4 + protoAdapter5.asRepeated().encodedSizeWithTag(18, position(music)) + ShareInfo.ADAPTER.encodedSizeWithTag(19, share_info(music)) + protoAdapter4.encodedSizeWithTag(20, collect_stat(music)) + protoAdapter4.encodedSizeWithTag(21, status(music)) + protoAdapter2.encodedSizeWithTag(22, offline_desc(music)) + protoAdapter3.encodedSizeWithTag(23, effects_data(music)) + protoAdapter2.encodedSizeWithTag(24, owner_id(music)) + protoAdapter2.encodedSizeWithTag(25, owner_nickname(music)) + protoAdapter2.encodedSizeWithTag(26, use_count_desc(music)) + protoAdapter3.encodedSizeWithTag(27, audio_track(music)) + protoAdapter3.encodedSizeWithTag(28, bodydance_url(music));
        ProtoAdapter<Challenge> protoAdapter6 = Challenge.ADAPTER;
        int iEncodedSizeWithTag6 = iEncodedSizeWithTag5 + protoAdapter6.encodedSizeWithTag(29, bodydance_challenge(music));
        ProtoAdapter<Boolean> protoAdapter7 = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag7 = iEncodedSizeWithTag6 + protoAdapter7.encodedSizeWithTag(30, is_original(music)) + protoAdapter6.encodedSizeWithTag(31, challenge(music)) + protoAdapter4.encodedSizeWithTag(32, billboard_rank(music)) + protoAdapter2.encodedSizeWithTag(33, mid(music)) + protoAdapter3.encodedSizeWithTag(34, bodydance_challenge_id(music)) + protoAdapter.encodedSizeWithTag(35, binded_challenge_id(music)) + protoAdapter7.encodedSizeWithTag(36, redirect(music)) + protoAdapter7.encodedSizeWithTag(37, is_restricted(music)) + protoAdapter7.encodedSizeWithTag(38, author_deleted(music)) + protoAdapter7.encodedSizeWithTag(39, is_del_video(music)) + protoAdapter7.encodedSizeWithTag(40, is_video_self_see(music)) + protoAdapter2.encodedSizeWithTag(41, owner_handle(music)) + protoAdapter5.asRepeated().encodedSizeWithTag(42, author_position(music)) + protoAdapter7.encodedSizeWithTag(43, prevent_download(music)) + protoAdapter4.encodedSizeWithTag(44, music_billboard_type(music)) + BillboardWeeklyInfo.ADAPTER.encodedSizeWithTag(45, music_billboard_weekly_info(music)) + CategoryCoverStruct.ADAPTER.encodedSizeWithTag(46, category_cover_info(music)) + protoAdapter7.encodedSizeWithTag(47, is_only_owner_use(music)) + protoAdapter7.encodedSizeWithTag(48, is_video_not_recommend(music)) + protoAdapter3.encodedSizeWithTag(49, strong_beat_url(music)) + protoAdapter2.asRepeated().encodedSizeWithTag(50, unshelve_countries(music)) + protoAdapter4.encodedSizeWithTag(51, prevent_item_download_status(music)) + ExternalMusicInfo.ADAPTER.asRepeated().encodedSizeWithTag(52, external_song_info(music)) + protoAdapter2.encodedSizeWithTag(53, sec_uid(music)) + protoAdapter4.encodedSizeWithTag(54, lyric_type(music)) + protoAdapter2.encodedSizeWithTag(55, lyric_url(music)) + protoAdapter3.encodedSizeWithTag(56, avatar_thumb(music)) + protoAdapter3.encodedSizeWithTag(57, avatar_medium(music)) + protoAdapter3.encodedSizeWithTag(58, avatar_large(music));
        ProtoAdapter<Double> protoAdapter8 = ProtoAdapter.DOUBLE;
        return iEncodedSizeWithTag7 + protoAdapter8.encodedSizeWithTag(59, preview_start_time(music)) + protoAdapter8.encodedSizeWithTag(60, preview_end_time(music)) + protoAdapter.encodedSizeWithTag(61, cluster_id(music)) + protoAdapter7.encodedSizeWithTag(62, mute_share(music)) + protoAdapter7.encodedSizeWithTag(63, is_author_artist(music)) + protoAdapter7.encodedSizeWithTag(64, is_pgc(music)) + MatchedPGCSoundInfo.ADAPTER.encodedSizeWithTag(65, matched_pgc_sound(music)) + MatchedSongStruct.ADAPTER.encodedSizeWithTag(66, matched_song(music)) + MusicAnchorStruct.ADAPTER.encodedSizeWithTag(67, music_anchor(music)) + protoAdapter4.encodedSizeWithTag(68, audition_duration(music)) + protoAdapter4.encodedSizeWithTag(69, shoot_duration(music)) + protoAdapter4.encodedSizeWithTag(70, video_duration(music)) + SongStruct.ADAPTER.encodedSizeWithTag(99, song(music)) + User.ADAPTER.asRepeated().encodedSizeWithTag(100, artist_user_infos(music)) + protoAdapter2.encodedSizeWithTag(101, music_title(music)) + MusicImageBeatsStruct.ADAPTER.encodedSizeWithTag(102, music_image_beats(music)) + protoAdapter7.encodedSizeWithTag(103, is_exempt_for_reply(music)) + protoAdapter4.encodedSizeWithTag(104, mask_cover(music)) + protoAdapter2.encodedSizeWithTag(105, pass_through(music)) + protoAdapter.encodedSizeWithTag(106, clip_material_id(music)) + protoAdapter.encodedSizeWithTag(107, clip_id(music)) + protoAdapter.encodedSizeWithTag(108, material_use_count(music)) + protoAdapter7.encodedSizeWithTag(109, show_origin_clip(music)) + protoAdapter4.encodedSizeWithTag(120, material_source(music));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Music decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 120) {
                    switch (iNextTag) {
                        case 1:
                            protoBuilder.id = ProtoAdapter.INT64.decode(protoReader);
                            break;
                        case 2:
                            protoBuilder.id_str = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 3:
                            protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 4:
                            protoBuilder.author = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 5:
                            protoBuilder.album = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 6:
                            protoBuilder.cover_hd = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 7:
                            protoBuilder.cover_large = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 8:
                            protoBuilder.cover_medium = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 9:
                            protoBuilder.cover_thumb = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 10:
                            protoBuilder.play_url = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 11:
                            protoBuilder.schema_url = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 12:
                            protoBuilder.source_platform = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 13:
                            protoBuilder.start_time = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 14:
                            protoBuilder.end_time = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 15:
                            protoBuilder.duration = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 16:
                            protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            protoBuilder.user_count = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 18:
                            protoBuilder.position.add(Position.ADAPTER.decode(protoReader));
                            break;
                        case 19:
                            protoBuilder.share_info = ShareInfo.ADAPTER.decode(protoReader);
                            break;
                        case 20:
                            protoBuilder.collect_stat = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 21:
                            protoBuilder.status = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            protoBuilder.offline_desc = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            protoBuilder.effects_data = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 24:
                            protoBuilder.owner_id = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            protoBuilder.owner_nickname = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 26:
                            protoBuilder.use_count_desc = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            protoBuilder.audio_track = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 28:
                            protoBuilder.bodydance_url = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 29:
                            protoBuilder.bodydance_challenge = Challenge.ADAPTER.decode(protoReader);
                            break;
                        case 30:
                            protoBuilder.is_original = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 31:
                            protoBuilder.challenge = Challenge.ADAPTER.decode(protoReader);
                            break;
                        case 32:
                            protoBuilder.billboard_rank = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            protoBuilder.mid = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            protoBuilder.bodydance_challenge_id = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            protoBuilder.binded_challenge_id = ProtoAdapter.INT64.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            protoBuilder.redirect = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                            protoBuilder.is_restricted = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            protoBuilder.author_deleted = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            protoBuilder.is_del_video = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 40:
                            protoBuilder.is_video_self_see = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                            protoBuilder.owner_handle = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            protoBuilder.author_position.add(Position.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            protoBuilder.prevent_download = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                            protoBuilder.music_billboard_type = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                            protoBuilder.music_billboard_weekly_info = BillboardWeeklyInfo.ADAPTER.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            protoBuilder.category_cover_info = CategoryCoverStruct.ADAPTER.decode(protoReader);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                            protoBuilder.is_only_owner_use = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 48:
                            protoBuilder.is_video_not_recommend = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 49:
                            protoBuilder.strong_beat_url = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 50:
                            protoBuilder.unshelve_countries.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 51:
                            protoBuilder.prevent_item_download_status = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 52:
                            protoBuilder.external_song_info.add(ExternalMusicInfo.ADAPTER.decode(protoReader));
                            break;
                        case 53:
                            protoBuilder.sec_uid = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 54:
                            protoBuilder.lyric_type = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 55:
                            protoBuilder.lyric_url = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 56:
                            protoBuilder.avatar_thumb = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 57:
                            protoBuilder.avatar_medium = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case 58:
                            protoBuilder.avatar_large = UrlModel.ADAPTER.decode(protoReader);
                            break;
                        case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                            protoBuilder.preview_start_time = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 60:
                            protoBuilder.preview_end_time = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 61:
                            protoBuilder.cluster_id = ProtoAdapter.INT64.decode(protoReader);
                            break;
                        case BaseNotice.CREATOR /* 62 */:
                            protoBuilder.mute_share = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                            protoBuilder.is_author_artist = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 64:
                            protoBuilder.is_pgc = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 65:
                            protoBuilder.matched_pgc_sound = MatchedPGCSoundInfo.ADAPTER.decode(protoReader);
                            break;
                        case 66:
                            protoBuilder.matched_song = MatchedSongStruct.ADAPTER.decode(protoReader);
                            break;
                        case 67:
                            protoBuilder.music_anchor = MusicAnchorStruct.ADAPTER.decode(protoReader);
                            break;
                        case 68:
                            protoBuilder.audition_duration = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 69:
                            protoBuilder.shoot_duration = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 70:
                            protoBuilder.video_duration = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        default:
                            switch (iNextTag) {
                                case 99:
                                    protoBuilder.song = SongStruct.ADAPTER.decode(protoReader);
                                    break;
                                case 100:
                                    protoBuilder.artist_user_infos.add(User.ADAPTER.decode(protoReader));
                                    break;
                                case 101:
                                    protoBuilder.music_title = ProtoAdapter.STRING.decode(protoReader);
                                    break;
                                case 102:
                                    protoBuilder.music_image_beats = MusicImageBeatsStruct.ADAPTER.decode(protoReader);
                                    break;
                                case 103:
                                    protoBuilder.is_exempt_for_reply = ProtoAdapter.BOOL.decode(protoReader);
                                    break;
                                case 104:
                                    protoBuilder.mask_cover = ProtoAdapter.INT32.decode(protoReader);
                                    break;
                                case 105:
                                    protoBuilder.pass_through = ProtoAdapter.STRING.decode(protoReader);
                                    break;
                                case 106:
                                    protoBuilder.clip_material_id = ProtoAdapter.INT64.decode(protoReader);
                                    break;
                                case 107:
                                    protoBuilder.clip_id = ProtoAdapter.INT64.decode(protoReader);
                                    break;
                                case 108:
                                    protoBuilder.material_use_count = ProtoAdapter.INT64.decode(protoReader);
                                    break;
                                case 109:
                                    protoBuilder.show_origin_clip = ProtoAdapter.BOOL.decode(protoReader);
                                    break;
                                default:
                                    protoReader.skip();
                                    break;
                            }
                    }
                } else {
                    protoBuilder.material_source = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                Music music = new Music();
                Long l = protoBuilder.id;
                if (l != null) {
                    music.id = l.longValue();
                }
                String str = protoBuilder.id_str;
                if (str != null) {
                    music.mid = str;
                }
                String str2 = protoBuilder.title;
                if (str2 != null) {
                    music.musicName = str2;
                }
                String str3 = protoBuilder.author;
                if (str3 != null) {
                    music.authorName = str3;
                }
                String str4 = protoBuilder.album;
                if (str4 != null) {
                    music.album = str4;
                }
                UrlModel urlModel = protoBuilder.cover_hd;
                if (urlModel != null) {
                    music.converHd = urlModel;
                }
                UrlModel urlModel2 = protoBuilder.cover_large;
                if (urlModel2 != null) {
                    music.coverLarge = urlModel2;
                }
                UrlModel urlModel3 = protoBuilder.cover_medium;
                if (urlModel3 != null) {
                    music.coverMedium = urlModel3;
                }
                UrlModel urlModel4 = protoBuilder.cover_thumb;
                if (urlModel4 != null) {
                    music.coverThumb = urlModel4;
                }
                UrlModel urlModel5 = protoBuilder.play_url;
                if (urlModel5 != null) {
                    music.playUrl = urlModel5;
                }
                String str5 = protoBuilder.schema_url;
                if (str5 != null) {
                    music.schema = str5;
                }
                Integer num = protoBuilder.source_platform;
                if (num != null) {
                    music.source = num.intValue();
                }
                Integer num2 = protoBuilder.start_time;
                if (num2 != null) {
                    music.startTime = num2.intValue();
                }
                Integer num3 = protoBuilder.end_time;
                if (num3 != null) {
                    music.endTime = num3.intValue();
                }
                Integer num4 = protoBuilder.duration;
                if (num4 != null) {
                    music.duration = num4.intValue();
                }
                String str6 = protoBuilder.extra;
                if (str6 != null) {
                    music.extra = str6;
                }
                Integer num5 = protoBuilder.user_count;
                if (num5 != null) {
                    music.userCount = num5.intValue();
                }
                List<Position> list = protoBuilder.position;
                if (list != null) {
                    music.positions = list;
                }
                ShareInfo shareInfo = protoBuilder.share_info;
                if (shareInfo != null) {
                    music.shareInfo = shareInfo;
                }
                Integer num6 = protoBuilder.collect_stat;
                if (num6 != null) {
                    music.collectStatus = num6.intValue();
                }
                Integer num7 = protoBuilder.status;
                if (num7 != null) {
                    music.musicStatus = num7.intValue();
                }
                String str7 = protoBuilder.offline_desc;
                if (str7 != null) {
                    music.offlineDesc = str7;
                }
                UrlModel urlModel6 = protoBuilder.effects_data;
                if (urlModel6 != null) {
                    music.effectsData = urlModel6;
                }
                String str8 = protoBuilder.owner_id;
                if (str8 != null) {
                    music.ownerId = str8;
                }
                String str9 = protoBuilder.owner_nickname;
                if (str9 != null) {
                    music.ownerNickName = str9;
                }
                String str10 = protoBuilder.use_count_desc;
                if (str10 != null) {
                    music.useCountDesc = str10;
                }
                UrlModel urlModel7 = protoBuilder.audio_track;
                if (urlModel7 != null) {
                    music.audioTrack = urlModel7;
                }
                UrlModel urlModel8 = protoBuilder.bodydance_url;
                if (urlModel8 != null) {
                    music.bodyDanceUrl = urlModel8;
                }
                Challenge challenge = protoBuilder.bodydance_challenge;
                if (challenge != null) {
                    music.bodyDanceChallenge = challenge;
                }
                Boolean bool = protoBuilder.is_original;
                if (bool != null) {
                    music.isOriginMusic = bool.booleanValue();
                }
                Challenge challenge2 = protoBuilder.challenge;
                if (challenge2 != null) {
                    music.challenge = challenge2;
                }
                Integer num8 = protoBuilder.billboard_rank;
                if (num8 != null) {
                    music.billboardRank = num8.intValue();
                }
                String str11 = protoBuilder.mid;
                if (str11 != null) {
                    music.mid = str11;
                }
                UrlModel urlModel9 = protoBuilder.bodydance_challenge_id;
                if (urlModel9 != null) {
                    music.bodydanceChallengeId = urlModel9;
                }
                Long l2 = protoBuilder.binded_challenge_id;
                if (l2 != null) {
                    music.bindChallengeId = l2.longValue();
                }
                Boolean bool2 = protoBuilder.redirect;
                if (bool2 != null) {
                    music.redirect = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.is_restricted;
                if (bool3 != null) {
                    music.isRestricted = bool3;
                }
                Boolean bool4 = protoBuilder.author_deleted;
                if (bool4 != null) {
                    music.isAuthorDeleted = bool4.booleanValue();
                }
                Boolean bool5 = protoBuilder.is_del_video;
                if (bool5 != null) {
                    music.isDelVideo = bool5;
                }
                Boolean bool6 = protoBuilder.is_video_self_see;
                if (bool6 != null) {
                    music.isVideoSelfSee = bool6;
                }
                String str12 = protoBuilder.owner_handle;
                if (str12 != null) {
                    music.ownerHandle = str12;
                }
                List<Position> list2 = protoBuilder.author_position;
                if (list2 != null) {
                    music.authorPosition = list2;
                }
                Boolean bool7 = protoBuilder.prevent_download;
                if (bool7 != null) {
                    music.preventDownload = bool7.booleanValue();
                }
                Integer num9 = protoBuilder.music_billboard_type;
                if (num9 != null) {
                    music.billboardType = num9.intValue();
                }
                BillboardWeeklyInfo billboardWeeklyInfo = protoBuilder.music_billboard_weekly_info;
                if (billboardWeeklyInfo != null) {
                    music.weeklyBillInfo = billboardWeeklyInfo;
                }
                CategoryCoverStruct categoryCoverStruct = protoBuilder.category_cover_info;
                if (categoryCoverStruct != null) {
                    music.categoryCover = categoryCoverStruct;
                }
                Boolean bool8 = protoBuilder.is_only_owner_use;
                if (bool8 != null) {
                    music.isOnlyOwnerUse = bool8;
                }
                Boolean bool9 = protoBuilder.is_video_not_recommend;
                if (bool9 != null) {
                    music.isVideoNotRecommend = bool9;
                }
                UrlModel urlModel10 = protoBuilder.strong_beat_url;
                if (urlModel10 != null) {
                    music.strongBeatUrl = urlModel10;
                }
                List<String> list3 = protoBuilder.unshelve_countries;
                if (list3 != null) {
                    music.unshelveCountries = list3;
                }
                Integer num10 = protoBuilder.prevent_item_download_status;
                if (num10 != null) {
                    music.preventItemDownloadStatus = num10;
                }
                List<ExternalMusicInfo> list4 = protoBuilder.external_song_info;
                if (list4 != null) {
                    music.mExternalMusicInfos = list4;
                }
                String str13 = protoBuilder.sec_uid;
                if (str13 != null) {
                    music.secUid = str13;
                }
                Integer num11 = protoBuilder.lyric_type;
                if (num11 != null) {
                    music.lrcType = num11.intValue();
                }
                String str14 = protoBuilder.lyric_url;
                if (str14 != null) {
                    music.lrcUrl = str14;
                }
                UrlModel urlModel11 = protoBuilder.avatar_thumb;
                if (urlModel11 != null) {
                    music.avatarThumb = urlModel11;
                }
                UrlModel urlModel12 = protoBuilder.avatar_medium;
                if (urlModel12 != null) {
                    music.avatarMedium = urlModel12;
                }
                UrlModel urlModel13 = protoBuilder.avatar_large;
                if (urlModel13 != null) {
                    music.avatarLarge = urlModel13;
                }
                Double d = protoBuilder.preview_start_time;
                if (d != null) {
                    music.previewStartTime = d.doubleValue();
                }
                Double d2 = protoBuilder.preview_end_time;
                if (d2 != null) {
                    music.previewEndTime = d2;
                }
                Long l3 = protoBuilder.cluster_id;
                if (l3 != null) {
                    music.clusterId = l3.longValue();
                }
                Boolean bool10 = protoBuilder.mute_share;
                if (bool10 != null) {
                    music.muteShare = bool10.booleanValue();
                }
                Boolean bool11 = protoBuilder.is_author_artist;
                if (bool11 != null) {
                    music.isArtistMusic = bool11.booleanValue();
                }
                Boolean bool12 = protoBuilder.is_pgc;
                if (bool12 != null) {
                    music.isPgc = bool12.booleanValue();
                }
                MatchedPGCSoundInfo matchedPGCSoundInfo = protoBuilder.matched_pgc_sound;
                if (matchedPGCSoundInfo != null) {
                    music.matchedPGCSoundInfo = matchedPGCSoundInfo;
                }
                MatchedSongStruct matchedSongStruct = protoBuilder.matched_song;
                if (matchedSongStruct != null) {
                    music.matchedSongStruct = matchedSongStruct;
                }
                MusicAnchorStruct musicAnchorStruct = protoBuilder.music_anchor;
                if (musicAnchorStruct != null) {
                    music.musicAnchor = musicAnchorStruct;
                }
                Integer num12 = protoBuilder.audition_duration;
                if (num12 != null) {
                    music.auditionDuration = num12.intValue();
                }
                Integer num13 = protoBuilder.shoot_duration;
                if (num13 != null) {
                    music.shootDuration = num13.intValue();
                }
                Integer num14 = protoBuilder.video_duration;
                if (num14 != null) {
                    music.videoDuration = num14.intValue();
                }
                SongStruct songStruct = protoBuilder.song;
                if (songStruct != null) {
                    music.song = songStruct;
                }
                List<User> list5 = protoBuilder.artist_user_infos;
                if (list5 != null) {
                    music.artistUserInfos = list5;
                }
                String str15 = protoBuilder.music_title;
                if (str15 != null) {
                    music.musicTitle = str15;
                }
                MusicImageBeatsStruct musicImageBeatsStruct = protoBuilder.music_image_beats;
                if (musicImageBeatsStruct != null) {
                    music.musicImageBeats = musicImageBeatsStruct;
                }
                Boolean bool13 = protoBuilder.is_exempt_for_reply;
                if (bool13 != null) {
                    music.isExemptForReply = bool13.booleanValue();
                }
                Integer num15 = protoBuilder.mask_cover;
                if (num15 != null) {
                    music.maskCover = num15.intValue();
                }
                String str16 = protoBuilder.pass_through;
                if (str16 != null) {
                    music.passThrough = str16;
                }
                Long l4 = protoBuilder.clip_material_id;
                if (l4 != null) {
                    music.clipMaterialId = l4.longValue();
                }
                Long l5 = protoBuilder.clip_id;
                if (l5 != null) {
                    music.clipId = l5.longValue();
                }
                Long l6 = protoBuilder.material_use_count;
                if (l6 != null) {
                    music.materialUseCount = l6.longValue();
                }
                Boolean bool14 = protoBuilder.show_origin_clip;
                if (bool14 != null) {
                    music.showOriginClip = bool14.booleanValue();
                }
                Integer num16 = protoBuilder.material_source;
                if (num16 != null) {
                    music.materialSource = num16.intValue();
                }
                return music;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Music music) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, id(music));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 2, id_str(music));
        protoAdapter2.encodeWithTag(protoWriter, 3, title(music));
        protoAdapter2.encodeWithTag(protoWriter, 4, author(music));
        protoAdapter2.encodeWithTag(protoWriter, 5, album(music));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 6, cover_hd(music));
        protoAdapter3.encodeWithTag(protoWriter, 7, cover_large(music));
        protoAdapter3.encodeWithTag(protoWriter, 8, cover_medium(music));
        protoAdapter3.encodeWithTag(protoWriter, 9, cover_thumb(music));
        protoAdapter3.encodeWithTag(protoWriter, 10, play_url(music));
        protoAdapter2.encodeWithTag(protoWriter, 11, schema_url(music));
        ProtoAdapter<Integer> protoAdapter4 = ProtoAdapter.INT32;
        protoAdapter4.encodeWithTag(protoWriter, 12, source_platform(music));
        protoAdapter4.encodeWithTag(protoWriter, 13, start_time(music));
        protoAdapter4.encodeWithTag(protoWriter, 14, end_time(music));
        protoAdapter4.encodeWithTag(protoWriter, 15, duration(music));
        protoAdapter2.encodeWithTag(protoWriter, 16, extra(music));
        protoAdapter4.encodeWithTag(protoWriter, 17, user_count(music));
        ProtoAdapter<Position> protoAdapter5 = Position.ADAPTER;
        protoAdapter5.asRepeated().encodeWithTag(protoWriter, 18, position(music));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 19, share_info(music));
        protoAdapter4.encodeWithTag(protoWriter, 20, collect_stat(music));
        protoAdapter4.encodeWithTag(protoWriter, 21, status(music));
        protoAdapter2.encodeWithTag(protoWriter, 22, offline_desc(music));
        protoAdapter3.encodeWithTag(protoWriter, 23, effects_data(music));
        protoAdapter2.encodeWithTag(protoWriter, 24, owner_id(music));
        protoAdapter2.encodeWithTag(protoWriter, 25, owner_nickname(music));
        protoAdapter2.encodeWithTag(protoWriter, 26, use_count_desc(music));
        protoAdapter3.encodeWithTag(protoWriter, 27, audio_track(music));
        protoAdapter3.encodeWithTag(protoWriter, 28, bodydance_url(music));
        ProtoAdapter<Challenge> protoAdapter6 = Challenge.ADAPTER;
        protoAdapter6.encodeWithTag(protoWriter, 29, bodydance_challenge(music));
        ProtoAdapter<Boolean> protoAdapter7 = ProtoAdapter.BOOL;
        protoAdapter7.encodeWithTag(protoWriter, 30, is_original(music));
        protoAdapter6.encodeWithTag(protoWriter, 31, challenge(music));
        protoAdapter4.encodeWithTag(protoWriter, 32, billboard_rank(music));
        protoAdapter2.encodeWithTag(protoWriter, 33, mid(music));
        protoAdapter3.encodeWithTag(protoWriter, 34, bodydance_challenge_id(music));
        protoAdapter.encodeWithTag(protoWriter, 35, binded_challenge_id(music));
        protoAdapter7.encodeWithTag(protoWriter, 36, redirect(music));
        protoAdapter7.encodeWithTag(protoWriter, 37, is_restricted(music));
        protoAdapter7.encodeWithTag(protoWriter, 38, author_deleted(music));
        protoAdapter7.encodeWithTag(protoWriter, 39, is_del_video(music));
        protoAdapter7.encodeWithTag(protoWriter, 40, is_video_self_see(music));
        protoAdapter2.encodeWithTag(protoWriter, 41, owner_handle(music));
        protoAdapter5.asRepeated().encodeWithTag(protoWriter, 42, author_position(music));
        protoAdapter7.encodeWithTag(protoWriter, 43, prevent_download(music));
        protoAdapter4.encodeWithTag(protoWriter, 44, music_billboard_type(music));
        BillboardWeeklyInfo.ADAPTER.encodeWithTag(protoWriter, 45, music_billboard_weekly_info(music));
        CategoryCoverStruct.ADAPTER.encodeWithTag(protoWriter, 46, category_cover_info(music));
        protoAdapter7.encodeWithTag(protoWriter, 47, is_only_owner_use(music));
        protoAdapter7.encodeWithTag(protoWriter, 48, is_video_not_recommend(music));
        protoAdapter3.encodeWithTag(protoWriter, 49, strong_beat_url(music));
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 50, unshelve_countries(music));
        protoAdapter4.encodeWithTag(protoWriter, 51, prevent_item_download_status(music));
        ExternalMusicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 52, external_song_info(music));
        protoAdapter2.encodeWithTag(protoWriter, 53, sec_uid(music));
        protoAdapter4.encodeWithTag(protoWriter, 54, lyric_type(music));
        protoAdapter2.encodeWithTag(protoWriter, 55, lyric_url(music));
        protoAdapter3.encodeWithTag(protoWriter, 56, avatar_thumb(music));
        protoAdapter3.encodeWithTag(protoWriter, 57, avatar_medium(music));
        protoAdapter3.encodeWithTag(protoWriter, 58, avatar_large(music));
        ProtoAdapter<Double> protoAdapter8 = ProtoAdapter.DOUBLE;
        protoAdapter8.encodeWithTag(protoWriter, 59, preview_start_time(music));
        protoAdapter8.encodeWithTag(protoWriter, 60, preview_end_time(music));
        protoAdapter.encodeWithTag(protoWriter, 61, cluster_id(music));
        protoAdapter7.encodeWithTag(protoWriter, 62, mute_share(music));
        protoAdapter7.encodeWithTag(protoWriter, 63, is_author_artist(music));
        protoAdapter7.encodeWithTag(protoWriter, 64, is_pgc(music));
        MatchedPGCSoundInfo.ADAPTER.encodeWithTag(protoWriter, 65, matched_pgc_sound(music));
        MatchedSongStruct.ADAPTER.encodeWithTag(protoWriter, 66, matched_song(music));
        MusicAnchorStruct.ADAPTER.encodeWithTag(protoWriter, 67, music_anchor(music));
        protoAdapter4.encodeWithTag(protoWriter, 68, audition_duration(music));
        protoAdapter4.encodeWithTag(protoWriter, 69, shoot_duration(music));
        protoAdapter4.encodeWithTag(protoWriter, 70, video_duration(music));
        SongStruct.ADAPTER.encodeWithTag(protoWriter, 99, song(music));
        User.ADAPTER.asRepeated().encodeWithTag(protoWriter, 100, artist_user_infos(music));
        protoAdapter2.encodeWithTag(protoWriter, 101, music_title(music));
        MusicImageBeatsStruct.ADAPTER.encodeWithTag(protoWriter, 102, music_image_beats(music));
        protoAdapter7.encodeWithTag(protoWriter, 103, is_exempt_for_reply(music));
        protoAdapter4.encodeWithTag(protoWriter, 104, mask_cover(music));
        protoAdapter2.encodeWithTag(protoWriter, 105, pass_through(music));
        protoAdapter.encodeWithTag(protoWriter, 106, clip_material_id(music));
        protoAdapter.encodeWithTag(protoWriter, 107, clip_id(music));
        protoAdapter.encodeWithTag(protoWriter, 108, material_use_count(music));
        protoAdapter7.encodeWithTag(protoWriter, 109, show_origin_clip(music));
        protoAdapter4.encodeWithTag(protoWriter, 120, material_source(music));
    }
}
