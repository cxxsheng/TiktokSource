package com.bytedance.ies.bullet.deprecate.fake;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ContainerBidParam {
    public final String bid;

    private Object[] getObjects() {
        return new Object[]{this.bid};
    }

    public final ContainerBidParam copy(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        return new ContainerBidParam(bid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContainerBidParam) {
            return CheckNpe.checkEqual(((ContainerBidParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContainerBidParam:%s", getObjects());
    }

    public final String getBid() {
        return this.bid;
    }

    public ContainerBidParam(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.bid = bid;
    }
}
