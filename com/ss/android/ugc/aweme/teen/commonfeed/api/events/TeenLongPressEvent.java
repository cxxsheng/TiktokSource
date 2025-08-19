package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenLongPressEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenLongPressEvent:%s", this.LIZ);
    }

    public TeenLongPressEvent(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenLongPressEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((TeenLongPressEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
