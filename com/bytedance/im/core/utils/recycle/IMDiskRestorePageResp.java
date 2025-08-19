package com.bytedance.im.core.utils.recycle;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMDiskRestorePageResp {
    public final List<Conversation> LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMDiskRestorePageResp) {
            return CheckNpe.checkEqual(((IMDiskRestorePageResp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMDiskRestorePageResp:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IMDiskRestorePageResp(List<? extends Conversation> convList, long j, boolean z) {
        Intrinsics.checkNotNullParameter(convList, "convList");
        this.LIZ = convList;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
