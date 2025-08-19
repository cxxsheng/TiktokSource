package com.ss.android.ugc.aweme.im.service.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ImFastReplyDialogEvent {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImFastReplyDialogEvent) {
            return CheckNpe.checkEqual(((ImFastReplyDialogEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImFastReplyDialogEvent:%s,%s", LIZ());
    }

    public final boolean getShow() {
        return this.LIZ;
    }

    public ImFastReplyDialogEvent(boolean z, String curAid) {
        Intrinsics.checkNotNullParameter(curAid, "curAid");
        this.LIZ = z;
        this.LIZIZ = curAid;
    }
}
