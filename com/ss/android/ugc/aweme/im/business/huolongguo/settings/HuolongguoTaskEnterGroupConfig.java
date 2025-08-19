package com.ss.android.ugc.aweme.im.business.huolongguo.settings;

import X.C1842400xw3;
import X.C1842470xwA;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes31.dex */
public final class HuolongguoTaskEnterGroupConfig {

    @SerializedName("create_group_limit")
    public final int createGroupLimit;

    @SerializedName("default_group_panel_guide_config")
    public final C1842400xw3 defaultGroupGuidePanelConfig;

    @SerializedName("default_group_panel_config")
    public final HuolongguoTaskGroupPanelConfig defaultGroupPanelConfig = new HuolongguoTaskGroupPanelConfig();

    @SerializedName("default_select_panel_guide_config_only_group")
    public final C1842400xw3 defaultSelectGuideOnlyGroupPanelConfig;

    @SerializedName("default_select_panel_guide_config")
    public final C1842400xw3 defaultSelectGuidePanelConfig;

    @SerializedName("disable_share_wechat_for_follow")
    public final String disableShareWechatForFollow;

    @SerializedName("disable_wechat")
    public final String disableWechat;

    @SerializedName("force_panel_type")
    public final String forcePanelType;

    @SerializedName("panel_list_optimization")
    public final Boolean panelListOptimization;

    @SerializedName("panel_type_adapter")
    public final List<String> panelTypeAdapter;

    @SerializedName("panel_type_pick_time_mock")
    public final Boolean panelTypePickTimePick;

    @SerializedName("task_configs")
    public final List<HuolongguoTaskGroupConfig> taskConfigs;

    public final int getCreateGroupLimit() {
        return this.createGroupLimit;
    }

    public final C1842400xw3 getDefaultGroupGuidePanelConfig() {
        return this.defaultGroupGuidePanelConfig;
    }

    public final HuolongguoTaskGroupPanelConfig getDefaultGroupPanelConfig() {
        return this.defaultGroupPanelConfig;
    }

    public final C1842400xw3 getDefaultSelectGuideOnlyGroupPanelConfig() {
        return this.defaultSelectGuideOnlyGroupPanelConfig;
    }

    public final C1842400xw3 getDefaultSelectGuidePanelConfig() {
        return this.defaultSelectGuidePanelConfig;
    }

    public final String getDisableShareWechatForFollow() {
        return this.disableShareWechatForFollow;
    }

    public final String getDisableWechat() {
        return this.disableWechat;
    }

    public final String getForcePanelType() {
        return this.forcePanelType;
    }

    public final Boolean getPanelListOptimization() {
        return this.panelListOptimization;
    }

    public final List<String> getPanelTypeAdapter() {
        return this.panelTypeAdapter;
    }

    public final Boolean getPanelTypePickTimePick() {
        return this.panelTypePickTimePick;
    }

    public final List<HuolongguoTaskGroupConfig> getTaskConfigs() {
        return this.taskConfigs;
    }

    public HuolongguoTaskEnterGroupConfig() {
        C1842400xw3 c1842400xw3 = new C1842400xw3();
        Boolean bool = Boolean.FALSE;
        c1842400xw3.LJ(bool);
        this.defaultGroupGuidePanelConfig = c1842400xw3;
        C1842400xw3 c1842400xw32 = new C1842400xw3();
        c1842400xw32.LJ(bool);
        this.defaultSelectGuidePanelConfig = c1842400xw32;
        C1842400xw3 c1842400xw33 = new C1842400xw3();
        c1842400xw33.LJ(bool);
        this.defaultSelectGuideOnlyGroupPanelConfig = c1842400xw33;
        this.panelTypeAdapter = C1842470xwA.LIZ;
        this.panelTypePickTimePick = bool;
        this.panelListOptimization = Boolean.TRUE;
        this.createGroupLimit = 2;
    }
}
