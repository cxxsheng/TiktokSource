package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class MusicModel implements Serializable {

    @SerializedName("bgm_clip_range")
    public MusicClipData bgmClipRange;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("come_from_for_mod")
    public int comeFromForMod;

    @SerializedName("disable_music_module")
    public Boolean disableMusicModule;

    @SerializedName("edit_music_from")
    public String editMusicFrom;

    @SerializedName("enable_music_loop")
    public boolean enableMusicLoop;

    @SerializedName("first_sticker_music_ids")
    public String firstStickerMusicIds;

    @SerializedName("hit_audio_range_change_test_in_image_album")
    public boolean hitAudioRangeChangeTestInImageAlbum;

    @SerializedName("hit_volume_change_test_in_image_album")
    public boolean hitVolumeChangeTestInImageAlbum;

    @SerializedName("import_music_id")
    public String importMusicId;

    @SerializedName("is_commerce_music")
    public boolean isCommerceMusic;

    @SerializedName("is_force_use_downloader")
    public boolean isForceUseDownloader;

    @SerializedName("is_mv_theme_music")
    public boolean isMvThemeMusic;

    @SerializedName("is_original_sound")
    public boolean isOriginalSound;

    @SerializedName("is_prop_page_music")
    public boolean isPropPageMusic;

    @SerializedName("is_recommend_clip")
    public boolean isRecommendClip;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("music")
    public Music music;

    @SerializedName("music_path")
    public String musicPath;

    @SerializedName("music_priority")
    public int musicPriority;

    @SerializedName("music_type")
    public int musicType;

    @SerializedName("music_volume")
    public double musicVolume;

    @SerializedName("music_wave_data")
    public List<Float> musicWaveData;

    @SerializedName("post_download")
    public Boolean postDownload;

    @SerializedName("search_key_words")
    public String searchKeyWords;

    @SerializedName("selected_from")
    public String selectedFrom;

    @SerializedName("similar_music_id")
    public String similarMusicId;

    @SerializedName("single_song_merged_music")
    public Music singleSongMergedMusic;

    @SerializedName("single_song_music")
    public Music singleSongMusic;

    @SerializedName("song_id")
    public String songId;

    @SerializedName("stick_point_music_alg")
    public StickPointMusicAlg stickPointMusicAlg;

    @SerializedName("upload_path")
    public String uploadPath;

    @SerializedName("use_music_before_edit")
    public boolean useMusicBeforeEdit;

    @SerializedName("use_whole_music")
    public boolean useWholeMusic;

    @SerializedName("voice_volume")
    public double voiceVolume;

    @SerializedName("voice_volume_disable")
    public boolean voiceVolumeDisable;

    public final MusicClipData getBgmClipRange() {
        return this.bgmClipRange;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final int getComeFromForMod() {
        return this.comeFromForMod;
    }

    public final Boolean getDisableMusicModule() {
        return this.disableMusicModule;
    }

    public final String getEditMusicFrom() {
        return this.editMusicFrom;
    }

    public final boolean getEnableMusicLoop() {
        return this.enableMusicLoop;
    }

    public final String getFirstStickerMusicIds() {
        return this.firstStickerMusicIds;
    }

    public final boolean getHitAudioRangeChangeTestInImageAlbum() {
        return this.hitAudioRangeChangeTestInImageAlbum;
    }

    public final boolean getHitVolumeChangeTestInImageAlbum() {
        return this.hitVolumeChangeTestInImageAlbum;
    }

    public final String getImportMusicId() {
        return this.importMusicId;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final String getMusicPath() {
        return this.musicPath;
    }

    public final int getMusicPriority() {
        return this.musicPriority;
    }

    public final int getMusicType() {
        return this.musicType;
    }

    public final double getMusicVolume() {
        return this.musicVolume;
    }

    public final List<Float> getMusicWaveData() {
        return this.musicWaveData;
    }

    public final Boolean getPostDownload() {
        return this.postDownload;
    }

    public final String getSearchKeyWords() {
        return this.searchKeyWords;
    }

    public final String getSelectedFrom() {
        return this.selectedFrom;
    }

    public final String getSimilarMusicId() {
        return this.similarMusicId;
    }

    public final Music getSingleSongMergedMusic() {
        return this.singleSongMergedMusic;
    }

    public final Music getSingleSongMusic() {
        return this.singleSongMusic;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final StickPointMusicAlg getStickPointMusicAlg() {
        return this.stickPointMusicAlg;
    }

    public final String getUploadPath() {
        return this.uploadPath;
    }

    public final boolean getUseMusicBeforeEdit() {
        return this.useMusicBeforeEdit;
    }

    public final boolean getUseWholeMusic() {
        return this.useWholeMusic;
    }

    public final double getVoiceVolume() {
        return this.voiceVolume;
    }

    public final boolean getVoiceVolumeDisable() {
        return this.voiceVolumeDisable;
    }

    public final boolean isCommerceMusic() {
        return this.isCommerceMusic;
    }

    public final boolean isForceUseDownloader() {
        return this.isForceUseDownloader;
    }

    public final boolean isMvThemeMusic() {
        return this.isMvThemeMusic;
    }

    public final boolean isOriginalSound() {
        return this.isOriginalSound;
    }

    public final boolean isPropPageMusic() {
        return this.isPropPageMusic;
    }

    public final boolean isRecommendClip() {
        return this.isRecommendClip;
    }

    public MusicModel() {
        this(null, null, false, null, 1.0d, false, null, null, false, null, null, 0, new ArrayList(), false, null, 0, null, null, null, false, 0, false, null, 1.0d, false, false, null, null, false, false, false, false, null, null, null, null);
    }

    public final void setBgmClipRange(MusicClipData musicClipData) {
        this.bgmClipRange = musicClipData;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setComeFromForMod(int i) {
        this.comeFromForMod = i;
    }

    public final void setCommerceMusic(boolean z) {
        this.isCommerceMusic = z;
    }

    public final void setDisableMusicModule(Boolean bool) {
        this.disableMusicModule = bool;
    }

    public final void setEditMusicFrom(String str) {
        this.editMusicFrom = str;
    }

    public final void setEnableMusicLoop(boolean z) {
        this.enableMusicLoop = z;
    }

    public final void setFirstStickerMusicIds(String str) {
        this.firstStickerMusicIds = str;
    }

    public final void setForceUseDownloader(boolean z) {
        this.isForceUseDownloader = z;
    }

    public final void setHitAudioRangeChangeTestInImageAlbum(boolean z) {
        this.hitAudioRangeChangeTestInImageAlbum = z;
    }

    public final void setHitVolumeChangeTestInImageAlbum(boolean z) {
        this.hitVolumeChangeTestInImageAlbum = z;
    }

    public final void setImportMusicId(String str) {
        this.importMusicId = str;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setMusicPath(String str) {
        this.musicPath = str;
    }

    public final void setMusicPriority(int i) {
        this.musicPriority = i;
    }

    public final void setMusicType(int i) {
        this.musicType = i;
    }

    public final void setMusicVolume(double d) {
        this.musicVolume = d;
    }

    public final void setMvThemeMusic(boolean z) {
        this.isMvThemeMusic = z;
    }

    public final void setOriginalSound(boolean z) {
        this.isOriginalSound = z;
    }

    public final void setPostDownload(Boolean bool) {
        this.postDownload = bool;
    }

    public final void setPropPageMusic(boolean z) {
        this.isPropPageMusic = z;
    }

    public final void setRecommendClip(boolean z) {
        this.isRecommendClip = z;
    }

    public final void setSearchKeyWords(String str) {
        this.searchKeyWords = str;
    }

    public final void setSelectedFrom(String str) {
        this.selectedFrom = str;
    }

    public final void setSimilarMusicId(String str) {
        this.similarMusicId = str;
    }

    public final void setSingleSongMergedMusic(Music music) {
        this.singleSongMergedMusic = music;
    }

    public final void setSingleSongMusic(Music music) {
        this.singleSongMusic = music;
    }

    public final void setSongId(String str) {
        this.songId = str;
    }

    public final void setStickPointMusicAlg(StickPointMusicAlg stickPointMusicAlg) {
        this.stickPointMusicAlg = stickPointMusicAlg;
    }

    public final void setUploadPath(String str) {
        this.uploadPath = str;
    }

    public final void setUseMusicBeforeEdit(boolean z) {
        this.useMusicBeforeEdit = z;
    }

    public final void setUseWholeMusic(boolean z) {
        this.useWholeMusic = z;
    }

    public final void setVoiceVolume(double d) {
        this.voiceVolume = d;
    }

    public final void setVoiceVolumeDisable(boolean z) {
        this.voiceVolumeDisable = z;
    }

    public final void setMusicWaveData(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicWaveData = list;
    }

    public MusicModel(String str, String str2, boolean z, MusicClipData musicClipData, double d, boolean z2, String str3, String str4, boolean z3, Music music, StickPointMusicAlg stickPointMusicAlg, int i, List<Float> musicWaveData, boolean z4, LogPbBean logPbBean, int i2, String str5, String str6, String str7, boolean z5, int i3, boolean z6, String str8, double d2, boolean z7, boolean z8, String str9, Boolean bool, boolean z9, boolean z10, boolean z11, boolean z12, Boolean bool2, Music music2, Music music3, String str10) {
        Intrinsics.checkNotNullParameter(musicWaveData, "musicWaveData");
        this.selectedFrom = str;
        this.firstStickerMusicIds = str2;
        this.useMusicBeforeEdit = z;
        this.bgmClipRange = musicClipData;
        this.musicVolume = d;
        this.enableMusicLoop = z2;
        this.editMusicFrom = str3;
        this.musicPath = str4;
        this.isCommerceMusic = z3;
        this.music = music;
        this.stickPointMusicAlg = stickPointMusicAlg;
        this.musicType = i;
        this.musicWaveData = musicWaveData;
        this.isMvThemeMusic = z4;
        this.logPb = logPbBean;
        this.comeFromForMod = i2;
        this.categoryId = str5;
        this.searchKeyWords = str6;
        this.songId = str7;
        this.isOriginalSound = z5;
        this.musicPriority = i3;
        this.isForceUseDownloader = z6;
        this.uploadPath = str8;
        this.voiceVolume = d2;
        this.voiceVolumeDisable = z7;
        this.isRecommendClip = z8;
        this.importMusicId = str9;
        this.disableMusicModule = bool;
        this.useWholeMusic = z9;
        this.hitAudioRangeChangeTestInImageAlbum = z10;
        this.hitVolumeChangeTestInImageAlbum = z11;
        this.isPropPageMusic = z12;
        this.postDownload = bool2;
        this.singleSongMusic = music2;
        this.singleSongMergedMusic = music3;
        this.similarMusicId = str10;
    }
}
