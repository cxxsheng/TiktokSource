package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ProfileSaverOptConfig {

    @SerializedName("disable_inlinecache")
    public boolean disableInlineCache;

    @SerializedName("save_backup")
    public boolean saveBackup;

    @SerializedName("startup_delay")
    public int starupDelay;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.starupDelay), Boolean.valueOf(this.disableInlineCache), Boolean.valueOf(this.saveBackup)};
    }

    public final ProfileSaverOptConfig copy(int i, boolean z, boolean z2) {
        return new ProfileSaverOptConfig(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProfileSaverOptConfig) {
            return CheckNpe.checkEqual(((ProfileSaverOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProfileSaverOptConfig:%s,%s,%s", getObjects());
    }

    public final boolean getDisableInlineCache() {
        return this.disableInlineCache;
    }

    public final boolean getSaveBackup() {
        return this.saveBackup;
    }

    public final int getStarupDelay() {
        return this.starupDelay;
    }

    public ProfileSaverOptConfig() {
        this(0, false, false);
    }

    public final void setDisableInlineCache(boolean z) {
        this.disableInlineCache = z;
    }

    public final void setSaveBackup(boolean z) {
        this.saveBackup = z;
    }

    public final void setStarupDelay(int i) {
        this.starupDelay = i;
    }

    public ProfileSaverOptConfig(int i, boolean z, boolean z2) {
        this.starupDelay = i;
        this.disableInlineCache = z;
        this.saveBackup = z2;
    }
}
