package com.bytedance.android.livesdkapi.depend.model.live;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes23.dex */
public final class EnterExtra {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnterExtra) {
            return CheckNpe.checkEqual(((EnterExtra) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterExtra:%s", LIZ());
    }

    public EnterExtra(boolean z) {
        this.LIZ = z;
    }
}
