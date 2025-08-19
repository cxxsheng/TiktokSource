package com.ss.android.ugc.aweme.feed.bottombar.provider;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class ULikeSyncPhotoEnableEditMusicConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("max_show_times")
    public int maxShowTimes;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.maxShowTimes)};
    }

    public final ULikeSyncPhotoEnableEditMusicConfig copy(boolean z, int i) {
        return new ULikeSyncPhotoEnableEditMusicConfig(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ULikeSyncPhotoEnableEditMusicConfig) {
            return CheckNpe.checkEqual(((ULikeSyncPhotoEnableEditMusicConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ULikeSyncPhotoEnableEditMusicConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getMaxShowTimes() {
        return this.maxShowTimes;
    }

    public ULikeSyncPhotoEnableEditMusicConfig() {
        this(true, 3);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setMaxShowTimes(int i) {
        this.maxShowTimes = i;
    }

    public ULikeSyncPhotoEnableEditMusicConfig(boolean z, int i) {
        this.enable = z;
        this.maxShowTimes = i;
    }
}
