package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UnconsumedVideoDownloadConfig {
    public final String disableDownloadTimeStage;
    public final int downloadDurationThreshold;
    public final int downloadSizeThreshold;
    public final boolean enable;
    public final int maxDownloadVideoCount;
    public final int maxStoreVideoCount;
    public final boolean overrideDownload;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.overrideDownload), Integer.valueOf(this.downloadDurationThreshold), Integer.valueOf(this.downloadSizeThreshold), Integer.valueOf(this.maxStoreVideoCount), Integer.valueOf(this.maxDownloadVideoCount), this.disableDownloadTimeStage};
    }

    public final UnconsumedVideoDownloadConfig copy(boolean z, boolean z2, int i, int i2, int i3, int i4, String disableDownloadTimeStage) {
        Intrinsics.checkNotNullParameter(disableDownloadTimeStage, "disableDownloadTimeStage");
        return new UnconsumedVideoDownloadConfig(z, z2, i, i2, i3, i4, disableDownloadTimeStage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnconsumedVideoDownloadConfig) {
            return CheckNpe.checkEqual(((UnconsumedVideoDownloadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UnconsumedVideoDownloadConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getDisableDownloadTimeStage() {
        return this.disableDownloadTimeStage;
    }

    public final int getDownloadDurationThreshold() {
        return this.downloadDurationThreshold;
    }

    public final int getDownloadSizeThreshold() {
        return this.downloadSizeThreshold;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getMaxDownloadVideoCount() {
        return this.maxDownloadVideoCount;
    }

    public final int getMaxStoreVideoCount() {
        return this.maxStoreVideoCount;
    }

    public final boolean getOverrideDownload() {
        return this.overrideDownload;
    }

    public UnconsumedVideoDownloadConfig() {
        this(false, false, 60000, 3, 4, 2, "");
    }

    public UnconsumedVideoDownloadConfig(boolean z, boolean z2, int i, int i2, int i3, int i4, String disableDownloadTimeStage) {
        Intrinsics.checkNotNullParameter(disableDownloadTimeStage, "disableDownloadTimeStage");
        this.enable = z;
        this.overrideDownload = z2;
        this.downloadDurationThreshold = i;
        this.downloadSizeThreshold = i2;
        this.maxStoreVideoCount = i3;
        this.maxDownloadVideoCount = i4;
        this.disableDownloadTimeStage = disableDownloadTimeStage;
    }
}
