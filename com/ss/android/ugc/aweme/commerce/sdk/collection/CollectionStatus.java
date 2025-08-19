package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CollectionStatus implements Serializable {

    @SerializedName("purchase_reason")
    public String purchaseReason;

    @SerializedName("purchase_status")
    public boolean purchaseStatus;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.purchaseStatus), this.purchaseReason};
    }

    public final CollectionStatus copy(boolean z, String purchaseReason) {
        Intrinsics.checkNotNullParameter(purchaseReason, "purchaseReason");
        return new CollectionStatus(z, purchaseReason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CollectionStatus) {
            return CheckNpe.checkEqual(((CollectionStatus) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CollectionStatus:%s,%s", getObjects());
    }

    public final String getPurchaseReason() {
        return this.purchaseReason;
    }

    public final boolean getPurchaseStatus() {
        return this.purchaseStatus;
    }

    public CollectionStatus() {
        this(false, "");
    }

    public final void setPurchaseStatus(boolean z) {
        this.purchaseStatus = z;
    }

    public final void setPurchaseReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseReason = str;
    }

    public CollectionStatus(boolean z, String purchaseReason) {
        Intrinsics.checkNotNullParameter(purchaseReason, "purchaseReason");
        this.purchaseStatus = z;
        this.purchaseReason = purchaseReason;
    }
}
