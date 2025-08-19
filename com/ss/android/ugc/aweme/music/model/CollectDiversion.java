package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes42.dex */
public final class CollectDiversion implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("diversion_count")
    public long diversionCount;

    @SerializedName("music_diversion_list")
    public List<MusicDiversion> musicDiversionList;

    public static final class Companion {
    }

    public final long getDiversionCount() {
        return this.diversionCount;
    }

    public final List<MusicDiversion> getMusicDiversionList() {
        return this.musicDiversionList;
    }

    public final String getDiversionCountStr() {
        long j = this.diversionCount;
        if (j <= 99) {
            return String.valueOf(j);
        }
        return "99+";
    }

    public final void setDiversionCount(long j) {
        this.diversionCount = j;
    }

    public final void setMusicDiversionList(List<MusicDiversion> list) {
        this.musicDiversionList = list;
    }
}
