package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class Config implements Serializable {

    @SerializedName("expiration_time")
    public final long expirationTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.expirationTime)};
    }

    public final Config copy(long j) {
        return new Config(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Config) {
            return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Config:%s", getObjects());
    }

    public final long getExpirationTime() {
        return this.expirationTime;
    }

    public Config() {
        this(1800L);
    }

    public Config(long j) {
        this.expirationTime = j;
    }
}
