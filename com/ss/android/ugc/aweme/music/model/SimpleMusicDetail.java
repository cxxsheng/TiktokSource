package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes54.dex */
public class SimpleMusicDetail {

    @SerializedName("music_info")
    public Music music;

    public Music getMusic() {
        return this.music;
    }

    public void setMusic(Music music) {
        this.music = music;
    }
}
