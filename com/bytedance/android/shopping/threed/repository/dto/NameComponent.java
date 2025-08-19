package com.bytedance.android.shopping.threed.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NameComponent extends CommerceBaseResponse {

    @SerializedName("name")
    public final String name;

    @SerializedName("schema")
    public final String schema;

    public final NameComponent copy(String str, String str2) {
        return new NameComponent(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NameComponent)) {
            return false;
        }
        NameComponent nameComponent = (NameComponent) obj;
        return Intrinsics.areEqual(this.name, nameComponent.name) && Intrinsics.areEqual(this.schema, nameComponent.schema);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NameComponent(name=");
        sb.append(this.name);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public NameComponent() {
        this(null, null);
    }

    public NameComponent(String str, String str2) {
        this.name = str;
        this.schema = str2;
    }
}
