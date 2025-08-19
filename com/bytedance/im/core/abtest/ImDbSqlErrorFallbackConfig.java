package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImDbSqlErrorFallbackConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("max_size")
    public long maxSize;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Long.valueOf(this.maxSize)};
    }

    public final ImDbSqlErrorFallbackConfig copy(boolean z, long j) {
        return new ImDbSqlErrorFallbackConfig(z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImDbSqlErrorFallbackConfig) {
            return CheckNpe.checkEqual(((ImDbSqlErrorFallbackConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImDbSqlErrorFallbackConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getMaxSize() {
        return this.maxSize;
    }

    public ImDbSqlErrorFallbackConfig() {
        this(false, 500L);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setMaxSize(long j) {
        this.maxSize = j;
    }

    public ImDbSqlErrorFallbackConfig(boolean z, long j) {
        this.enable = z;
        this.maxSize = j;
    }
}
