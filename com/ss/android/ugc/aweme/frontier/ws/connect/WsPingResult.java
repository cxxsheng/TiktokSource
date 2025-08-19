package com.ss.android.ugc.aweme.frontier.ws.connect;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class WsPingResult {
    public final long avgCost;
    public final int error;
    public final String host;
    public final String ip;
    public final boolean success;

    private Object[] getObjects() {
        return new Object[]{this.host, Boolean.valueOf(this.success), Integer.valueOf(this.error), Long.valueOf(this.avgCost), this.ip};
    }

    public final WsPingResult copy(String host, boolean z, int i, long j, String ip) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ip, "ip");
        return new WsPingResult(host, z, i, j, ip);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WsPingResult) {
            return CheckNpe.checkEqual(((WsPingResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WsPingResult:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getAvgCost() {
        return this.avgCost;
    }

    public final int getError() {
        return this.error;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getIp() {
        return this.ip;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public WsPingResult(String host, boolean z, int i, long j, String ip) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ip, "ip");
        this.host = host;
        this.success = z;
        this.error = i;
        this.avgCost = j;
        this.ip = ip;
    }
}
