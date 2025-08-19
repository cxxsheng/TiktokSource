package com.bytedance.android.shopping.anchorv4.nav.controls;

import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CustomMeta implements Serializable {

    @JsonAdapter(JsonToStringAdapter.class)
    public final String data;
    public final String schema;

    public final CustomMeta copy(String str, String str2) {
        return new CustomMeta(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomMeta)) {
            return false;
        }
        CustomMeta customMeta = (CustomMeta) obj;
        return Intrinsics.areEqual(this.schema, customMeta.schema) && Intrinsics.areEqual(this.data, customMeta.data);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.data;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomMeta(schema=");
        sb.append(this.schema);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final String getSchema() {
        return this.schema;
    }

    public CustomMeta() {
        this(null, null);
    }

    public CustomMeta(String str, String str2) {
        this.schema = str;
        this.data = str2;
    }
}
