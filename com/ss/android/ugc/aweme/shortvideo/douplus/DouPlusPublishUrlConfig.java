package com.ss.android.ugc.aweme.shortvideo.douplus;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DouPlusPublishUrlConfig {

    @SerializedName("schema_query_params")
    public final JsonObject schema_query_params;

    @SerializedName("url")
    public final String url;

    public final DouPlusPublishUrlConfig copy(String str, JsonObject jsonObject) {
        return new DouPlusPublishUrlConfig(str, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DouPlusPublishUrlConfig)) {
            return false;
        }
        DouPlusPublishUrlConfig douPlusPublishUrlConfig = (DouPlusPublishUrlConfig) obj;
        return Intrinsics.areEqual(this.url, douPlusPublishUrlConfig.url) && Intrinsics.areEqual(this.schema_query_params, douPlusPublishUrlConfig.schema_query_params);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonObject jsonObject = this.schema_query_params;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouPlusPublishUrlConfig(url=");
        sb.append(this.url);
        sb.append(", schema_query_params=");
        sb.append(this.schema_query_params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject getSchema_query_params() {
        return this.schema_query_params;
    }

    public final String getUrl() {
        return this.url;
    }

    public DouPlusPublishUrlConfig() {
        this(null, null);
    }

    public DouPlusPublishUrlConfig(String str, JsonObject jsonObject) {
        this.url = str;
        this.schema_query_params = jsonObject;
    }
}
