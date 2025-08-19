package com.bytedance.android.window.shop.home.tab.common;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CategoryRequestParamKey implements WindowTabRequestParamKey {
    public final String categoryId;
    public final Integer tabType;

    public final CategoryRequestParamKey copy(String categoryId, Integer num) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return new CategoryRequestParamKey(categoryId, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryRequestParamKey)) {
            return false;
        }
        CategoryRequestParamKey categoryRequestParamKey = (CategoryRequestParamKey) obj;
        return Intrinsics.areEqual(this.categoryId, categoryRequestParamKey.categoryId) && Intrinsics.areEqual(this.tabType, categoryRequestParamKey.tabType);
    }

    public int hashCode() {
        int iHashCode = this.categoryId.hashCode() * 31;
        Integer num = this.tabType;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryRequestParamKey(categoryId=");
        sb.append(this.categoryId);
        sb.append(", tabType=");
        sb.append(this.tabType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public CategoryRequestParamKey(String categoryId, Integer num) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.categoryId = categoryId;
        this.tabType = num;
    }
}
