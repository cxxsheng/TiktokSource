package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public final class ProfileAvatarPreviewOptConfig {

    @SerializedName("play_second")
    public long playSecond;

    @SerializedName("resolution")
    public String resolution;

    public final long getPlaySecond() {
        return this.playSecond;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final void setPlaySecond(long j) {
        this.playSecond = j;
    }

    public final void setResolution(String str) {
        this.resolution = str;
    }
}
