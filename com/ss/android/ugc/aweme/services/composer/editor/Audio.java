package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class Audio implements Slab, Serializable {
    public static final Companion Companion = new Companion();
    public Integer beatModeState;
    public String firstStickerMusicIds;
    public double musicStart;
    public AVMusic preparedMusic;
    public int presetMusicSource;
    public String selectedFrom;
    public boolean voiceVolumeDisable;
    public String autoLoadMusicId = "AUTO_LOAD_FIRST";
    public boolean enableLoop = true;
    public int musicRecType = -1;
    public String importMusicId = "";
    public double voiceVolume = 1.0d;
    public double musicVolume = 1.0d;

    public static final class Companion {
    }

    public final String getAutoLoadMusicId() {
        return this.autoLoadMusicId;
    }

    public final Integer getBeatModeState() {
        return this.beatModeState;
    }

    public final boolean getEnableLoop() {
        return this.enableLoop;
    }

    public final String getFirstStickerMusicIds() {
        return this.firstStickerMusicIds;
    }

    public final String getImportMusicId() {
        return this.importMusicId;
    }

    public final int getMusicRecType() {
        return this.musicRecType;
    }

    public final double getMusicStart() {
        return this.musicStart;
    }

    public final double getMusicVolume() {
        return this.musicVolume;
    }

    public final AVMusic getPreparedMusic() {
        return this.preparedMusic;
    }

    public final int getPresetMusicSource() {
        return this.presetMusicSource;
    }

    public final String getSelectedFrom() {
        return this.selectedFrom;
    }

    public final double getVoiceVolume() {
        return this.voiceVolume;
    }

    public final boolean getVoiceVolumeDisable() {
        return this.voiceVolumeDisable;
    }

    public final void setBeatModeState(Integer num) {
        this.beatModeState = num;
    }

    public final void setEnableLoop(boolean z) {
        this.enableLoop = z;
    }

    public final void setFirstStickerMusicIds(String str) {
        this.firstStickerMusicIds = str;
    }

    public final void setImportMusicId(String str) {
        this.importMusicId = str;
    }

    public final void setMusicRecType(int i) {
        this.musicRecType = i;
    }

    public final void setMusicStart(double d) {
        this.musicStart = d;
    }

    public final void setMusicVolume(double d) {
        this.musicVolume = d;
    }

    public final void setPreparedMusic(AVMusic aVMusic) {
        this.preparedMusic = aVMusic;
    }

    public final void setPresetMusicSource(int i) {
        this.presetMusicSource = i;
    }

    public final void setSelectedFrom(String str) {
        this.selectedFrom = str;
    }

    public final void setVoiceVolume(double d) {
        this.voiceVolume = d;
    }

    public final void setVoiceVolumeDisable(boolean z) {
        this.voiceVolumeDisable = z;
    }

    public final void setAutoLoadMusicId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.autoLoadMusicId = str;
    }
}
