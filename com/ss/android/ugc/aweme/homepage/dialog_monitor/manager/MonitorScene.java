package com.ss.android.ugc.aweme.homepage.dialog_monitor.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class MonitorScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorScene[] $VALUES;
    public static final MonitorScene BOTTOM_TAB_CHANGE;
    public static final MonitorScene MAIN_PAGE_CHANGE;
    public static final MonitorScene TOP_TAB_CHANGE;
    public final String value;

    public static EnumEntries<MonitorScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MonitorScene[] values() {
        return (MonitorScene[]) $VALUES.clone();
    }

    static {
        MonitorScene monitorScene = new MonitorScene("TOP_TAB_CHANGE", 0, "top_tab_change");
        TOP_TAB_CHANGE = monitorScene;
        MonitorScene monitorScene2 = new MonitorScene("BOTTOM_TAB_CHANGE", 1, "bottom_tab_change");
        BOTTOM_TAB_CHANGE = monitorScene2;
        MonitorScene monitorScene3 = new MonitorScene("MAIN_PAGE_CHANGE", 2, "main_page_change");
        MAIN_PAGE_CHANGE = monitorScene3;
        MonitorScene[] monitorSceneArr = {monitorScene, monitorScene2, monitorScene3};
        $VALUES = monitorSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorSceneArr);
    }

    public static MonitorScene valueOf(String str) {
        return (MonitorScene) Enum.valueOf(MonitorScene.class, str);
    }

    public MonitorScene(String str, int i, String str2) {
        this.value = str2;
    }
}
