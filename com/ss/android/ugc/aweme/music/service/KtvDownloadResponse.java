package com.ss.android.ugc.aweme.music.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.KtvMusic;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class KtvDownloadResponse implements Serializable {

    @SerializedName("accompaniment_audio_path")
    public String accompanimentAudioPath;

    @SerializedName("audition_duration")
    public int auditionDuration;

    @SerializedName("full_song_shoot_duration")
    public int fullSongShootDuration;

    @SerializedName("ktv_model")
    public KtvMusic ktvModel;

    @SerializedName("lyric_path")
    public String lyricPath;

    @SerializedName("original_audio_path")
    public String originalAudioPath;

    @SerializedName("shoot_duration")
    public int shootDuration;

    @SerializedName("support_full_song")
    public boolean supportFullSong;

    @SerializedName("midi_path")
    public String tuningMidiPath;

    public final KtvDownloadResponse copy(int i, int i2, int i3, boolean z, String str, String str2, String str3, KtvMusic ktvMusic, String str4) {
        return new KtvDownloadResponse(i, i2, i3, z, str, str2, str3, ktvMusic, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvDownloadResponse)) {
            return false;
        }
        KtvDownloadResponse ktvDownloadResponse = (KtvDownloadResponse) obj;
        return this.shootDuration == ktvDownloadResponse.shootDuration && this.auditionDuration == ktvDownloadResponse.auditionDuration && this.fullSongShootDuration == ktvDownloadResponse.fullSongShootDuration && this.supportFullSong == ktvDownloadResponse.supportFullSong && Intrinsics.areEqual(this.originalAudioPath, ktvDownloadResponse.originalAudioPath) && Intrinsics.areEqual(this.accompanimentAudioPath, ktvDownloadResponse.accompanimentAudioPath) && Intrinsics.areEqual(this.lyricPath, ktvDownloadResponse.lyricPath) && Intrinsics.areEqual(this.ktvModel, ktvDownloadResponse.ktvModel) && Intrinsics.areEqual(this.tuningMidiPath, ktvDownloadResponse.tuningMidiPath);
    }

    public int hashCode() {
        int i = ((((((this.shootDuration * 31) + this.auditionDuration) * 31) + this.fullSongShootDuration) * 31) + (this.supportFullSong ? 1231 : 1237)) * 31;
        String str = this.originalAudioPath;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accompanimentAudioPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lyricPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        KtvMusic ktvMusic = this.ktvModel;
        int iHashCode4 = (iHashCode3 + (ktvMusic == null ? 0 : ktvMusic.hashCode())) * 31;
        String str4 = this.tuningMidiPath;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvDownloadResponse(shootDuration=");
        sb.append(this.shootDuration);
        sb.append(", auditionDuration=");
        sb.append(this.auditionDuration);
        sb.append(", fullSongShootDuration=");
        sb.append(this.fullSongShootDuration);
        sb.append(", supportFullSong=");
        sb.append(this.supportFullSong);
        sb.append(", originalAudioPath=");
        sb.append(this.originalAudioPath);
        sb.append(", accompanimentAudioPath=");
        sb.append(this.accompanimentAudioPath);
        sb.append(", lyricPath=");
        sb.append(this.lyricPath);
        sb.append(", ktvModel=");
        sb.append(this.ktvModel);
        sb.append(", tuningMidiPath=");
        sb.append(this.tuningMidiPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccompanimentAudioPath() {
        return this.accompanimentAudioPath;
    }

    public final int getAuditionDuration() {
        return this.auditionDuration;
    }

    public final int getFullSongShootDuration() {
        return this.fullSongShootDuration;
    }

    public final KtvMusic getKtvModel() {
        return this.ktvModel;
    }

    public final String getLyricPath() {
        return this.lyricPath;
    }

    public final String getOriginalAudioPath() {
        return this.originalAudioPath;
    }

    public final int getShootDuration() {
        return this.shootDuration;
    }

    public final boolean getSupportFullSong() {
        return this.supportFullSong;
    }

    public final String getTuningMidiPath() {
        return this.tuningMidiPath;
    }

    public KtvDownloadResponse() {
        this(-1, -1, -1, false, null, null, null, null, null);
    }

    public final void setAccompanimentAudioPath(String str) {
        this.accompanimentAudioPath = str;
    }

    public final void setAuditionDuration(int i) {
        this.auditionDuration = i;
    }

    public final void setFullSongShootDuration(int i) {
        this.fullSongShootDuration = i;
    }

    public final void setKtvModel(KtvMusic ktvMusic) {
        this.ktvModel = ktvMusic;
    }

    public final void setLyricPath(String str) {
        this.lyricPath = str;
    }

    public final void setOriginalAudioPath(String str) {
        this.originalAudioPath = str;
    }

    public final void setShootDuration(int i) {
        this.shootDuration = i;
    }

    public final void setSupportFullSong(boolean z) {
        this.supportFullSong = z;
    }

    public final void setTuningMidiPath(String str) {
        this.tuningMidiPath = str;
    }

    public KtvDownloadResponse(int i, int i2, int i3, boolean z, String str, String str2, String str3, KtvMusic ktvMusic, String str4) {
        this.shootDuration = i;
        this.auditionDuration = i2;
        this.fullSongShootDuration = i3;
        this.supportFullSong = z;
        this.originalAudioPath = str;
        this.accompanimentAudioPath = str2;
        this.lyricPath = str3;
        this.ktvModel = ktvMusic;
        this.tuningMidiPath = str4;
    }
}
