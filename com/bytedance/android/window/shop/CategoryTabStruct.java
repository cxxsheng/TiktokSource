package com.bytedance.android.window.shop;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CategoryTabStruct implements Serializable {
    public final String id;
    public final String name;
    public final Integer type;

    public final CategoryTabStruct copy(String id, String str, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new CategoryTabStruct(id, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryTabStruct)) {
            return false;
        }
        CategoryTabStruct categoryTabStruct = (CategoryTabStruct) obj;
        return Intrinsics.areEqual(this.id, categoryTabStruct.id) && Intrinsics.areEqual(this.name, categoryTabStruct.name) && Intrinsics.areEqual(this.type, categoryTabStruct.type);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.type;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryTabStruct(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getType() {
        return this.type;
    }

    public CategoryTabStruct(String id, String str, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.name = str;
        this.type = num;
    }
}
