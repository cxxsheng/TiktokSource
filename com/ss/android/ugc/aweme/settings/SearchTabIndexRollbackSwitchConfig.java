package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchTabIndexRollbackSwitchConfig {

    @SerializedName("ec_search_has_tab")
    public final List<String> ecSearchHasTabOpen;

    @SerializedName("ec_search_historical_word_one_click")
    public final boolean ecSearchHistoricalWordOneClick;

    @SerializedName("ec_search_need_mutli_tab")
    public final boolean ecSearchNeedMutliTab;

    @SerializedName("ec_search_tab_can_scroll")
    public final boolean ecSearchTabCanScroll;

    @SerializedName("ec_search_tab_can_scroll_from_page_type")
    public final List<Integer> ecSearchTabCanScrollFromPageType;

    @SerializedName("ec_search_vh_preload_task")
    public final boolean ecSearchVhPreloadTask;

    @SerializedName("search_tab_index_rollback_enable")
    public final boolean enable;

    @SerializedName("mob_tab_switch_open")
    public final boolean mobTabSwitchOpen;

    @SerializedName("open_preload_on_goods_tab")
    public final boolean openPreloadOnGoodsTab;

    @SerializedName("open_reload_on_goods_tab")
    public final boolean openReloadOnGoodsTab;

    @SerializedName("prefetch_rollback_switch")
    public final boolean prefetchRollbackSwitch;

    @SerializedName("repair_tab_creation_switch")
    public final boolean repairTabCreationSwitch;

    @SerializedName("search_hide_default_tab")
    public final boolean searchHideDefaultTab;

    @SerializedName("when_switch_tab_can_release")
    public final boolean whenSwitchTabCanRelease;

    public final SearchTabIndexRollbackSwitchConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, List<String> list, boolean z9, List<Integer> list2, boolean z10, boolean z11, boolean z12) {
        return new SearchTabIndexRollbackSwitchConfig(z, z2, z3, z4, z5, z6, z7, z8, list, z9, list2, z10, z11, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchTabIndexRollbackSwitchConfig)) {
            return false;
        }
        SearchTabIndexRollbackSwitchConfig searchTabIndexRollbackSwitchConfig = (SearchTabIndexRollbackSwitchConfig) obj;
        return this.enable == searchTabIndexRollbackSwitchConfig.enable && this.searchHideDefaultTab == searchTabIndexRollbackSwitchConfig.searchHideDefaultTab && this.openPreloadOnGoodsTab == searchTabIndexRollbackSwitchConfig.openPreloadOnGoodsTab && this.openReloadOnGoodsTab == searchTabIndexRollbackSwitchConfig.openReloadOnGoodsTab && this.whenSwitchTabCanRelease == searchTabIndexRollbackSwitchConfig.whenSwitchTabCanRelease && this.mobTabSwitchOpen == searchTabIndexRollbackSwitchConfig.mobTabSwitchOpen && this.ecSearchVhPreloadTask == searchTabIndexRollbackSwitchConfig.ecSearchVhPreloadTask && this.ecSearchNeedMutliTab == searchTabIndexRollbackSwitchConfig.ecSearchNeedMutliTab && Intrinsics.areEqual(this.ecSearchHasTabOpen, searchTabIndexRollbackSwitchConfig.ecSearchHasTabOpen) && this.ecSearchTabCanScroll == searchTabIndexRollbackSwitchConfig.ecSearchTabCanScroll && Intrinsics.areEqual(this.ecSearchTabCanScrollFromPageType, searchTabIndexRollbackSwitchConfig.ecSearchTabCanScrollFromPageType) && this.prefetchRollbackSwitch == searchTabIndexRollbackSwitchConfig.prefetchRollbackSwitch && this.repairTabCreationSwitch == searchTabIndexRollbackSwitchConfig.repairTabCreationSwitch && this.ecSearchHistoricalWordOneClick == searchTabIndexRollbackSwitchConfig.ecSearchHistoricalWordOneClick;
    }

    public int hashCode() {
        int i = (((((((((((((((this.enable ? 1231 : 1237) * 31) + (this.searchHideDefaultTab ? 1231 : 1237)) * 31) + (this.openPreloadOnGoodsTab ? 1231 : 1237)) * 31) + (this.openReloadOnGoodsTab ? 1231 : 1237)) * 31) + (this.whenSwitchTabCanRelease ? 1231 : 1237)) * 31) + (this.mobTabSwitchOpen ? 1231 : 1237)) * 31) + (this.ecSearchVhPreloadTask ? 1231 : 1237)) * 31) + (this.ecSearchNeedMutliTab ? 1231 : 1237)) * 31;
        List<String> list = this.ecSearchHasTabOpen;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + (this.ecSearchTabCanScroll ? 1231 : 1237)) * 31;
        List<Integer> list2 = this.ecSearchTabCanScrollFromPageType;
        return ((((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.prefetchRollbackSwitch ? 1231 : 1237)) * 31) + (this.repairTabCreationSwitch ? 1231 : 1237)) * 31) + (this.ecSearchHistoricalWordOneClick ? 1231 : 1237);
    }

    public String toString() {
        return "SearchTabIndexRollbackSwitchConfig(enable=" + this.enable + ", searchHideDefaultTab=" + this.searchHideDefaultTab + ", openPreloadOnGoodsTab=" + this.openPreloadOnGoodsTab + ", openReloadOnGoodsTab=" + this.openReloadOnGoodsTab + ", whenSwitchTabCanRelease=" + this.whenSwitchTabCanRelease + ", mobTabSwitchOpen=" + this.mobTabSwitchOpen + ", ecSearchVhPreloadTask=" + this.ecSearchVhPreloadTask + ", ecSearchNeedMutliTab=" + this.ecSearchNeedMutliTab + ", ecSearchHasTabOpen=" + this.ecSearchHasTabOpen + ", ecSearchTabCanScroll=" + this.ecSearchTabCanScroll + ", ecSearchTabCanScrollFromPageType=" + this.ecSearchTabCanScrollFromPageType + ", prefetchRollbackSwitch=" + this.prefetchRollbackSwitch + ", repairTabCreationSwitch=" + this.repairTabCreationSwitch + ", ecSearchHistoricalWordOneClick=" + this.ecSearchHistoricalWordOneClick + ')';
    }

    public final List<String> getEcSearchHasTabOpen() {
        return this.ecSearchHasTabOpen;
    }

    public final boolean getEcSearchHistoricalWordOneClick() {
        return this.ecSearchHistoricalWordOneClick;
    }

    public final boolean getEcSearchNeedMutliTab() {
        return this.ecSearchNeedMutliTab;
    }

    public final boolean getEcSearchTabCanScroll() {
        return this.ecSearchTabCanScroll;
    }

    public final List<Integer> getEcSearchTabCanScrollFromPageType() {
        return this.ecSearchTabCanScrollFromPageType;
    }

    public final boolean getEcSearchVhPreloadTask() {
        return this.ecSearchVhPreloadTask;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getMobTabSwitchOpen() {
        return this.mobTabSwitchOpen;
    }

    public final boolean getOpenPreloadOnGoodsTab() {
        return this.openPreloadOnGoodsTab;
    }

    public final boolean getOpenReloadOnGoodsTab() {
        return this.openReloadOnGoodsTab;
    }

    public final boolean getPrefetchRollbackSwitch() {
        return this.prefetchRollbackSwitch;
    }

    public final boolean getRepairTabCreationSwitch() {
        return this.repairTabCreationSwitch;
    }

    public final boolean getSearchHideDefaultTab() {
        return this.searchHideDefaultTab;
    }

    public final boolean getWhenSwitchTabCanRelease() {
        return this.whenSwitchTabCanRelease;
    }

    public SearchTabIndexRollbackSwitchConfig() {
        this(true, true, true, true, true, true, true, true, new ArrayList(), true, new ArrayList(), true, true, true);
    }

    public SearchTabIndexRollbackSwitchConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, List<String> list, boolean z9, List<Integer> list2, boolean z10, boolean z11, boolean z12) {
        this.enable = z;
        this.searchHideDefaultTab = z2;
        this.openPreloadOnGoodsTab = z3;
        this.openReloadOnGoodsTab = z4;
        this.whenSwitchTabCanRelease = z5;
        this.mobTabSwitchOpen = z6;
        this.ecSearchVhPreloadTask = z7;
        this.ecSearchNeedMutliTab = z8;
        this.ecSearchHasTabOpen = list;
        this.ecSearchTabCanScroll = z9;
        this.ecSearchTabCanScrollFromPageType = list2;
        this.prefetchRollbackSwitch = z10;
        this.repairTabCreationSwitch = z11;
        this.ecSearchHistoricalWordOneClick = z12;
    }
}
