package com.ss.android.ugc.aweme.shortvideo.infini.music;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SlidesBeatInfo implements Serializable {

    @SerializedName("music_next_time")
    public final int musicNextTime;

    @SerializedName("play_duration")
    public final int playDuration;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.musicNextTime), Integer.valueOf(this.playDuration)};
    }

    public final SlidesBeatInfo copy(int i, int i2) {
        return new SlidesBeatInfo(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlidesBeatInfo) {
            return CheckNpe.checkEqual(((SlidesBeatInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlidesBeatInfo:%s,%s", LIZ());
    }

    public final int getMusicNextTime() {
        return this.musicNextTime;
    }

    public final int getPlayDuration() {
        return this.playDuration;
    }

    public SlidesBeatInfo(int i, int i2) {
        this.musicNextTime = i;
        this.playDuration = i2;
    }
}
