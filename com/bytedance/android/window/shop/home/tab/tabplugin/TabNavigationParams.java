package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.C606660Nk5;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabNavigationParams implements Serializable {
    public static final C606660Nk5 Companion = new C606660Nk5();
    public final WindowNavigationParam<String> categoryId;
    public final WindowNavigationParam<String> childCategoryVO;
    public final WindowNavigationParam<String> forceInsertInfo;
    public final Long sortType;
    public final String subCategoryId;
    public final Integer targetTabType;

    public final TabNavigationParams copy(WindowNavigationParam<String> windowNavigationParam, Long l, WindowNavigationParam<String> windowNavigationParam2, String str, Integer num, WindowNavigationParam<String> childCategoryVO) {
        Intrinsics.checkNotNullParameter(childCategoryVO, "childCategoryVO");
        return new TabNavigationParams(windowNavigationParam, l, windowNavigationParam2, str, num, childCategoryVO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabNavigationParams)) {
            return false;
        }
        TabNavigationParams tabNavigationParams = (TabNavigationParams) obj;
        return Intrinsics.areEqual(this.forceInsertInfo, tabNavigationParams.forceInsertInfo) && Intrinsics.areEqual(this.sortType, tabNavigationParams.sortType) && Intrinsics.areEqual(this.categoryId, tabNavigationParams.categoryId) && Intrinsics.areEqual(this.subCategoryId, tabNavigationParams.subCategoryId) && Intrinsics.areEqual(this.targetTabType, tabNavigationParams.targetTabType) && Intrinsics.areEqual(this.childCategoryVO, tabNavigationParams.childCategoryVO);
    }

    public int hashCode() {
        WindowNavigationParam<String> windowNavigationParam = this.forceInsertInfo;
        int iHashCode = (windowNavigationParam == null ? 0 : windowNavigationParam.hashCode()) * 31;
        Long l = this.sortType;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        WindowNavigationParam<String> windowNavigationParam2 = this.categoryId;
        int iHashCode3 = (iHashCode2 + (windowNavigationParam2 == null ? 0 : windowNavigationParam2.hashCode())) * 31;
        String str = this.subCategoryId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.targetTabType;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + this.childCategoryVO.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabNavigationParams(forceInsertInfo=");
        sb.append(this.forceInsertInfo);
        sb.append(", sortType=");
        sb.append(this.sortType);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", subCategoryId=");
        sb.append(this.subCategoryId);
        sb.append(", targetTabType=");
        sb.append(this.targetTabType);
        sb.append(", childCategoryVO=");
        sb.append(this.childCategoryVO);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final WindowNavigationParam<String> getCategoryId() {
        return this.categoryId;
    }

    public final WindowNavigationParam<String> getChildCategoryVO() {
        return this.childCategoryVO;
    }

    public final WindowNavigationParam<String> getForceInsertInfo() {
        return this.forceInsertInfo;
    }

    public final Long getSortType() {
        return this.sortType;
    }

    public final String getSubCategoryId() {
        return this.subCategoryId;
    }

    public final Integer getTargetTabType() {
        return this.targetTabType;
    }

    public TabNavigationParams(WindowNavigationParam<String> windowNavigationParam, Long l, WindowNavigationParam<String> windowNavigationParam2, String str, Integer num, WindowNavigationParam<String> childCategoryVO) {
        Intrinsics.checkNotNullParameter(childCategoryVO, "childCategoryVO");
        this.forceInsertInfo = windowNavigationParam;
        this.sortType = l;
        this.categoryId = windowNavigationParam2;
        this.subCategoryId = str;
        this.targetTabType = num;
        this.childCategoryVO = childCategoryVO;
    }
}
