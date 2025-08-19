package com.bytedance.android.shopping.anchorv3.dualstream.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DualStreamParams implements Serializable {
    public final String productId;

    public final DualStreamParams copy(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return new DualStreamParams(productId);
    }

    public final String getProductId() {
        return this.productId;
    }

    public DualStreamParams() {
        this("0");
    }

    public int hashCode() {
        return Objects.hash(this.productId);
    }

    public String toString() {
        return CheckNpe.toStringFormat("DualStreamParams:%s", this.productId);
    }

    public DualStreamParams(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.productId = productId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualStreamParams)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((DualStreamParams) obj).productId}, new Object[]{this.productId});
    }
}
