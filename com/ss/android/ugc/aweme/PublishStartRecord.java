package com.ss.android.ugc.aweme;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishStartRecord {
    public final String creationId;
    public final String netId;

    private Object[] getObjects() {
        return new Object[]{this.netId, this.creationId};
    }

    public final PublishStartRecord copy(String netId, String creationId) {
        Intrinsics.checkNotNullParameter(netId, "netId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return new PublishStartRecord(netId, creationId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishStartRecord) {
            return CheckNpe.checkEqual(((PublishStartRecord) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PublishStartRecord:%s,%s", getObjects());
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getNetId() {
        return this.netId;
    }

    public PublishStartRecord(String netId, String creationId) {
        Intrinsics.checkNotNullParameter(netId, "netId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.netId = netId;
        this.creationId = creationId;
    }
}
