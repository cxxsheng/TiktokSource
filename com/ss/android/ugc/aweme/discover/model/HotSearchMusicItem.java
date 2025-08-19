package com.ss.android.ugc.aweme.discover.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;

/* loaded from: classes2.dex */
public class HotSearchMusicItem extends BaseHotSearchItem {

    @SerializedName("is_new")
    public boolean isNew;
    public String mEditionUid;

    @SerializedName("hot_value")
    public long mHotValue;

    @SerializedName("label")
    public int mLabel;

    @SerializedName("music_info")
    public Music mMusic;
    public boolean playing;

    @SerializedName("rank_diff")
    public int rankDiff;

    public long getHotValue() {
        return this.mHotValue;
    }

    public int getLabel() {
        return this.mLabel;
    }

    public Music getMusic() {
        return this.mMusic;
    }

    public int getRankDiff() {
        return this.rankDiff;
    }

    public boolean isNew() {
        return this.isNew;
    }

    public boolean isPlaying() {
        return this.playing;
    }

    public static HotSearchMusicItem createPlaceHolder() {
        return new HotSearchMusicItem();
    }

    public boolean isPlaceholder() {
        if (this.mMusic == null) {
            return true;
        }
        return false;
    }

    public boolean isPastRanking() {
        return !TextUtils.isEmpty(this.mEditionUid);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSearchMusicItem{mMusic=");
        sb.append(this.mMusic);
        sb.append(", mLabel=");
        sb.append(this.mLabel);
        sb.append(", mHotValue=");
        sb.append(this.mHotValue);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setEditionUid(String str) {
        this.mEditionUid = str;
    }

    public void setHotValue(long j) {
        this.mHotValue = j;
    }

    public void setLabel(int i) {
        this.mLabel = i;
    }

    public void setMusic(Music music) {
        this.mMusic = music;
    }

    public void setNew(boolean z) {
        this.isNew = z;
    }

    public void setPlaying(boolean z) {
        this.playing = z;
    }

    public void setRankDiff(int i) {
        this.rankDiff = i;
    }
}
