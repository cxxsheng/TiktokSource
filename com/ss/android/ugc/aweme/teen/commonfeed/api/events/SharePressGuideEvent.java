package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SharePressGuideEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharePressGuideEvent:%s", this.LIZ);
    }

    public SharePressGuideEvent(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.LIZ = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharePressGuideEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((SharePressGuideEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
