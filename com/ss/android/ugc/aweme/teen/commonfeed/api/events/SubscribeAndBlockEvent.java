package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SubscribeAndBlockEvent {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubscribeAndBlockEvent) {
            return CheckNpe.checkEqual(((SubscribeAndBlockEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubscribeAndBlockEvent:%s,%s,%s,%s", LIZ());
    }

    public final boolean getBlock() {
        return this.LIZJ;
    }

    public final boolean getSubscribe() {
        return this.LIZIZ;
    }

    public final String getSubscribeScenesType() {
        return this.LIZLLL;
    }

    public final String getUid() {
        return this.LIZ;
    }

    public SubscribeAndBlockEvent(String uid, boolean z, boolean z2, String subscribeScenesType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(subscribeScenesType, "subscribeScenesType");
        this.LIZ = uid;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = subscribeScenesType;
    }
}
