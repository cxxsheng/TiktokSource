package com.bytedance.android.shopping.anchorv4.dto.meta;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PDPBusinessFlags implements Serializable {

    @SerializedName("pdp_optimize")
    public final Integer enablePDPOptimize;

    public final PDPBusinessFlags copy(Integer num) {
        return new PDPBusinessFlags(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PDPBusinessFlags) && Intrinsics.areEqual(this.enablePDPOptimize, ((PDPBusinessFlags) obj).enablePDPOptimize);
    }

    public int hashCode() {
        Integer num = this.enablePDPOptimize;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPBusinessFlags(enablePDPOptimize=");
        sb.append(this.enablePDPOptimize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getEnablePDPOptimize() {
        return this.enablePDPOptimize;
    }

    public PDPBusinessFlags() {
        this(null);
    }

    public PDPBusinessFlags(Integer num) {
        this.enablePDPOptimize = num;
    }
}
