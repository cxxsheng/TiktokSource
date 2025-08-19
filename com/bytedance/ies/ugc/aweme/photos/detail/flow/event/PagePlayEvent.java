package com.bytedance.ies.ugc.aweme.photos.detail.flow.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PagePlayEvent {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PagePlayEvent) {
            return CheckNpe.checkEqual(((PagePlayEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PagePlayEvent:%s,%s,%s", LIZ());
    }

    public PagePlayEvent(String id, boolean z, String trigger) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = id;
        this.LIZIZ = z;
        this.LIZJ = trigger;
    }
}
