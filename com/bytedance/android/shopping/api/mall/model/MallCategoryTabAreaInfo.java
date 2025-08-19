package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallCategoryTabAreaInfo {

    @SerializedName("mall_category_tab_area")
    public final MallCategoryTabArea mallCategoryTabArea;

    @SerializedName("tab_panel_config")
    public final TabPanelConfig tabPanelConfig;

    @SerializedName("ui_config")
    public final TabUIConfig tabUIConfig;

    public final MallCategoryTabAreaInfo copy(MallCategoryTabArea mallCategoryTabArea, TabPanelConfig tabPanelConfig, TabUIConfig tabUIConfig) {
        return new MallCategoryTabAreaInfo(mallCategoryTabArea, tabPanelConfig, tabUIConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTabAreaInfo)) {
            return false;
        }
        MallCategoryTabAreaInfo mallCategoryTabAreaInfo = (MallCategoryTabAreaInfo) obj;
        return Intrinsics.areEqual(this.mallCategoryTabArea, mallCategoryTabAreaInfo.mallCategoryTabArea) && Intrinsics.areEqual(this.tabPanelConfig, mallCategoryTabAreaInfo.tabPanelConfig) && Intrinsics.areEqual(this.tabUIConfig, mallCategoryTabAreaInfo.tabUIConfig);
    }

    public int hashCode() {
        MallCategoryTabArea mallCategoryTabArea = this.mallCategoryTabArea;
        int iHashCode = (mallCategoryTabArea == null ? 0 : mallCategoryTabArea.hashCode()) * 31;
        TabPanelConfig tabPanelConfig = this.tabPanelConfig;
        int iHashCode2 = (iHashCode + (tabPanelConfig == null ? 0 : tabPanelConfig.hashCode())) * 31;
        TabUIConfig tabUIConfig = this.tabUIConfig;
        return iHashCode2 + (tabUIConfig != null ? tabUIConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabAreaInfo(mallCategoryTabArea=");
        sb.append(this.mallCategoryTabArea);
        sb.append(", tabPanelConfig=");
        sb.append(this.tabPanelConfig);
        sb.append(", tabUIConfig=");
        sb.append(this.tabUIConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MallCategoryTabArea getMallCategoryTabArea() {
        return this.mallCategoryTabArea;
    }

    public final TabPanelConfig getTabPanelConfig() {
        return this.tabPanelConfig;
    }

    public final TabUIConfig getTabUIConfig() {
        return this.tabUIConfig;
    }

    public MallCategoryTabAreaInfo() {
        this(null, null, null);
    }

    public MallCategoryTabAreaInfo(MallCategoryTabArea mallCategoryTabArea, TabPanelConfig tabPanelConfig, TabUIConfig tabUIConfig) {
        this.mallCategoryTabArea = mallCategoryTabArea;
        this.tabPanelConfig = tabPanelConfig;
        this.tabUIConfig = tabUIConfig;
    }
}
