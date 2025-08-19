package com.ss.android.ugc.aweme.mvtheme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BeatMvInfo implements Serializable {

    @SerializedName("beat_mv_dst_in")
    public final int dstIn;

    @SerializedName("beat_mv_dst_out")
    public final int dstOut;

    @SerializedName("beat_mv_music_key")
    public String musicKey;

    @SerializedName("beat_mv_music_path")
    public final String musicName;

    @SerializedName("beat_mv_bit_time")
    public float[] times;

    @SerializedName("beat_mv_trim_in")
    public final int trimIn;

    @SerializedName("beat_mv_trim_out")
    public final int trimOut;

    @SerializedName("beat_mv_bit_value")
    public int[] values;

    public final BeatMvInfo copy(int[] iArr, float[] fArr, int i, int i2, int i3, int i4, String musicName, String musicKey) {
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullParameter(musicKey, "musicKey");
        return new BeatMvInfo(iArr, fArr, i, i2, i3, i4, musicName, musicKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BeatMvInfo)) {
            return false;
        }
        BeatMvInfo beatMvInfo = (BeatMvInfo) obj;
        return Intrinsics.areEqual(this.values, beatMvInfo.values) && Intrinsics.areEqual(this.times, beatMvInfo.times) && this.trimIn == beatMvInfo.trimIn && this.trimOut == beatMvInfo.trimOut && this.dstIn == beatMvInfo.dstIn && this.dstOut == beatMvInfo.dstOut && Intrinsics.areEqual(this.musicName, beatMvInfo.musicName) && Intrinsics.areEqual(this.musicKey, beatMvInfo.musicKey);
    }

    public int hashCode() {
        int[] iArr = this.values;
        int iHashCode = (iArr == null ? 0 : Arrays.hashCode(iArr)) * 31;
        float[] fArr = this.times;
        return ((((((((((((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.trimIn) * 31) + this.trimOut) * 31) + this.dstIn) * 31) + this.dstOut) * 31) + this.musicName.hashCode()) * 31) + this.musicKey.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeatMvInfo(values=");
        sb.append(Arrays.toString(this.values));
        sb.append(", times=");
        sb.append(Arrays.toString(this.times));
        sb.append(", trimIn=");
        sb.append(this.trimIn);
        sb.append(", trimOut=");
        sb.append(this.trimOut);
        sb.append(", dstIn=");
        sb.append(this.dstIn);
        sb.append(", dstOut=");
        sb.append(this.dstOut);
        sb.append(", musicName=");
        sb.append(this.musicName);
        sb.append(", musicKey=");
        sb.append(this.musicKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDstIn() {
        return this.dstIn;
    }

    public final int getDstOut() {
        return this.dstOut;
    }

    public final String getMusicKey() {
        return this.musicKey;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public final float[] getTimes() {
        return this.times;
    }

    public final int getTrimIn() {
        return this.trimIn;
    }

    public final int getTrimOut() {
        return this.trimOut;
    }

    public final int[] getValues() {
        return this.values;
    }

    public final void setTimes(float[] fArr) {
        this.times = fArr;
    }

    public final void setValues(int[] iArr) {
        this.values = iArr;
    }

    public final void setMusicKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicKey = str;
    }

    public BeatMvInfo(int[] iArr, float[] fArr, int i, int i2, int i3, int i4, String musicName, String musicKey) {
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullParameter(musicKey, "musicKey");
        this.values = iArr;
        this.times = fArr;
        this.trimIn = i;
        this.trimOut = i2;
        this.dstIn = i3;
        this.dstOut = i4;
        this.musicName = musicName;
        this.musicKey = musicKey;
    }
}
