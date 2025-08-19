package com.ss.android.ugc.aweme.im.business.huolongguo.settings;

import X.C1842400xw3;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes31.dex */
public final class HuolongguoTaskGroupConfig {

    @SerializedName("enable_enter_chat_animator")
    public final Boolean enableEnterChatAnimator;

    @SerializedName("group_panel_config")
    public final HuolongguoTaskGroupPanelConfig groupPanelConfig;

    @SerializedName("group_panel_guide_config")
    public final C1842400xw3 groupPanelGuideConfig;

    @SerializedName("select_panel_guide_config")
    public final C1842400xw3 selectPanelGuideConfig;

    @SerializedName("select_panel_guide_config_only_group")
    public final C1842400xw3 selectPanelOnlyGroupGuideConfig;

    @SerializedName("task_type")
    public final String taskType = "";

    @SerializedName("name")
    public final String name = "others";

    public final Boolean getEnableEnterChatAnimator() {
        return this.enableEnterChatAnimator;
    }

    public final HuolongguoTaskGroupPanelConfig getGroupPanelConfig() {
        return this.groupPanelConfig;
    }

    public final C1842400xw3 getGroupPanelGuideConfig() {
        return this.groupPanelGuideConfig;
    }

    public final String getName() {
        return this.name;
    }

    public final C1842400xw3 getSelectPanelGuideConfig() {
        return this.selectPanelGuideConfig;
    }

    public final C1842400xw3 getSelectPanelOnlyGroupGuideConfig() {
        return this.selectPanelOnlyGroupGuideConfig;
    }

    public final String getTaskType() {
        return this.taskType;
    }
}
