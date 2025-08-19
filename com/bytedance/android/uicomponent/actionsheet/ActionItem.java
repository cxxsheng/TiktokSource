package com.bytedance.android.uicomponent.actionsheet;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ActionItem {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActionItem) {
            return CheckNpe.checkEqual(((ActionItem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionItem:%s,%s,%s", LIZ());
    }

    public ActionItem(int i, String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = z;
    }
}
