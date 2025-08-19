package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class MusicWaveBean implements Serializable {

    @SerializedName("music_length")
    public long musicLength;

    @SerializedName("music_wave_ary")
    public float[] musicWavePointArray = new float[0];

    @SerializedName("video_length")
    public long videoLenght;

    public final long getMusicLength() {
        return this.musicLength;
    }

    public final float[] getMusicWavePointArray() {
        return this.musicWavePointArray;
    }

    public final long getVideoLenght() {
        return this.videoLenght;
    }

    public final void setMusicLength(long j) {
        this.musicLength = j;
    }

    public final void setMusicWavePointArray(float[] fArr) {
        this.musicWavePointArray = fArr;
    }

    public final void setVideoLenght(long j) {
        this.videoLenght = j;
    }
}
