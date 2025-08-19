package com.ss.android.ugc.aweme.draft.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class DraftLoadFrom {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DraftLoadFrom) {
            return CheckNpe.checkEqual(((DraftLoadFrom) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DraftLoadFrom:%s,%s", LIZ());
    }

    public final int getEditDraftFrom() {
        return this.LIZ;
    }

    public final boolean isManual() {
        return this.LIZIZ;
    }

    public DraftLoadFrom(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
