package com.ss.android.ugc.gamora.recorder.choosemusic.recommend;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;

/* loaded from: classes9.dex */
public final class SimpleMusic extends BaseNetResponse {

    @SerializedName("music_info")
    public Music musicInfo;

    public final Music getMusicInfo() {
        return this.musicInfo;
    }

    public final void setMusicInfo(Music music) {
        this.musicInfo = music;
    }
}
