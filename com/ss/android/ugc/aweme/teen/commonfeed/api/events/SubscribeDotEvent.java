package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SubscribeDotEvent {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubscribeDotEvent) {
            return CheckNpe.checkEqual(((SubscribeDotEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubscribeDotEvent:%s", LIZ());
    }

    public final int getCount() {
        return this.LIZ;
    }

    public SubscribeDotEvent(int i) {
        this.LIZ = i;
    }
}
