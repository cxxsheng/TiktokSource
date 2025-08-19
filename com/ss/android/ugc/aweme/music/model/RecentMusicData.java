package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecentMusicData {

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("music_rec_type")
    public final int musicRecType;

    public final RecentMusicData copy(String str, int i) {
        return new RecentMusicData(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecentMusicData)) {
            return false;
        }
        RecentMusicData recentMusicData = (RecentMusicData) obj;
        return Intrinsics.areEqual(this.musicId, recentMusicData.musicId) && this.musicRecType == recentMusicData.musicRecType;
    }

    public int hashCode() {
        String str = this.musicId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.musicRecType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentMusicData(musicId=");
        sb.append(this.musicId);
        sb.append(", musicRecType=");
        sb.append(this.musicRecType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final int getMusicRecType() {
        return this.musicRecType;
    }

    public RecentMusicData() {
        this("", 0);
    }

    public RecentMusicData(String str, int i) {
        this.musicId = str;
        this.musicRecType = i;
    }
}
