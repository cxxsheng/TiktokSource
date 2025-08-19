package com.bytedance.ies.ugc.aweme.dito.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public class DitoSettings {

    @SerializedName("dito_node_merge_data_when_empty")
    public final boolean ditoMergeDataWhenEmpty;

    @SerializedName("fix_map_value_downgrade_to_string")
    public final boolean fixMapValueDowngradeToString;

    @SerializedName("enable_fix_nested_v2_scroll_error")
    public boolean fixNestedV2ScrollError;

    @SerializedName("dito_force_shut_down_switch_layout")
    public final boolean forceShutDownSwitchLayout;

    @SerializedName("dito_performance_plugin_parse_enclosing_class")
    public final boolean performancePluginParseEnclosingClass;

    @SerializedName("fix_dito_tree_node_insert_bug")
    public final boolean fixDitoTreeNodeInsertBug = true;

    @SerializedName("dito_nested_scroll_v2_enable")
    public final boolean useDitoRecyclerViewV2 = true;

    @SerializedName("use_dito_node_merge")
    public final boolean useDitoNodeMerge = true;

    @SerializedName("dito_optimize_root_post_runnable")
    public final boolean optimizeRootPostRunnable = true;

    @SerializedName("dito_pager_offscreen_limit")
    public final int pagerOffscreenLimit = 1;

    @SerializedName("dito_pager_multi_tab_fix")
    public final boolean pagerMultiTabFix = true;

    @SerializedName("dito_nested_click_fix")
    public final boolean fixNestedClickError = true;

    @SerializedName("dito_enable_move_float_node")
    public final boolean enableMoveFloatNode = true;

    @SerializedName("fix_parent_layout_requested")
    public final boolean fixParentLayoutRequested = true;

    @SerializedName("preset_size_cache_period")
    public final long presetSizeCachePeriod = 604800000;

    @SerializedName("disable_use_preset_height_cache_after_fmp")
    public final boolean disableUsePresetHeightCacheAfterFmp = true;

    @SerializedName("enable_multi_sticky")
    public final boolean enableMultiSticky = true;

    @SerializedName("enable_fix_stick_order")
    public boolean enableFixStickOrder = true;

    @SerializedName("enable_optimize_sub_stick_visible")
    public boolean enableOptimizeSubStickVisible = true;

    @SerializedName("enable_fix_reset_total_scroll_y")
    public boolean enableFixResetTotalScrollY = true;

    @SerializedName("enable_btm_params_to_lynx_data")
    public boolean enableBtmParamsToLynxData = true;

    @SerializedName("try_repeat_anchor_page_switch")
    public final boolean tryRepeatAnchorPageSwitch = true;

    @SerializedName("enable_btm_component_size_check")
    public boolean enableBtmComponentSizeCheck = true;

    @SerializedName("btm_component_max_watch_layout_ts")
    public long btmComponentMaxWatchLayoutTs = 5000;

    @SerializedName("enable_view_pager_full_height")
    public boolean enableViewPagerFullHeight = true;

    @SerializedName("decode_track_params_map_json_self")
    public final boolean decodeTrackParamsMapJsonSelf = true;

    @SerializedName("enable_new_stick_click")
    public final boolean enableNewStickClick = true;

    @SerializedName("enable_stick_sub_view_variable_height")
    public final boolean enableStickSubViewVariableHeight = true;

    @SerializedName("fix_dito_sub_stick_boundary")
    public final boolean fixDitoSubStickBoundary = true;

    @SerializedName("enable_child_intercept_scroll")
    public final boolean enableChildInterceptScroll = true;

    @SerializedName("allow_jsb_control_dito_scroll")
    public final boolean allowJsbControlDitoScroll = true;

    @SerializedName("allow_reset_to_bottom_edge_when_fling")
    public final boolean allowResetToBottomEdgeWhenFling = true;

    @SerializedName("enable_preload_dito_body_view")
    public final boolean enablePreloadDitoBodyView = true;

    public final boolean getAllowJsbControlDitoScroll() {
        return this.allowJsbControlDitoScroll;
    }

    public final boolean getAllowResetToBottomEdgeWhenFling() {
        return this.allowResetToBottomEdgeWhenFling;
    }

    public final long getBtmComponentMaxWatchLayoutTs() {
        return this.btmComponentMaxWatchLayoutTs;
    }

    public final boolean getDecodeTrackParamsMapJsonSelf() {
        return this.decodeTrackParamsMapJsonSelf;
    }

    public final boolean getDisableUsePresetHeightCacheAfterFmp() {
        return this.disableUsePresetHeightCacheAfterFmp;
    }

    public boolean getDitoMergeDataWhenEmpty() {
        return this.ditoMergeDataWhenEmpty;
    }

    public final boolean getEnableBtmComponentSizeCheck() {
        return this.enableBtmComponentSizeCheck;
    }

    public final boolean getEnableBtmParamsToLynxData() {
        return this.enableBtmParamsToLynxData;
    }

    public final boolean getEnableChildInterceptScroll() {
        return this.enableChildInterceptScroll;
    }

    public final boolean getEnableFixResetTotalScrollY() {
        return this.enableFixResetTotalScrollY;
    }

    public final boolean getEnableFixStickOrder() {
        return this.enableFixStickOrder;
    }

    public final boolean getEnableMoveFloatNode() {
        return this.enableMoveFloatNode;
    }

    public final boolean getEnableMultiSticky() {
        return this.enableMultiSticky;
    }

    public final boolean getEnableNewStickClick() {
        return this.enableNewStickClick;
    }

    public final boolean getEnableOptimizeSubStickVisible() {
        return this.enableOptimizeSubStickVisible;
    }

    public final boolean getEnablePreloadDitoBodyView() {
        return this.enablePreloadDitoBodyView;
    }

    public final boolean getEnableStickSubViewVariableHeight() {
        return this.enableStickSubViewVariableHeight;
    }

    public final boolean getEnableViewPagerFullHeight() {
        return this.enableViewPagerFullHeight;
    }

    public final boolean getFixDitoSubStickBoundary() {
        return this.fixDitoSubStickBoundary;
    }

    public boolean getFixDitoTreeNodeInsertBug() {
        return this.fixDitoTreeNodeInsertBug;
    }

    public final boolean getFixMapValueDowngradeToString() {
        return this.fixMapValueDowngradeToString;
    }

    public final boolean getFixNestedClickError() {
        return this.fixNestedClickError;
    }

    public final boolean getFixNestedV2ScrollError() {
        return this.fixNestedV2ScrollError;
    }

    public final boolean getFixParentLayoutRequested() {
        return this.fixParentLayoutRequested;
    }

    public final boolean getForceShutDownSwitchLayout() {
        return this.forceShutDownSwitchLayout;
    }

    public final boolean getOptimizeRootPostRunnable() {
        return this.optimizeRootPostRunnable;
    }

    public final boolean getPagerMultiTabFix() {
        return this.pagerMultiTabFix;
    }

    public final int getPagerOffscreenLimit() {
        return this.pagerOffscreenLimit;
    }

    public boolean getPerformancePluginParseEnclosingClass() {
        return this.performancePluginParseEnclosingClass;
    }

    public final long getPresetSizeCachePeriod() {
        return this.presetSizeCachePeriod;
    }

    public final boolean getTryRepeatAnchorPageSwitch() {
        return this.tryRepeatAnchorPageSwitch;
    }

    public boolean getUseDitoNodeMerge() {
        return this.useDitoNodeMerge;
    }

    public boolean getUseDitoRecyclerViewV2() {
        return this.useDitoRecyclerViewV2;
    }

    public final void setBtmComponentMaxWatchLayoutTs(long j) {
        this.btmComponentMaxWatchLayoutTs = j;
    }

    public final void setEnableBtmComponentSizeCheck(boolean z) {
        this.enableBtmComponentSizeCheck = z;
    }

    public final void setEnableBtmParamsToLynxData(boolean z) {
        this.enableBtmParamsToLynxData = z;
    }

    public final void setEnableFixResetTotalScrollY(boolean z) {
        this.enableFixResetTotalScrollY = z;
    }

    public final void setEnableFixStickOrder(boolean z) {
        this.enableFixStickOrder = z;
    }

    public final void setEnableOptimizeSubStickVisible(boolean z) {
        this.enableOptimizeSubStickVisible = z;
    }

    public final void setEnableViewPagerFullHeight(boolean z) {
        this.enableViewPagerFullHeight = z;
    }

    public final void setFixNestedV2ScrollError(boolean z) {
        this.fixNestedV2ScrollError = z;
    }
}
