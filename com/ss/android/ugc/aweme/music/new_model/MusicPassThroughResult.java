package com.ss.android.ugc.aweme.music.new_model;

import java.io.Serializable;

/* loaded from: classes44.dex */
public final class MusicPassThroughResult implements Serializable {
    public boolean isExitChooseMusic;
    public boolean isLoopSwitchOn;
    public int musicCutDuration = -1;
    public String musicOrigin;
    public MusicBuzModel selectMusic;
    public int startTime;

    public final int getMusicCutDuration() {
        return this.musicCutDuration;
    }

    public final String getMusicOrigin() {
        return this.musicOrigin;
    }

    public final MusicBuzModel getSelectMusic() {
        return this.selectMusic;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final boolean isExitChooseMusic() {
        return this.isExitChooseMusic;
    }

    public final boolean isLoopSwitchOn() {
        return this.isLoopSwitchOn;
    }

    public final void setExitChooseMusic(boolean z) {
        this.isExitChooseMusic = z;
    }

    public final void setLoopSwitchOn(boolean z) {
        this.isLoopSwitchOn = z;
    }

    public final void setMusicCutDuration(int i) {
        this.musicCutDuration = i;
    }

    public final void setMusicOrigin(String str) {
        this.musicOrigin = str;
    }

    public final void setSelectMusic(MusicBuzModel musicBuzModel) {
        this.selectMusic = musicBuzModel;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }
}
