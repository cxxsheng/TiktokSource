package com.ss.android.ugc.aweme.album;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class AlbumImportConfig implements Serializable {
    public final boolean enableImageRatio;
    public final float imageRatio;
    public int maxItemCount;
    public int minItemCount;
    public long videoMaxDuration;
    public final long videoMinDuration;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.imageRatio), Long.valueOf(this.videoMinDuration), Long.valueOf(this.videoMaxDuration), Integer.valueOf(this.minItemCount), Integer.valueOf(this.maxItemCount), Boolean.valueOf(this.enableImageRatio)};
    }

    public final AlbumImportConfig copy(float f, long j, long j2, int i, int i2, boolean z) {
        return new AlbumImportConfig(f, j, j2, i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AlbumImportConfig) {
            return CheckNpe.checkEqual(((AlbumImportConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AlbumImportConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getEnableImageRatio() {
        return this.enableImageRatio;
    }

    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final int getMaxItemCount() {
        return this.maxItemCount;
    }

    public final int getMinItemCount() {
        return this.minItemCount;
    }

    public final long getVideoMaxDuration() {
        return this.videoMaxDuration;
    }

    public final long getVideoMinDuration() {
        return this.videoMinDuration;
    }

    public AlbumImportConfig() {
        this(3.0f, 1000L, 3600000L, 1, 35, true);
    }

    public final void setMaxItemCount(int i) {
        this.maxItemCount = i;
    }

    public final void setMinItemCount(int i) {
        this.minItemCount = i;
    }

    public final void setVideoMaxDuration(long j) {
        this.videoMaxDuration = j;
    }

    public AlbumImportConfig(float f, long j, long j2, int i, int i2, boolean z) {
        this.imageRatio = f;
        this.videoMinDuration = j;
        this.videoMaxDuration = j2;
        this.minItemCount = i;
        this.maxItemCount = i2;
        this.enableImageRatio = z;
    }
}
