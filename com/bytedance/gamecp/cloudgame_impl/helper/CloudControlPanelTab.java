package com.bytedance.gamecp.cloudgame_impl.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CloudControlPanelTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudControlPanelTab[] $VALUES;
    public static final CloudControlPanelTab HELP_TAB;
    public static final CloudControlPanelTab SETTING_TAB;
    public static final CloudControlPanelTab WELFARE_TAB;
    public final String tabName;

    public static EnumEntries<CloudControlPanelTab> getEntries() {
        return $ENTRIES;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public static CloudControlPanelTab[] values() {
        return (CloudControlPanelTab[]) $VALUES.clone();
    }

    static {
        CloudControlPanelTab cloudControlPanelTab = new CloudControlPanelTab("SETTING_TAB", 0, "setting_tab");
        SETTING_TAB = cloudControlPanelTab;
        CloudControlPanelTab cloudControlPanelTab2 = new CloudControlPanelTab("HELP_TAB", 1, "help_tab");
        HELP_TAB = cloudControlPanelTab2;
        CloudControlPanelTab cloudControlPanelTab3 = new CloudControlPanelTab("WELFARE_TAB", 2, "welfare_tab");
        WELFARE_TAB = cloudControlPanelTab3;
        CloudControlPanelTab[] cloudControlPanelTabArr = {cloudControlPanelTab, cloudControlPanelTab2, cloudControlPanelTab3};
        $VALUES = cloudControlPanelTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudControlPanelTabArr);
    }

    public static CloudControlPanelTab valueOf(String str) {
        return (CloudControlPanelTab) Enum.valueOf(CloudControlPanelTab.class, str);
    }

    public CloudControlPanelTab(String str, int i, String str2) {
        this.tabName = str2;
    }
}
