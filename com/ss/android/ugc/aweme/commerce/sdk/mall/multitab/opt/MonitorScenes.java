package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class MonitorScenes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorScenes[] $VALUES;
    public static final MonitorScenes FPS_SCENE_MALL_MULTI_TAB;
    public static final MonitorScenes FPS_SCENE_MULTI_TAB_HYBRID;
    public final String sceneName;

    public static EnumEntries<MonitorScenes> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static MonitorScenes[] values() {
        return (MonitorScenes[]) $VALUES.clone();
    }

    static {
        MonitorScenes monitorScenes = new MonitorScenes("FPS_SCENE_MALL_MULTI_TAB", 0, "ec_mall_bottom_multi_tab");
        FPS_SCENE_MALL_MULTI_TAB = monitorScenes;
        MonitorScenes monitorScenes2 = new MonitorScenes("FPS_SCENE_MULTI_TAB_HYBRID", 1, "ec_multi_tab_hybrid");
        FPS_SCENE_MULTI_TAB_HYBRID = monitorScenes2;
        MonitorScenes[] monitorScenesArr = {monitorScenes, monitorScenes2};
        $VALUES = monitorScenesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorScenesArr);
    }

    public static MonitorScenes valueOf(String str) {
        return (MonitorScenes) Enum.valueOf(MonitorScenes.class, str);
    }

    public MonitorScenes(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
