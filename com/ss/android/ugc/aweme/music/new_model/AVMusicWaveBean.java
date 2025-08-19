package com.ss.android.ugc.aweme.music.new_model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class AVMusicWaveBean implements Serializable {

    @SerializedName("music_length")
    public long musicLength;

    @SerializedName("video_length")
    public long videoLenght;

    @SerializedName("music_wave_ary")
    public float[] musicWavePointArray = new float[0];

    @SerializedName("music_path")
    public String musicPath = "";

    @SerializedName("music_id")
    public String musicId = "";

    public final String getMusicId() {
        return this.musicId;
    }

    public final long getMusicLength() {
        return this.musicLength;
    }

    public final String getMusicPath() {
        return this.musicPath;
    }

    public final float[] getMusicWavePointArray() {
        return this.musicWavePointArray;
    }

    public final long getVideoLenght() {
        return this.videoLenght;
    }

    public final AVMusicWaveBean copy() {
        AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
        aVMusicWaveBean.musicWavePointArray = this.musicWavePointArray;
        aVMusicWaveBean.musicPath = this.musicPath;
        aVMusicWaveBean.videoLenght = this.videoLenght;
        aVMusicWaveBean.musicId = this.musicId;
        aVMusicWaveBean.musicLength = this.musicLength;
        return aVMusicWaveBean;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicLength(long j) {
        this.musicLength = j;
    }

    public final void setMusicPath(String str) {
        this.musicPath = str;
    }

    public final void setMusicWavePointArray(float[] fArr) {
        this.musicWavePointArray = fArr;
    }

    public final void setVideoLenght(long j) {
        this.videoLenght = j;
    }
}
