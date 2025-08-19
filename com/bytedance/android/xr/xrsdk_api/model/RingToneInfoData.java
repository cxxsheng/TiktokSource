package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes31.dex */
public final class RingToneInfoData {

    @SerializedName("is_digg")
    public boolean isDigg;
    public transient boolean isMy;

    @SerializedName("music_base")
    public Music musicBase;

    public final Music getMusicBase() {
        return this.musicBase;
    }

    public final boolean isDigg() {
        return this.isDigg;
    }

    public final boolean isMy() {
        return this.isMy;
    }

    public final Music getMusic() {
        if (!isValid()) {
            return null;
        }
        return this.musicBase;
    }

    public final long getMusicId() {
        Music music;
        if (!isValid() || (music = this.musicBase) == null) {
            return 0L;
        }
        return music.getId();
    }

    public final String getPlayUrl() {
        Music music;
        UrlModel playUrl;
        List<String> urlList;
        if (!isValid() || (music = this.musicBase) == null || (playUrl = music.getPlayUrl()) == null || (urlList = playUrl.getUrlList()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.first((List) urlList);
    }

    public final boolean isValid() {
        Music music = this.musicBase;
        if (music == null || music.getId() <= 0 || music.getMusicStatus() <= 0) {
            return false;
        }
        return true;
    }

    public final void setDigg(boolean z) {
        this.isDigg = z;
    }

    public final void setMusicBase(Music music) {
        this.musicBase = music;
    }

    public final void setMy(boolean z) {
        this.isMy = z;
    }
}
