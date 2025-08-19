package com.ss.android.ugc.aweme.usercenter.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes54.dex */
public final class TableExpiredTimeConfig implements Serializable {

    @SerializedName("familiar")
    public final long familiarExpiredTime;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.familiarExpiredTime)};
    }

    public final TableExpiredTimeConfig copy(long j) {
        return new TableExpiredTimeConfig(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TableExpiredTimeConfig) {
            return CheckNpe.checkEqual(((TableExpiredTimeConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TableExpiredTimeConfig:%s", LIZ());
    }

    public final long getFamiliarExpiredTime() {
        return this.familiarExpiredTime;
    }

    public TableExpiredTimeConfig() {
        this(10800L);
    }

    public TableExpiredTimeConfig(long j) {
        this.familiarExpiredTime = j;
    }
}
