package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class MusicTrimState implements Serializable {

    @SerializedName("end_time")
    public final int endTime;

    @SerializedName("pixel_remove")
    public final int pixelRemove;

    @SerializedName("scroll_offset")
    public final int scrollOffset;

    @SerializedName("start_time")
    public final int startTime;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.startTime), Integer.valueOf(this.endTime), Integer.valueOf(this.scrollOffset), Integer.valueOf(this.pixelRemove)};
    }

    public final MusicTrimState copy(int i, int i2, int i3, int i4) {
        return new MusicTrimState(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicTrimState) {
            return CheckNpe.checkEqual(((MusicTrimState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicTrimState:%s,%s,%s,%s", LIZ());
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getPixelRemove() {
        return this.pixelRemove;
    }

    public final int getScrollOffset() {
        return this.scrollOffset;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public MusicTrimState() {
        this(0, 0, 0, 0);
    }

    public MusicTrimState(int i, int i2, int i3, int i4) {
        this.startTime = i;
        this.endTime = i2;
        this.scrollOffset = i3;
        this.pixelRemove = i4;
    }
}
