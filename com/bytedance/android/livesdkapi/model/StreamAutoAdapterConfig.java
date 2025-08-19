package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes48.dex */
public final class StreamAutoAdapterConfig {

    @SerializedName("disable_animator")
    public final boolean disableAnimator;

    @SerializedName("status_controller_opt")
    public final boolean statusControllerOpt;

    @SerializedName("enable")
    public final boolean enable = true;

    @SerializedName("head_safe_distance")
    public final float headSafeDistance = 0.04f;

    @SerializedName("black_list")
    public final List<String> blackPanelList = new ArrayList();

    @SerializedName("ui_optimize_dp")
    public final float uiOptimizeDp = 10.0f;

    @SerializedName("search_scene_fix")
    public final boolean searchSceneFix = true;

    @SerializedName("intercept_fold_screen")
    public final boolean interceptFold = true;

    @SerializedName("can_scroll_intercept")
    public final boolean canScrollIntercept = true;

    public final List<String> getBlackPanelList() {
        return this.blackPanelList;
    }

    public final boolean getCanScrollIntercept() {
        return this.canScrollIntercept;
    }

    public final boolean getDisableAnimator() {
        return this.disableAnimator;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final float getHeadSafeDistance() {
        return this.headSafeDistance;
    }

    public final boolean getInterceptFold() {
        return this.interceptFold;
    }

    public final boolean getSearchSceneFix() {
        return this.searchSceneFix;
    }

    public final boolean getStatusControllerOpt() {
        return this.statusControllerOpt;
    }

    public final float getUiOptimizeDp() {
        return this.uiOptimizeDp;
    }
}
