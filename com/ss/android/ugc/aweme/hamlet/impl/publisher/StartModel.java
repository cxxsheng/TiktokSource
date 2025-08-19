package com.ss.android.ugc.aweme.hamlet.impl.publisher;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StartModel implements Serializable {
    public final String creationId;

    public final StartModel copy(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return new StartModel(creationId);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public int hashCode() {
        return Objects.hash(this.creationId);
    }

    public String toString() {
        return CheckNpe.toStringFormat("StartModel:%s", this.creationId);
    }

    public StartModel(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.creationId = creationId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartModel)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((StartModel) obj).creationId}, new Object[]{this.creationId});
    }
}
