package com.bytedance.iesgurd.meta;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes17.dex */
public final class UltraUpdateResource {

    @SerializedName("domains")
    public final List<String> domains;

    @SerializedName("resource_prefix")
    public String resourcePrefix;

    @SerializedName("schema")
    public final String schema;

    private Object[] getObjects() {
        return new Object[]{this.schema, this.domains, this.resourcePrefix};
    }

    public final UltraUpdateResource copy(String str, List<String> list, String str2) {
        return new UltraUpdateResource(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UltraUpdateResource) {
            return CheckNpe.checkEqual(((UltraUpdateResource) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UltraUpdateResource:%s,%s,%s", getObjects());
    }

    public final List<String> getDomains() {
        return this.domains;
    }

    public final String getResourcePrefix() {
        return this.resourcePrefix;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setResourcePrefix(String str) {
        this.resourcePrefix = str;
    }

    public UltraUpdateResource(String str, List<String> list, String str2) {
        this.schema = str;
        this.domains = list;
        this.resourcePrefix = str2;
    }

    public final String getUrl(int i, String str, String str2) {
        String strRelease = this.domains.get(i);
        if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, "/", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(this.resourcePrefix, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("/");
            strRelease = StringBuilderCache.release(sb);
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(this.resourcePrefix, "/", false, 2, null)) {
            String str3 = this.resourcePrefix;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append("/");
            this.resourcePrefix = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.schema);
        sb3.append("://");
        sb3.append(strRelease);
        sb3.append(this.resourcePrefix);
        sb3.append(str);
        sb3.append('/');
        sb3.append(str2);
        return StringBuilderCache.release(sb3);
    }
}
