package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AutoPlayConfig {

    @SerializedName("highlight_duration")
    public final long highlightDuration;

    @SerializedName("is_highlight")
    public final int isHighlightPartPlay;

    @SerializedName("is_mute")
    public final int isMute;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.isHighlightPartPlay), Long.valueOf(this.highlightDuration), Integer.valueOf(this.isMute)};
    }

    public final AutoPlayConfig copy(int i, long j, int i2) {
        return new AutoPlayConfig(i, j, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AutoPlayConfig) {
            return CheckNpe.checkEqual(((AutoPlayConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AutoPlayConfig:%s,%s,%s", getObjects());
    }

    public final long getHighlightDuration() {
        return this.highlightDuration;
    }

    public final int isHighlightPartPlay() {
        return this.isHighlightPartPlay;
    }

    public final int isMute() {
        return this.isMute;
    }

    public AutoPlayConfig() {
        this(0, 1000L, 0);
    }

    public final boolean needMute() {
        if (this.isMute == 1) {
            return true;
        }
        return false;
    }

    public final boolean needPartPlay() {
        if (this.isHighlightPartPlay == 1) {
            return true;
        }
        return false;
    }

    public AutoPlayConfig(int i, long j, int i2) {
        this.isHighlightPartPlay = i;
        this.highlightDuration = j;
        this.isMute = i2;
    }
}
