package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes29.dex */
public final class ImageCompressConfig implements Serializable {

    @SerializedName("areaThreshold")
    public final float areaThreshold;

    @SerializedName("blackThreshold")
    public final int blackThreshold;

    @SerializedName("check_size")
    public final long checkSize;

    @SerializedName("is_abandon")
    public final boolean isAbandon;

    @SerializedName("is_check")
    public final boolean isCheck;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isCheck), Boolean.valueOf(this.isAbandon), Long.valueOf(this.checkSize), Float.valueOf(this.areaThreshold), Integer.valueOf(this.blackThreshold)};
    }

    public final ImageCompressConfig copy(boolean z, boolean z2, long j, float f, int i) {
        return new ImageCompressConfig(z, z2, j, f, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageCompressConfig) {
            return CheckNpe.checkEqual(((ImageCompressConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageCompressConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final float getAreaThreshold() {
        return this.areaThreshold;
    }

    public final int getBlackThreshold() {
        return this.blackThreshold;
    }

    public final long getCheckSize() {
        return this.checkSize;
    }

    public final boolean isAbandon() {
        return this.isAbandon;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public ImageCompressConfig() {
        this(false, false, 1024L, 0.8f, 30);
    }

    public ImageCompressConfig(boolean z, boolean z2, long j, float f, int i) {
        this.isCheck = z;
        this.isAbandon = z2;
        this.checkSize = j;
        this.areaThreshold = f;
        this.blackThreshold = i;
    }
}
