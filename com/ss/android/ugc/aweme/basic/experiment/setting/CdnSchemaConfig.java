package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CdnSchemaConfig {

    @SerializedName("custom_schema")
    public HashMap<String, String> customSchema;

    @SerializedName("default_schema")
    public String defaultSchema;

    public final CdnSchemaConfig copy(String str, HashMap<String, String> map) {
        return new CdnSchemaConfig(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CdnSchemaConfig)) {
            return false;
        }
        CdnSchemaConfig cdnSchemaConfig = (CdnSchemaConfig) obj;
        return Intrinsics.areEqual(this.defaultSchema, cdnSchemaConfig.defaultSchema) && Intrinsics.areEqual(this.customSchema, cdnSchemaConfig.customSchema);
    }

    public int hashCode() {
        String str = this.defaultSchema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HashMap<String, String> map = this.customSchema;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CdnSchemaConfig(defaultSchema=");
        sb.append(this.defaultSchema);
        sb.append(", customSchema=");
        sb.append(this.customSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> getCustomSchema() {
        return this.customSchema;
    }

    public final String getDefaultSchema() {
        return this.defaultSchema;
    }

    public CdnSchemaConfig() {
        this(null, null);
    }

    public final void setCustomSchema(HashMap<String, String> map) {
        this.customSchema = map;
    }

    public final void setDefaultSchema(String str) {
        this.defaultSchema = str;
    }

    public CdnSchemaConfig(String str, HashMap<String, String> map) {
        this.defaultSchema = str;
        this.customSchema = map;
    }
}
