package com.bytedance.caijing.sdk.infra.base.api.network;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class NetWorkState {
    public final boolean isAvailable;
    public final boolean isWifi;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isAvailable), Boolean.valueOf(this.isWifi)};
    }

    public final NetWorkState copy(boolean z, boolean z2) {
        return new NetWorkState(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetWorkState) {
            return CheckNpe.checkEqual(((NetWorkState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NetWorkState:%s,%s", getObjects());
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isWifi() {
        return this.isWifi;
    }

    public NetWorkState(boolean z, boolean z2) {
        this.isAvailable = z;
        this.isWifi = z2;
    }
}
