package com.bytedance.android.shopping.anchorv4.components.topbanner;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SellPointMeta implements Serializable {

    @SerializedName("schema")
    public final String schema;

    public final SellPointMeta copy(String str) {
        return new SellPointMeta(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SellPointMeta) && Intrinsics.areEqual(this.schema, ((SellPointMeta) obj).schema);
    }

    public int hashCode() {
        String str = this.schema;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SellPointMeta(schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public SellPointMeta() {
        this(null);
    }

    public SellPointMeta(String str) {
        this.schema = str;
    }
}
