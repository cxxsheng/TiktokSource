package com.bytedance.netecho.result;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class IcmpPacketResult {
    public final int errorCode;
    public final boolean success;
    public final float tripTimeMs;
    public final int ttl;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.success), Integer.valueOf(this.ttl), Float.valueOf(this.tripTimeMs), Integer.valueOf(this.errorCode)};
    }

    public final IcmpPacketResult copy(boolean z, int i, float f, int i2) {
        return new IcmpPacketResult(z, i, f, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IcmpPacketResult) {
            return CheckNpe.checkEqual(((IcmpPacketResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IcmpPacketResult:%s,%s,%s,%s", getObjects());
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final float getTripTimeMs() {
        return this.tripTimeMs;
    }

    public final int getTtl() {
        return this.ttl;
    }

    public IcmpPacketResult(boolean z, int i, float f, int i2) {
        this.success = z;
        this.ttl = i;
        this.tripTimeMs = f;
        this.errorCode = i2;
    }
}
