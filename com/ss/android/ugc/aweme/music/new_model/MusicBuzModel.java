package com.ss.android.ugc.aweme.music.new_model;

import X.C0G0D;
import X.C2259771DQe;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicBuzModel implements Serializable {
    public static final C2259771DQe Companion = new C2259771DQe();
    public String addType;
    public Integer channelId;
    public int comeFrom;
    public Integer curPlayTime;
    public String docId;
    public boolean fromLynx;
    public boolean isAdvEditorMusic;
    public boolean isGenericTemplateMusic;
    public boolean isMvThemeMusic;
    public String listItemId;
    public long localAlbumID;
    public String localPath;
    public LogPbBean logPb;
    public String logPbStr;
    public Music music;
    public MusicTrimState musicTrimState;
    public AVMusicWaveBean musicWaveBean;
    public String searchEnterFrom;
    public StickPointMusicAlg stickPointMusicAlg;
    public String tokenType;
    public boolean unSafeData;
    public Integer version;
    public CollectionType collectionType = CollectionType.NOT_COLLECTED;
    public From from = From.UNKNOWN;
    public String searchKeyWords = "";
    public String categoryID = "";
    public MusicType musicType = MusicType.ONLINE;

    @JvmStatic
    public static final MusicBuzModel cover2MusicBuzModel(Music music) {
        Companion.getClass();
        return C2259771DQe.LIZ(music);
    }

    @JvmStatic
    public static final MusicBuzModel cover2MusicBuzModel(MusicBuzModel musicBuzModel, Music music) {
        Companion.getClass();
        C2259771DQe.LIZJ(musicBuzModel, music);
        return musicBuzModel;
    }

    @Deprecated(message = "后面不要新建MusicModel了")
    @JvmStatic
    public static final MusicBuzModel cover2MusicBuzModel(MusicModel musicModel) {
        Companion.getClass();
        return C2259771DQe.LIZIZ(musicModel);
    }

    @JvmStatic
    public static final ArrayList<MusicBuzModel> cover2MusicBuzModelList(List<? extends Music> list) {
        Companion.getClass();
        return C2259771DQe.LIZLLL(list);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class CollectionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CollectionType[] $VALUES;
        public static final CollectionType COLLECTED;
        public static final CollectionType NOT_COLLECTED;
        public final int value;

        public static EnumEntries<CollectionType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CollectionType[] values() {
            return (CollectionType[]) $VALUES.clone();
        }

        static {
            CollectionType collectionType = new CollectionType("NOT_COLLECTED", 0, 0);
            NOT_COLLECTED = collectionType;
            CollectionType collectionType2 = new CollectionType("COLLECTED", 1, 1);
            COLLECTED = collectionType2;
            CollectionType[] collectionTypeArr = {collectionType, collectionType2};
            $VALUES = collectionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(collectionTypeArr);
        }

        public static CollectionType valueOf(String str) {
            return (CollectionType) Enum.valueOf(CollectionType.class, str);
        }

        public CollectionType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getAddType() {
        return this.addType;
    }

    public final String getCategoryID() {
        return this.categoryID;
    }

    public final Integer getChannelId() {
        return this.channelId;
    }

    public final CollectionType getCollectionType() {
        return this.collectionType;
    }

    public final int getComeFrom() {
        return this.comeFrom;
    }

    public final Integer getCurPlayTime() {
        return this.curPlayTime;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final From getFrom() {
        return this.from;
    }

    public final boolean getFromLynx() {
        return this.fromLynx;
    }

    public final String getListItemId() {
        return this.listItemId;
    }

    public final long getLocalAlbumID() {
        return this.localAlbumID;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getLogPbStr() {
        return this.logPbStr;
    }

    public final MusicTrimState getMusicTrimState() {
        return this.musicTrimState;
    }

    public final MusicType getMusicType() {
        return this.musicType;
    }

    public final AVMusicWaveBean getMusicWaveBean() {
        return this.musicWaveBean;
    }

    public final String getSearchEnterFrom() {
        return this.searchEnterFrom;
    }

    public final String getSearchKeyWords() {
        return this.searchKeyWords;
    }

    public final StickPointMusicAlg getStickPointMusicAlg() {
        return this.stickPointMusicAlg;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final boolean getUnSafeData() {
        return this.unSafeData;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public final boolean isAdvEditorMusic() {
        return this.isAdvEditorMusic;
    }

    public final boolean isGenericTemplateMusic() {
        return this.isGenericTemplateMusic;
    }

    public final boolean isMvThemeMusic() {
        return this.isMvThemeMusic;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MusicType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MusicType[] $VALUES;
        public static final MusicType BAIDU;
        public static final MusicType LOCAL;
        public static final MusicType ONLINE;

        public static EnumEntries<MusicType> getEntries() {
            return $ENTRIES;
        }

        public static MusicType[] values() {
            return (MusicType[]) $VALUES.clone();
        }

        static {
            MusicType musicType = new MusicType("LOCAL", 0);
            LOCAL = musicType;
            MusicType musicType2 = new MusicType("ONLINE", 1);
            ONLINE = musicType2;
            MusicType musicType3 = new MusicType("BAIDU", 2);
            BAIDU = musicType3;
            MusicType[] musicTypeArr = {musicType, musicType2, musicType3};
            $VALUES = musicTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(musicTypeArr);
        }

        public static MusicType valueOf(String str) {
            return (MusicType) Enum.valueOf(MusicType.class, str);
        }

        public MusicType(String str, int i) {
        }
    }

    public final int getDuration() {
        return getMusic().getDuration() * 1000;
    }

    public final Music getMusic() {
        Music music = this.music;
        if (music != null) {
            return music;
        }
        Intrinsics.throwUninitializedPropertyAccessException("music");
        return null;
    }

    public final int getVideoDuration() {
        return getMusic().getVideoDuration() * 1000;
    }

    public final boolean isLocalMusic() {
        if (this.musicType == MusicType.LOCAL) {
            return true;
        }
        return false;
    }

    public final boolean isOnlineMusic() {
        if (this.musicType == MusicType.ONLINE) {
            return true;
        }
        return false;
    }

    public final int getPresenterDuration() {
        int duration;
        if (getMusic().getShootDuration() > 0) {
            duration = getMusic().getShootDuration();
        } else {
            duration = getMusic().getDuration();
        }
        return duration * 1000;
    }

    public final int getRealAuditionDuration() {
        if (getMusic().getAuditionDuration() > 0) {
            return getMusic().getAuditionDuration() * 1000;
        }
        return getPresenterDuration();
    }

    @JvmStatic
    public static final MusicBuzModel mock() {
        Companion.getClass();
        MusicBuzModel musicBuzModel = new MusicBuzModel();
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), "{\"album\":\"\",\"audition_duration\":24,\"author\":\"F*yy\",\"avatar_large\":{\"height\":720,\"data_size\":0,\"uri\":\"1080x1080/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2\",\"url_list\":[\"https://p29.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_1080x1080.webp?from\\u003d889713528\",\"https://p26.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_1080x1080.webp?from\\u003d889713528\",\"https://p6.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_1080x1080.webp?from\\u003d889713528\",\"https://p29.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_1080x1080.jpeg?from\\u003d889713528\"],\"width\":720},\"avatar_medium\":{\"height\":720,\"data_size\":0,\"uri\":\"720x720/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2\",\"url_list\":[\"https://p1.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_720x720.webp?from\\u003d889713528\",\"https://p26.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_720x720.webp?from\\u003d889713528\",\"https://p3.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_720x720.webp?from\\u003d889713528\",\"https://p1.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_720x720.jpeg?from\\u003d889713528\"],\"width\":720},\"avatar_thumb\":{\"height\":720,\"data_size\":0,\"uri\":\"100x100/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2\",\"url_list\":[\"https://p3.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_100x100.webp?from\\u003d889713528\",\"https://p29.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_100x100.webp?from\\u003d889713528\",\"https://p9.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_100x100.webp?from\\u003d889713528\",\"https://p3.douyinpic.com/img/tos-cn-i-0813/49d9c6b1d5c44dd1bda6f5d71b3f6ce2~c5_100x100.jpeg?from\\u003d889713528\"],\"width\":720},\"billboard_rank\":0,\"music_billboard_type\":0,\"binded_challenge_id\":0,\"can_background_play\":true,\"cluster_id\":0,\"collect_stat\":1,\"cover_hd\":{\"height\":720,\"data_size\":0,\"uri\":\"ies-music/storm_cover_fd71b2df32187f306577233538336a62\",\"url_list\":[\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~1080x1080.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003diGLlUg8SIbm4jPH6vLAYvVF0Iq4%3D\",\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~1080x1080.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003diGLlUg8SIbm4jPH6vLAYvVF0Iq4%3D\"],\"width\":720},\"cover_large\":{\"height\":720,\"data_size\":0,\"uri\":\"ies-music/storm_cover_fd71b2df32187f306577233538336a62\",\"url_list\":[\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~720x720.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003dGGMA55A4Y%2FOgu2vMqz9oD8Ryyuc%3D\",\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~720x720.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003dGGMA55A4Y%2FOgu2vMqz9oD8Ryyuc%3D\"],\"width\":720},\"cover_medium\":{\"height\":720,\"data_size\":0,\"uri\":\"ies-music/storm_cover_fd71b2df32187f306577233538336a62\",\"url_list\":[\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~200x200.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003d1bkQ8ka35GUSFwiChXFNLxo6BKI%3D\",\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~200x200.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003d1bkQ8ka35GUSFwiChXFNLxo6BKI%3D\"],\"width\":720},\"cover_thumb\":{\"height\":720,\"data_size\":0,\"uri\":\"ies-music/storm_cover_fd71b2df32187f306577233538336a62\",\"url_list\":[\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~100x100.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003ddhnTcoQBWGIbjvxOXaBY2jcDw8Q%3D\",\"https://p9-dy-cdn.byteimg.com/ies-music/storm_cover_fd71b2df32187f306577233538336a62~100x100.webp?x-expires\\u003d1611578145\\u0026x-signature\\u003ddhnTcoQBWGIbjvxOXaBY2jcDw8Q%3D\"],\"width\":720},\"dmv_auto_show\":false,\"duration\":24,\"end_time\":0,\"extra\":\"{\\\"schedule_search_time\\\":0,\\\"music_label_id\\\":1194,\\\"aggregate_exempt_conf\\\":[],\\\"reviewed\\\":1,\\\"review_unshelve_reason\\\":0,\\\"beats\\\":{\\\"audio_effect_onset\\\":\\\"https://sf3-cdn-tos.douyinstatic.com/obj/ies-music/strong_beat/v3/1672829625472003\\\",\\\"beats_tracker\\\":\\\"https://sf3-cdn-tos.douyinstatic.com/obj/ies-music/strong_beat/v3/1672829631446019\\\",\\\"energy_trace\\\":\\\"https://sf3-cdn-tos.douyinstatic.com/obj/ies-music/strong_beat/v3/1672829625440268\\\",\\\"merged_beats\\\":\\\"https://sf3-cdn-tos.douyinstatic.com/obj/ies-music/strong_beat/v3/1672829631567884\\\"},\\\"douyin_beats_info\\\":{},\\\"hotsoon_review_time\\\":-1,\\\"has_edited\\\":0}\",\"id\":6851793964522014728,\"is_author_artist\":false,\"author_deleted\":false,\"is_commerce_music\":false,\"is_del_video\":false,\"isForceUseDownloader\":false,\"is_matched_metadata\":false,\"is_original\":true,\"is_original_sound\":false,\"is_pgc\":true,\"is_restricted\":false,\"vcd_not_auth\":false,\"is_video_self_see\":false,\"lyric_type\":10,\"lyric_url\":\"https://sf-tk-sg.ibytedtos.com/obj/tiktok-obj/lyric/lyric_data/6896730490800179202.json\",\"external_song_info\":[],\"artists\":[],\"id_str\":\"6851793964522014728\",\"title\":\"万有引力\",\"status\":1,\"mute_share\":false,\"is_audio_url_with_cookie\":false,\"offline_desc\":\"\",\"owner_follow_status\":0,\"owner_handle\":\"\",\"owner_id\":\"2383342716068160\",\"owner_nickname\":\"\",\"play_url\":{\"height\":720,\"data_size\":0,\"uri\":\"https://sf3-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tt-obj/06187d688bba7e1d72dc3f69821bbd29.mp3\",\"url_key\":\"6851793964522014728\",\"url_list\":[\"https://sf3-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tt-obj/06187d688bba7e1d72dc3f69821bbd29.mp3\",\"https://sf6-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tt-obj/06187d688bba7e1d72dc3f69821bbd29.mp3\"],\"width\":720},\"prevent_download\":false,\"prevent_item_download_status\":0,\"preview_end_time\":0.0,\"preview_start_time\":0.0,\"redirect\":false,\"related_musics\":[],\"sec_uid\":\"MS4wLjABAAAAq3NjFgkZx9YyVs-naXKs8muXW3mpNC6LtG27Ppbal_hckVBmIjQGjT-a-OTirEA7\",\"shoot_duration\":24,\"source_platform\":25,\"start_time\":0,\"user_count\":0}", (Class<Object>) Music.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        musicBuzModel.setMusic((Music) objFromJson);
        return musicBuzModel;
    }

    public final boolean isPlayUrlValid() {
        if (getMusic().getPlayUrl() == null) {
            return false;
        }
        UrlModel playUrl = getMusic().getPlayUrl();
        Intrinsics.checkNotNull(playUrl);
        if (TextUtils.isEmpty(playUrl.getUri())) {
            return false;
        }
        UrlModel playUrl2 = getMusic().getPlayUrl();
        Intrinsics.checkNotNull(playUrl2);
        if (playUrl2.getUrlList() != null) {
            UrlModel playUrl3 = getMusic().getPlayUrl();
            Intrinsics.checkNotNull(playUrl3);
            if (!C0G0D.LIZIZ(playUrl3.getUrlList()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        String str = this.addType;
        int iIntValue = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        int i3 = 1231;
        if (this.unSafeData) {
            i = 1231;
        } else {
            i = 1237;
        }
        int iHashCode7 = (((((i2 + i) * 31) + getMusic().hashCode()) * 31) + this.collectionType.hashCode()) * 31;
        String str2 = this.localPath;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (iHashCode7 + iHashCode2) * 31;
        AVMusicWaveBean aVMusicWaveBean = this.musicWaveBean;
        if (aVMusicWaveBean != null) {
            iHashCode3 = aVMusicWaveBean.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i5 = (i4 + iHashCode3) * 31;
        if (!this.isMvThemeMusic) {
            i3 = 1237;
        }
        int i6 = (i5 + i3) * 31;
        LogPbBean logPbBean = this.logPb;
        if (logPbBean != null) {
            iHashCode4 = logPbBean.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int iHashCode8 = (((((((i6 + iHashCode4) * 31) + this.comeFrom) * 31) + this.searchKeyWords.hashCode()) * 31) + this.categoryID.hashCode()) * 31;
        StickPointMusicAlg stickPointMusicAlg = this.stickPointMusicAlg;
        if (stickPointMusicAlg != null) {
            iHashCode5 = stickPointMusicAlg.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i7 = (iHashCode8 + iHashCode5) * 31;
        MusicType musicType = this.musicType;
        if (musicType != null) {
            iHashCode6 = musicType.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i8 = (i7 + iHashCode6) * 31;
        Integer num = this.version;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return i8 + iIntValue;
    }

    public final void setAddType(String str) {
        this.addType = str;
    }

    public final void setAdvEditorMusic(boolean z) {
        this.isAdvEditorMusic = z;
    }

    public final void setChannelId(Integer num) {
        this.channelId = num;
    }

    public final void setComeFrom(int i) {
        this.comeFrom = i;
    }

    public final void setCurPlayTime(Integer num) {
        this.curPlayTime = num;
    }

    public final void setDocId(String str) {
        this.docId = str;
    }

    public final void setFromLynx(boolean z) {
        this.fromLynx = z;
    }

    public final void setGenericTemplateMusic(boolean z) {
        this.isGenericTemplateMusic = z;
    }

    public final void setListItemId(String str) {
        this.listItemId = str;
    }

    public final void setLocalAlbumID(long j) {
        this.localAlbumID = j;
    }

    public final void setLocalPath(String str) {
        this.localPath = str;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setLogPbStr(String str) {
        this.logPbStr = str;
    }

    public final void setMusicTrimState(MusicTrimState musicTrimState) {
        this.musicTrimState = musicTrimState;
    }

    public final void setMusicType(MusicType musicType) {
        this.musicType = musicType;
    }

    public final void setMusicWaveBean(AVMusicWaveBean aVMusicWaveBean) {
        this.musicWaveBean = aVMusicWaveBean;
    }

    public final void setMvThemeMusic(boolean z) {
        this.isMvThemeMusic = z;
    }

    public final void setSearchEnterFrom(String str) {
        this.searchEnterFrom = str;
    }

    public final void setStickPointMusicAlg(StickPointMusicAlg stickPointMusicAlg) {
        this.stickPointMusicAlg = stickPointMusicAlg;
    }

    public final void setTokenType(String str) {
        this.tokenType = str;
    }

    public final void setUnSafeData(boolean z) {
        this.unSafeData = z;
    }

    public final void setVersion(Integer num) {
        this.version = num;
    }

    public final void setCategoryID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryID = str;
    }

    public final void setCollectionType(CollectionType collectionType) {
        Intrinsics.checkNotNullParameter(collectionType, "<set-?>");
        this.collectionType = collectionType;
    }

    public final void setFrom(From from) {
        Intrinsics.checkNotNullParameter(from, "<set-?>");
        this.from = from;
    }

    public final void setMusic(Music music) {
        Intrinsics.checkNotNullParameter(music, "<set-?>");
        this.music = music;
    }

    public final void setSearchKeyWords(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchKeyWords = str;
    }

    public boolean equals(Object obj) {
        int iHashCode;
        int iHashCode2 = hashCode();
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode2 != iHashCode) {
            return false;
        }
        return true;
    }

    public final void setCollected(boolean z) {
        CollectionType collectionType;
        if (z) {
            collectionType = CollectionType.COLLECTED;
        } else {
            collectionType = CollectionType.NOT_COLLECTED;
        }
        this.collectionType = collectionType;
        getMusic().setCollectStatus(this.collectionType.getValue());
    }
}
