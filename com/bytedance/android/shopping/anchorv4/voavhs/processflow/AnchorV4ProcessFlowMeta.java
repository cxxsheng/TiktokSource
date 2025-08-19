package com.bytedance.android.shopping.anchorv4.voavhs.processflow;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ProcessFlowMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4ProcessFlowBusinessMeta businessMeta;

    public final AnchorV4ProcessFlowMeta copy(AnchorV4ProcessFlowBusinessMeta anchorV4ProcessFlowBusinessMeta) {
        return new AnchorV4ProcessFlowMeta(anchorV4ProcessFlowBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnchorV4ProcessFlowMeta) && Intrinsics.areEqual(this.businessMeta, ((AnchorV4ProcessFlowMeta) obj).businessMeta);
    }

    public int hashCode() {
        AnchorV4ProcessFlowBusinessMeta anchorV4ProcessFlowBusinessMeta = this.businessMeta;
        if (anchorV4ProcessFlowBusinessMeta == null) {
            return 0;
        }
        return anchorV4ProcessFlowBusinessMeta.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ProcessFlowMeta(businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4ProcessFlowBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public AnchorV4ProcessFlowMeta() {
        this(null);
    }

    public AnchorV4ProcessFlowMeta(AnchorV4ProcessFlowBusinessMeta anchorV4ProcessFlowBusinessMeta) {
        this.businessMeta = anchorV4ProcessFlowBusinessMeta;
    }
}
