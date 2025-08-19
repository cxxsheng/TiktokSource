package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SchemaQueryValue {

    @SerializedName("query_key")
    public final String queryKey;

    @SerializedName("query_value")
    public final String queryValue;

    public final SchemaQueryValue copy(String str, String str2) {
        return new SchemaQueryValue(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaQueryValue)) {
            return false;
        }
        SchemaQueryValue schemaQueryValue = (SchemaQueryValue) obj;
        return Intrinsics.areEqual(this.queryKey, schemaQueryValue.queryKey) && Intrinsics.areEqual(this.queryValue, schemaQueryValue.queryValue);
    }

    public int hashCode() {
        String str = this.queryKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.queryValue;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaQueryValue(queryKey=");
        sb.append(this.queryKey);
        sb.append(", queryValue=");
        sb.append(this.queryValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getQueryKey() {
        return this.queryKey;
    }

    public final String getQueryValue() {
        return this.queryValue;
    }

    public SchemaQueryValue() {
        this(null, null);
    }

    public SchemaQueryValue(String str, String str2) {
        this.queryKey = str;
        this.queryValue = str2;
    }
}
