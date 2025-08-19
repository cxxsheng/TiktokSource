package com.ss.android.ugc.aweme.shortvideo;

import X.InterfaceC1357850lKW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.ugc.aweme.ChorusStructV3;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public class AVMusic implements Serializable, Cloneable, InterfaceC1357850lKW {

    @SerializedName("album")
    public String album;

    @SerializedName("audio_track")
    public UrlModel audioTrack;

    @SerializedName("audition_duration")
    public int auditionDuration;

    @SerializedName("author")
    public String authorName;

    @SerializedName("binded_challenge_id")
    public String bindChallengeId;

    @SerializedName("category_id")
    public String categoryID;

    @SerializedName("challenge")
    public AVChallenge challenge;

    @SerializedName("chorus")
    public List<ChorusStructV3> chorus;

    @SerializedName("climax")
    public AVClimaxClip climaxClip;

    @SerializedName("collected")
    public boolean collected;

    @SerializedName("come_from_for_mod")
    public int comeFromForMod;

    @SerializedName("cover_hd")
    public UrlModel coverHd;

    @SerializedName("cover_large")
    public UrlModel coverLarge;

    @SerializedName("cover_medium")
    public UrlModel coverMedium;

    @SerializedName("cover_thumb")
    public UrlModel coverThumb;

    @SerializedName("dmv_auto_show")
    public boolean dmvAutoShow;

    @SerializedName("duration")
    public int duration;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("id")
    public long id;

    @SerializedName("is_adv_editor_music")
    public boolean isAdvEditorMusic;

    @SerializedName("is_commerce_music")
    public boolean isCommerceMusic;

    @SerializedName("is_mv_theme_music")
    public boolean isMvThemeMusic;

    @SerializedName("is_original_sound")
    public boolean isOriginalSound;

    @SerializedName("is_pgc")
    public boolean isPgc;

    @SerializedName("is_template_music")
    public boolean isTemplateMusic;

    @SerializedName("karaoke")
    public KtvMusic ktvMusic;

    @SerializedName("album_id")
    public long localAlbumID;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("lyric_type")
    public int lrcType;

    @SerializedName("lyric_url")
    public String lrcUrl;

    @SerializedName("mask_cover")
    public int maskCover;

    @SerializedName("matched_pgc_sound")
    public MatchedPGCSoundInfo matchedPGCSoundInfo;

    @SerializedName("id_str")
    public String mid;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String musicName;

    @SerializedName("music_priority")
    public int musicPriority;

    @SerializedName("status")
    public int musicStatus;

    @SerializedName("music_trim_state")
    public MusicTrimState musicTrimState;

    @SerializedName("music_type")
    public int musicType;

    @SerializedName("music_wave_data")
    public float[] musicWaveData;

    @SerializedName("needSetCookie")
    public boolean needSetCookie;

    @SerializedName("offline_desc")
    public String offlineDesc;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("play_url")
    public UrlModel playUrl;

    @SerializedName("prevent_download")
    public boolean preventDownload;

    @SerializedName("preview_start_time")
    public double previewStartTime;

    @SerializedName("redirect")
    public boolean redirect;

    @SerializedName("search_key_words")
    public String searchKeyWords;

    @SerializedName("shoot_duration")
    public int shootDuration;

    @SerializedName("song_id")
    public String songId;

    @SerializedName("source_platform")
    public int source;

    @SerializedName("strong_beat_url")
    public UrlModel strongBeatUrl;

    @SerializedName("video_duration")
    public int videoDuration;

    @SerializedName("stick_point_music_alg")
    public StickPointMusicAlg stickPointMusicAlg = new StickPointMusicAlg();

    @SerializedName("is_force_use_downloader")
    public boolean isForceUseDownloader = false;

    public float getPreviewStartTime() {
        return (float) this.previewStartTime;
    }

    public String getAlbum() {
        return this.album;
    }

    public int getAuditionDuration() {
        return this.auditionDuration;
    }

    public String getCategoryID() {
        return this.categoryID;
    }

    public List<ChorusStructV3> getChorus() {
        return this.chorus;
    }

    public AVClimaxClip getClimaxClip() {
        return this.climaxClip;
    }

    public int getComeFromForMod() {
        return this.comeFromForMod;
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

    public int getDuration() {
        return this.duration;
    }

    public long getId() {
        return this.id;
    }

    public KtvMusic getKtvMusic() {
        return this.ktvMusic;
    }

    public long getLocalAlbumID() {
        return this.localAlbumID;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public int getLrcType() {
        return this.lrcType;
    }

    public String getLrcUrl() {
        return this.lrcUrl;
    }

    public int getMaskCover() {
        return this.maskCover;
    }

    public String getMid() {
        return this.mid;
    }

    @Override // X.InterfaceC1357850lKW
    public String getMusicId() {
        return this.mid;
    }

    public String getMusicName() {
        return this.musicName;
    }

    public int getMusicPriority() {
        return this.musicPriority;
    }

    public int getMusicStatus() {
        return this.musicStatus;
    }

    public MusicTrimState getMusicTrimState() {
        return this.musicTrimState;
    }

    public int getMusicType() {
        return this.musicType;
    }

    public float[] getMusicWaveData() {
        return this.musicWaveData;
    }

    public String getName() {
        return this.musicName;
    }

    public String getOfflineDesc() {
        return this.offlineDesc;
    }

    public String getPath() {
        return this.path;
    }

    public UrlModel getPlayUrl() {
        return this.playUrl;
    }

    public String getSearchKeyWords() {
        return this.searchKeyWords;
    }

    public int getShootDuration() {
        return this.shootDuration;
    }

    public String getSinger() {
        return this.authorName;
    }

    public String getSongId() {
        return this.songId;
    }

    public StickPointMusicAlg getStickPointMusicAlg() {
        return this.stickPointMusicAlg;
    }

    @Override // X.InterfaceC1357850lKW
    public UrlModel getStrongBeatUrl() {
        return this.strongBeatUrl;
    }

    public boolean isCollected() {
        return this.collected;
    }

    public boolean isCommerceMusic() {
        return this.isCommerceMusic;
    }

    public boolean isForceUseDownloader() {
        return this.isForceUseDownloader;
    }

    public boolean isMvThemeMusic() {
        return this.isMvThemeMusic;
    }

    public boolean isNeedSetCookie() {
        return this.needSetCookie;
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

    public int getPresenterDuration() {
        int i = this.shootDuration;
        if (i > 0) {
            return i;
        }
        return this.duration;
    }

    public int getRealAuditionDuration() {
        int i = this.auditionDuration;
        if (i > 0) {
            return i;
        }
        return getPresenterDuration();
    }

    public boolean isLocalMusic() {
        if (this.musicType == MusicModel.MusicType.LOCAL.ordinal()) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AVMusic m967clone() {
        try {
            return (AVMusic) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.avm1", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public String getPicBig() {
        UrlModel urlModel = this.coverLarge;
        if (urlModel != null && urlModel.getUrlList() != null && !this.coverLarge.getUrlList().isEmpty()) {
            return this.coverLarge.getUrlList().get(0);
        }
        return null;
    }

    public String getPicMedium() {
        UrlModel urlModel = this.coverMedium;
        if (urlModel != null && urlModel.getUrlList() != null && !this.coverMedium.getUrlList().isEmpty()) {
            return this.coverMedium.getUrlList().get(0);
        }
        return null;
    }

    public String getPicSmall() {
        UrlModel urlModel = this.coverThumb;
        if (urlModel != null && urlModel.getUrlList() != null && !this.coverThumb.getUrlList().isEmpty()) {
            return this.coverThumb.getUrlList().get(0);
        }
        return null;
    }

    public AVMusic copy() {
        AVMusic aVMusic = new AVMusic();
        aVMusic.id = this.id;
        aVMusic.mid = this.mid;
        aVMusic.isCommerceMusic = this.isCommerceMusic;
        aVMusic.isOriginalSound = this.isOriginalSound;
        aVMusic.album = this.album;
        aVMusic.musicName = this.musicName;
        aVMusic.coverHd = this.coverHd;
        aVMusic.coverLarge = this.coverLarge;
        aVMusic.coverMedium = this.coverMedium;
        aVMusic.coverThumb = this.coverThumb;
        aVMusic.playUrl = this.playUrl;
        aVMusic.authorName = this.authorName;
        aVMusic.source = this.source;
        aVMusic.duration = this.duration;
        aVMusic.auditionDuration = this.auditionDuration;
        aVMusic.shootDuration = this.shootDuration;
        aVMusic.videoDuration = this.videoDuration;
        aVMusic.extra = this.extra;
        aVMusic.musicStatus = this.musicStatus;
        aVMusic.offlineDesc = this.offlineDesc;
        aVMusic.path = this.path;
        aVMusic.audioTrack = this.audioTrack;
        aVMusic.musicType = this.musicType;
        aVMusic.localAlbumID = this.localAlbumID;
        aVMusic.matchedPGCSoundInfo = this.matchedPGCSoundInfo;
        aVMusic.bindChallengeId = this.bindChallengeId;
        aVMusic.challenge = this.challenge;
        aVMusic.strongBeatUrl = this.strongBeatUrl;
        aVMusic.lrcUrl = this.lrcUrl;
        aVMusic.previewStartTime = this.previewStartTime;
        aVMusic.chorus = this.chorus;
        aVMusic.lrcType = this.lrcType;
        aVMusic.preventDownload = this.preventDownload;
        aVMusic.musicWaveData = this.musicWaveData;
        aVMusic.isMvThemeMusic = this.isMvThemeMusic;
        aVMusic.logPb = this.logPb;
        aVMusic.comeFromForMod = this.comeFromForMod;
        aVMusic.categoryID = this.categoryID;
        aVMusic.redirect = this.redirect;
        aVMusic.searchKeyWords = this.searchKeyWords;
        aVMusic.songId = this.songId;
        aVMusic.stickPointMusicAlg = this.stickPointMusicAlg;
        aVMusic.musicPriority = this.musicPriority;
        aVMusic.dmvAutoShow = this.dmvAutoShow;
        aVMusic.collected = this.collected;
        aVMusic.needSetCookie = this.needSetCookie;
        aVMusic.isForceUseDownloader = this.isForceUseDownloader;
        aVMusic.climaxClip = this.climaxClip;
        aVMusic.isPgc = this.isPgc;
        aVMusic.ktvMusic = this.ktvMusic;
        aVMusic.musicTrimState = this.musicTrimState;
        aVMusic.maskCover = this.maskCover;
        return aVMusic;
    }

    public void setCategoryID(String str) {
        this.categoryID = str;
    }

    public void setChorus(List<ChorusStructV3> list) {
        this.chorus = list;
    }

    public void setClimaxClip(AVClimaxClip aVClimaxClip) {
        this.climaxClip = aVClimaxClip;
    }

    public void setCollected(boolean z) {
        this.collected = z;
    }

    public void setComeFromForMod(int i) {
        this.comeFromForMod = i;
    }

    public void setCommerceMusic(boolean z) {
        this.isCommerceMusic = z;
    }

    public void setDmvAutoShow(boolean z) {
        this.dmvAutoShow = z;
    }

    public void setForceUseDownloader(boolean z) {
        this.isForceUseDownloader = z;
    }

    public void setKtvMusic(KtvMusic ktvMusic) {
        this.ktvMusic = ktvMusic;
    }

    public void setLocalAlbumID(long j) {
        this.localAlbumID = j;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setLrcType(int i) {
        this.lrcType = i;
    }

    public void setLrcUrl(String str) {
        this.lrcUrl = str;
    }

    public void setMaskCover(int i) {
        this.maskCover = i;
    }

    public void setMusicId(String str) {
        this.mid = str;
    }

    @Override // X.InterfaceC1357850lKW
    public void setMusicPriority(int i) {
        this.musicPriority = i;
    }

    public void setMusicTrimState(MusicTrimState musicTrimState) {
        this.musicTrimState = musicTrimState;
    }

    public void setMusicWaveData(float[] fArr) {
        this.musicWaveData = fArr;
    }

    public void setMvThemeMusic(boolean z) {
        this.isMvThemeMusic = z;
    }

    public void setNeedSetCookie(boolean z) {
        this.needSetCookie = z;
    }

    public void setOriginalSound(boolean z) {
        this.isOriginalSound = z;
    }

    public void setPgc(boolean z) {
        this.isPgc = z;
    }

    public void setPreventDownload(boolean z) {
        this.preventDownload = z;
    }

    public void setPreviewStartTime(float f) {
        this.previewStartTime = f;
    }

    public void setRedirect(boolean z) {
        this.redirect = z;
    }

    public void setSearchKeyWords(String str) {
        this.searchKeyWords = str;
    }

    public void setSongId(String str) {
        this.songId = str;
    }

    public void setStickPointMusicAlg(StickPointMusicAlg stickPointMusicAlg) {
        this.stickPointMusicAlg = stickPointMusicAlg;
    }

    public void setStrongBeatUrl(UrlModel urlModel) {
        this.strongBeatUrl = urlModel;
    }
}
