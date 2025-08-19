package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShoppingCartPidBind implements Serializable {

    @SerializedName("type")
    public final Integer type;

    @SerializedName("value")
    public final String value;

    public final ShoppingCartPidBind copy(Integer num, String str) {
        return new ShoppingCartPidBind(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShoppingCartPidBind)) {
            return false;
        }
        ShoppingCartPidBind shoppingCartPidBind = (ShoppingCartPidBind) obj;
        return Intrinsics.areEqual(this.type, shoppingCartPidBind.type) && Intrinsics.areEqual(this.value, shoppingCartPidBind.value);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.value;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingCartPidBind(type=");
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

    public ShoppingCartPidBind() {
        this(null, null);
    }

    public ShoppingCartPidBind(Integer num, String str) {
        this.type = num;
        this.value = str;
    }
}
