package com.ss.android.ugc.aweme.miniapp_api.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SchemaDecodeData {

    @SerializedName("schema")
    public String schema;

    public final SchemaDecodeData copy(String str) {
        return new SchemaDecodeData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SchemaDecodeData) && Intrinsics.areEqual(this.schema, ((SchemaDecodeData) obj).schema);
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
        sb.append("SchemaDecodeData(schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public SchemaDecodeData() {
        this(null);
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public SchemaDecodeData(String str) {
        this.schema = str;
    }
}
