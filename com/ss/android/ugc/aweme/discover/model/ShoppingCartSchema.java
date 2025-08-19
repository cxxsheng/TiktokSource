package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShoppingCartSchema implements Serializable {

    @SerializedName("type")
    public final Integer type;

    @SerializedName("value")
    public final String value;

    public final ShoppingCartSchema copy(Integer num, String str) {
        return new ShoppingCartSchema(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShoppingCartSchema)) {
            return false;
        }
        ShoppingCartSchema shoppingCartSchema = (ShoppingCartSchema) obj;
        return Intrinsics.areEqual(this.type, shoppingCartSchema.type) && Intrinsics.areEqual(this.value, shoppingCartSchema.value);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.value;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingCartSchema(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public ShoppingCartSchema() {
        this(null, null);
    }

    public ShoppingCartSchema(Integer num, String str) {
        this.type = num;
        this.value = str;
    }
}
