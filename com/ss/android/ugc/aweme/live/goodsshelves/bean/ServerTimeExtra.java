package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes48.dex */
public final class ServerTimeExtra implements Serializable {

    @SerializedName("server_end_time")
    public final long serverEndTime;

    @SerializedName("server_start_time")
    public final long serverStartTime;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.serverStartTime), Long.valueOf(this.serverEndTime)};
    }

    public final ServerTimeExtra copy(long j, long j2) {
        return new ServerTimeExtra(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ServerTimeExtra) {
            return CheckNpe.checkEqual(((ServerTimeExtra) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ServerTimeExtra:%s,%s", LIZ());
    }

    public final long getServerEndTime() {
        return this.serverEndTime;
    }

    public final long getServerStartTime() {
        return this.serverStartTime;
    }

    public ServerTimeExtra() {
        this(0L, 0L);
    }

    public ServerTimeExtra(long j, long j2) {
        this.serverStartTime = j;
        this.serverEndTime = j2;
    }
}
