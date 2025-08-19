package com.ss.android.ugc.aweme.wavepublish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ScanUploadConfig implements Serializable {

    @SerializedName("size")
    public final long sizeLimit;

    @SerializedName("resolution")
    public final int targetResolution;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.sizeLimit), Integer.valueOf(this.targetResolution)};
    }

    public final ScanUploadConfig copy(long j, int i) {
        return new ScanUploadConfig(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScanUploadConfig) {
            return CheckNpe.checkEqual(((ScanUploadConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScanUploadConfig:%s,%s", LIZ());
    }

    public final long getSizeLimit() {
        return this.sizeLimit;
    }

    public final int getTargetResolution() {
        return this.targetResolution;
    }

    public ScanUploadConfig() {
        this(2048L, 1080);
    }

    public ScanUploadConfig(long j, int i) {
        this.sizeLimit = j;
        this.targetResolution = i;
    }
}
