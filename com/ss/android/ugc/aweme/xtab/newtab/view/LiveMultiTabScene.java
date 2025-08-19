package com.ss.android.ugc.aweme.xtab.newtab.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveMultiTabScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveMultiTabScene[] $VALUES;
    public static final LiveMultiTabScene REVISIT_MULTI_TAB;
    public static final LiveMultiTabScene TOP_BAR_MULTI_TAB;
    public final String desc;
    public final String moduleName;

    public static EnumEntries<LiveMultiTabScene> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public static LiveMultiTabScene[] values() {
        return (LiveMultiTabScene[]) $VALUES.clone();
    }

    static {
        LiveMultiTabScene liveMultiTabScene = new LiveMultiTabScene("REVISIT_MULTI_TAB", 0, "tab", "复访区多tab");
        REVISIT_MULTI_TAB = liveMultiTabScene;
        LiveMultiTabScene liveMultiTabScene2 = new LiveMultiTabScene("TOP_BAR_MULTI_TAB", 1, "tab_top", "置顶栏多tab");
        TOP_BAR_MULTI_TAB = liveMultiTabScene2;
        LiveMultiTabScene[] liveMultiTabSceneArr = {liveMultiTabScene, liveMultiTabScene2};
        $VALUES = liveMultiTabSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveMultiTabSceneArr);
    }

    public static LiveMultiTabScene valueOf(String str) {
        return (LiveMultiTabScene) Enum.valueOf(LiveMultiTabScene.class, str);
    }

    public LiveMultiTabScene(String str, int i, String str2, String str3) {
        this.moduleName = str2;
        this.desc = str3;
    }
}
