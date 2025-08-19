package com.ss.android.ugc.aweme.shortvideo.edit.subtitile;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleMusicChangeChecker implements Serializable {
    public int endTime;
    public String musicId = "";
    public String musicUrl = "";
    public float musicVolume;
    public int startTime;
    public float voiceVolume;

    public final int getEndTime() {
        return this.endTime;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMusicUrl() {
        return this.musicUrl;
    }

    public final float getMusicVolume() {
        return this.musicVolume;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final float getVoiceVolume() {
        return this.voiceVolume;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setMusicVolume(float f) {
        this.musicVolume = f;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setVoiceVolume(float f) {
        this.voiceVolume = f;
    }

    public final void setMusicId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicId = str;
    }

    public final void setMusicUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicUrl = str;
    }

    public final boolean hasChanged(VideoPublishEditModel newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (!hasBgmMusicChange(newData) && !hasVolumeChange(newData)) {
            return false;
        }
        return true;
    }

    public final boolean hasVolumeChange(VideoPublishEditModel newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (this.voiceVolume != newData.voiceVolume || this.musicVolume != newData.musicVolume) {
            return true;
        }
        return false;
    }

    public final boolean hasBgmMusicChange(VideoPublishEditModel newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (TextUtils.isEmpty(newData.musicId)) {
            return !TextUtils.isEmpty(this.musicId);
        }
        if (this.endTime != newData.mMusicEnd || this.startTime != newData.mMusicStart || !this.musicId.equals(newData.musicId)) {
            return true;
        }
        return false;
    }

    public final void getData(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (TextUtils.isEmpty(model.musicId)) {
            this.musicId = "";
        } else {
            String musicId = model.musicId;
            Intrinsics.checkNotNullExpressionValue(musicId, "musicId");
            this.musicId = musicId;
        }
        if (TextUtils.isEmpty(model.getMusicPath())) {
            this.musicUrl = "";
        } else {
            String musicPath = model.getMusicPath();
            Intrinsics.checkNotNullExpressionValue(musicPath, "getMusicPath(...)");
            this.musicUrl = musicPath;
        }
        this.startTime = model.mMusicStart;
        this.endTime = model.mMusicEnd;
        this.voiceVolume = model.voiceVolume;
        this.musicVolume = model.musicVolume;
    }
}
