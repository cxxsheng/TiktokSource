package com.ss.android.ugc.aweme.music.network.bean;

import X.C0ZGA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchMusic implements Serializable {
    public static final C0ZGA Companion = new Object() { // from class: X.0ZGA
    };

    @SerializedName("aweme_video")
    public MusicMultiVideoList awemeVideo;

    @SerializedName("card_type")
    public int cardType = 1;

    @SerializedName("dynamic_patch")
    public DynamicPatch dynamicPatch;

    @SerializedName("music")
    public Music music;

    @SerializedName("musics")
    public List<? extends Music> musicList;

    @SerializedName("type")
    public final int type;

    public final MusicMultiVideoList getAwemeVideo() {
        return this.awemeVideo;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final DynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final List<Music> getMusicList() {
        return this.musicList;
    }

    public MusicModel convertToMusicModel() {
        Music music = this.music;
        Intrinsics.checkNotNull(music);
        return music.convertToMusicModel();
    }

    public int hashCode() {
        Music music = this.music;
        if (music != null) {
            return music.hashCode();
        }
        return 0;
    }

    public final void setAwemeVideo(MusicMultiVideoList musicMultiVideoList) {
        this.awemeVideo = musicMultiVideoList;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setDynamicPatch(DynamicPatch dynamicPatch) {
        this.dynamicPatch = dynamicPatch;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setMusicList(List<? extends Music> list) {
        this.musicList = list;
    }

    public final void setRequestId(String str) {
        Music music = this.music;
        if (music != null) {
            music.setRequestId(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchMusic)) {
            return false;
        }
        int i = this.cardType;
        SearchMusic searchMusic = (SearchMusic) obj;
        if (i != searchMusic.cardType) {
            return false;
        }
        if (i == 999) {
            return Intrinsics.areEqual(this.dynamicPatch, searchMusic.dynamicPatch);
        }
        return Intrinsics.areEqual(this.music, searchMusic.music);
    }
}
