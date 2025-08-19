package com.ss.android.ugc.aweme.setting;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UGCLoraLivePhotoDuration {

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public final long photoDuration;

    @SerializedName("transition")
    public final long transitionDuration;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.photoDuration), Long.valueOf(this.transitionDuration)};
    }

    public final UGCLoraLivePhotoDuration copy(long j, long j2) {
        return new UGCLoraLivePhotoDuration(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UGCLoraLivePhotoDuration) {
            return CheckNpe.checkEqual(((UGCLoraLivePhotoDuration) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UGCLoraLivePhotoDuration:%s,%s", getObjects());
    }

    public final long getPhotoDuration() {
        return this.photoDuration;
    }

    public final long getTransitionDuration() {
        return this.transitionDuration;
    }

    public UGCLoraLivePhotoDuration() {
        this(1500L, 500L);
    }

    public UGCLoraLivePhotoDuration(long j, long j2) {
        this.photoDuration = j;
        this.transitionDuration = j2;
    }
}
