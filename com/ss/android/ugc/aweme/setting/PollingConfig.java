package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class PollingConfig {

    @SerializedName("interval")
    public final long interval;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.interval)};
    }

    public final PollingConfig copy(long j) {
        return new PollingConfig(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PollingConfig) {
            return CheckNpe.checkEqual(((PollingConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PollingConfig:%s", getObjects());
    }

    public final long getInterval() {
        return this.interval;
    }

    public PollingConfig() {
        this(60000L);
    }

    public PollingConfig(long j) {
        this.interval = j;
    }
}
