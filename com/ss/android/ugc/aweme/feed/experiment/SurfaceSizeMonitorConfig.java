package com.ss.android.ugc.aweme.feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class SurfaceSizeMonitorConfig {

    @SerializedName("auto_replay")
    public final boolean autoReplay;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("replay_duration")
    public final long replayDuration;

    @SerializedName("replay_limit")
    public final int replayLimit;

    @SerializedName("upload_duration")
    public final long uploadDuration;

    @SerializedName("upload_limit")
    public final int uploadLimit;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.autoReplay), Integer.valueOf(this.uploadLimit), Long.valueOf(this.uploadDuration), Integer.valueOf(this.replayLimit), Long.valueOf(this.replayDuration)};
    }

    public final SurfaceSizeMonitorConfig copy(boolean z, boolean z2, int i, long j, int i2, long j2) {
        return new SurfaceSizeMonitorConfig(z, z2, i, j, i2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SurfaceSizeMonitorConfig) {
            return CheckNpe.checkEqual(((SurfaceSizeMonitorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SurfaceSizeMonitorConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAutoReplay() {
        return this.autoReplay;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getReplayDuration() {
        return this.replayDuration;
    }

    public final int getReplayLimit() {
        return this.replayLimit;
    }

    public final long getUploadDuration() {
        return this.uploadDuration;
    }

    public final int getUploadLimit() {
        return this.uploadLimit;
    }

    public SurfaceSizeMonitorConfig() {
        this(true, false, 5, 300L, 2, 3600L);
    }

    public SurfaceSizeMonitorConfig(boolean z, boolean z2, int i, long j, int i2, long j2) {
        this.enable = z;
        this.autoReplay = z2;
        this.uploadLimit = i;
        this.uploadDuration = j;
        this.replayLimit = i2;
        this.replayDuration = j2;
    }
}
