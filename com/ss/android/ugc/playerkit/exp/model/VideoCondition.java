package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class VideoCondition {

    @SerializedName("allow_local_video")
    public final boolean localEnable;

    @SerializedName("max_video_duration_in_s")
    public final int maxDuration;

    @SerializedName("min_video_value")
    public final int minBusinessValue;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxDuration), Boolean.valueOf(this.localEnable), Integer.valueOf(this.minBusinessValue)};
    }

    public final VideoCondition copy(int i, boolean z, int i2) {
        return new VideoCondition(i, z, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoCondition) {
            return CheckNpe.checkEqual(((VideoCondition) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoCondition:%s,%s,%s", getObjects());
    }

    public final boolean getLocalEnable() {
        return this.localEnable;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final int getMinBusinessValue() {
        return this.minBusinessValue;
    }

    public VideoCondition() {
        this(3600, false, 0);
    }

    public VideoCondition(int i, boolean z, int i2) {
        this.maxDuration = i;
        this.localEnable = z;
        this.minBusinessValue = i2;
    }
}
