package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class PlayProgressConfig {

    @SerializedName("live_progress")
    public final int progress_live;

    @SerializedName("video_progress")
    public final float progress_video;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.progress_video), Integer.valueOf(this.progress_live)};
    }

    public final PlayProgressConfig copy(float f, int i) {
        return new PlayProgressConfig(f, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayProgressConfig) {
            return CheckNpe.checkEqual(((PlayProgressConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayProgressConfig:%s,%s", getObjects());
    }

    public final int getProgress_live() {
        return this.progress_live;
    }

    public final float getProgress_video() {
        return this.progress_video;
    }

    public PlayProgressConfig() {
        this(0.2f, 20);
    }

    public PlayProgressConfig(float f, int i) {
        this.progress_video = f;
        this.progress_live = i;
    }
}
