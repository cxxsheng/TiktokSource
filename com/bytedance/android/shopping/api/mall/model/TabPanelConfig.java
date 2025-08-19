package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TabPanelConfig {

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    public final TabPanelConfig copy(String str) {
        return new TabPanelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TabPanelConfig) && Intrinsics.areEqual(this.lynxSchema, ((TabPanelConfig) obj).lynxSchema);
    }

    public int hashCode() {
        String str = this.lynxSchema;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabPanelConfig(lynxSchema=");
        sb.append(this.lynxSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public TabPanelConfig() {
        this(null);
    }

    public TabPanelConfig(String str) {
        this.lynxSchema = str;
    }
}
