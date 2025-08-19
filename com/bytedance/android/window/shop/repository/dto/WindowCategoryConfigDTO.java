package com.bytedance.android.window.shop.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowCategoryConfigDTO {

    @SerializedName("category_tab_type")
    public final Integer LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowCategoryConfigDTO)) {
            return false;
        }
        WindowCategoryConfigDTO windowCategoryConfigDTO = (WindowCategoryConfigDTO) obj;
        return Intrinsics.areEqual(this.LIZ, windowCategoryConfigDTO.LIZ) && Intrinsics.areEqual(this.LIZIZ, windowCategoryConfigDTO.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCategoryConfigDTO(categoryTabType=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public WindowCategoryConfigDTO() {
        this(null, null);
    }

    public WindowCategoryConfigDTO(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
