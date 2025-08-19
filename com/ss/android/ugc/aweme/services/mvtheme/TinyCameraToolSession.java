package com.ss.android.ugc.aweme.services.mvtheme;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TinyCameraToolSession {
    public final String creationId;
    public final String shootEnterFrom;
    public final String shootWay;

    private Object[] getObjects() {
        return new Object[]{this.shootEnterFrom, this.shootWay, this.creationId};
    }

    public final TinyCameraToolSession copy(String shootEnterFrom, String shootWay, String creationId) {
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return new TinyCameraToolSession(shootEnterFrom, shootWay, creationId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TinyCameraToolSession) {
            return CheckNpe.checkEqual(((TinyCameraToolSession) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TinyCameraToolSession:%s,%s,%s", getObjects());
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public TinyCameraToolSession(String shootEnterFrom, String shootWay, String creationId) {
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.shootEnterFrom = shootEnterFrom;
        this.shootWay = shootWay;
        this.creationId = creationId;
    }
}
