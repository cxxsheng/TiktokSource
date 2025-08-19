package com.bytedance.android.xr.group.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AckRequest {
    public String sequence_id;

    private Object[] getObjects() {
        return new Object[]{this.sequence_id};
    }

    public final AckRequest copy(String sequence_id) {
        Intrinsics.checkNotNullParameter(sequence_id, "sequence_id");
        return new AckRequest(sequence_id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AckRequest) {
            return CheckNpe.checkEqual(((AckRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AckRequest:%s", getObjects());
    }

    public final String getSequence_id() {
        return this.sequence_id;
    }

    public final void setSequence_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sequence_id = str;
    }

    public AckRequest(String sequence_id) {
        Intrinsics.checkNotNullParameter(sequence_id, "sequence_id");
        this.sequence_id = sequence_id;
    }
}
