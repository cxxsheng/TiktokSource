package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallCategoryTabArea {

    @SerializedName("default_tab")
    public final String defaultTab;

    @SerializedName("mall_category_tab_list")
    public final List<MallCategoryTab> mallCategoryTabList;

    @SerializedName("max_font_len")
    public final Integer maxFontLen;

    @SerializedName("top_tab")
    public final String topTab;

    public final MallCategoryTabArea copy(List<MallCategoryTab> list, String str, String str2, Integer num) {
        return new MallCategoryTabArea(list, str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTabArea)) {
            return false;
        }
        MallCategoryTabArea mallCategoryTabArea = (MallCategoryTabArea) obj;
        return Intrinsics.areEqual(this.mallCategoryTabList, mallCategoryTabArea.mallCategoryTabList) && Intrinsics.areEqual(this.defaultTab, mallCategoryTabArea.defaultTab) && Intrinsics.areEqual(this.topTab, mallCategoryTabArea.topTab) && Intrinsics.areEqual(this.maxFontLen, mallCategoryTabArea.maxFontLen);
    }

    public int hashCode() {
        List<MallCategoryTab> list = this.mallCategoryTabList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.defaultTab;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.topTab;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.maxFontLen;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabArea(mallCategoryTabList=");
        sb.append(this.mallCategoryTabList);
        sb.append(", defaultTab=");
        sb.append(this.defaultTab);
        sb.append(", topTab=");
        sb.append(this.topTab);
        sb.append(", maxFontLen=");
        sb.append(this.maxFontLen);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultTab() {
        return this.defaultTab;
    }

    public final List<MallCategoryTab> getMallCategoryTabList() {
        return this.mallCategoryTabList;
    }

    public final Integer getMaxFontLen() {
        return this.maxFontLen;
    }

    public final String getTopTab() {
        return this.topTab;
    }

    public MallCategoryTabArea() {
        this(null, null, null, null);
    }

    public MallCategoryTabArea(List<MallCategoryTab> list, String str, String str2, Integer num) {
        this.mallCategoryTabList = list;
        this.defaultTab = str;
        this.topTab = str2;
        this.maxFontLen = num;
    }
}
