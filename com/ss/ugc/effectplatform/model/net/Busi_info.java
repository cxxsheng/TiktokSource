package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class Busi_info implements Serializable {
    public long net_speed_limit;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.net_speed_limit)};
    }

    public final Busi_info copy(long j) {
        return new Busi_info(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Busi_info) {
            return CheckNpe.checkEqual(((Busi_info) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Busi_info:%s", getObjects());
    }

    public final long getNet_speed_limit() {
        return this.net_speed_limit;
    }

    public Busi_info() {
        this(0L);
    }

    public final void setNet_speed_limit(long j) {
        this.net_speed_limit = j;
    }

    public Busi_info(long j) {
        this.net_speed_limit = j;
    }
}
