package com.bytedance.android.livesdkapi.depend.model.broadcast;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BgBroadcastAccessibilityEvent {
    public final String LIZ;

    public final String getCurrentPkgName() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BgBroadcastAccessibilityEvent:%s", this.LIZ);
    }

    public BgBroadcastAccessibilityEvent(String currentPkgName) {
        Intrinsics.checkNotNullParameter(currentPkgName, "currentPkgName");
        this.LIZ = currentPkgName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BgBroadcastAccessibilityEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((BgBroadcastAccessibilityEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
