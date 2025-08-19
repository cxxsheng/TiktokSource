package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ComponentSize implements Serializable {

    @SerializedName("size")
    public final Integer size;

    @SerializedName("type")
    public final Integer type;

    public final ComponentSize copy(Integer num, Integer num2) {
        return new ComponentSize(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentSize)) {
            return false;
        }
        ComponentSize componentSize = (ComponentSize) obj;
        return Intrinsics.areEqual(this.type, componentSize.type) && Intrinsics.areEqual(this.size, componentSize.size);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.size;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentSize(type=");
        sb.append(this.type);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getSize() {
        return this.size;
    }

    public final Integer getType() {
        return this.type;
    }

    public ComponentSize() {
        this(null, null);
    }

    public ComponentSize(Integer num, Integer num2) {
        this.type = num;
        this.size = num2;
    }
}
