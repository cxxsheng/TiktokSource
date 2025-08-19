package com.bytedance.ies.ugc.aweme.hunter.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HunterVisibilityChangeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HunterVisibilityChangeScene[] $VALUES;
    public static final HunterVisibilityChangeScene PAGE_APPEAR;
    public static final HunterVisibilityChangeScene TAB_CLICK;
    public static final HunterVisibilityChangeScene TAB_SLIDE;
    public final String source;

    public static EnumEntries<HunterVisibilityChangeScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static HunterVisibilityChangeScene[] values() {
        return (HunterVisibilityChangeScene[]) $VALUES.clone();
    }

    static {
        HunterVisibilityChangeScene hunterVisibilityChangeScene = new HunterVisibilityChangeScene("PAGE_APPEAR", 0, "pageAppear");
        PAGE_APPEAR = hunterVisibilityChangeScene;
        HunterVisibilityChangeScene hunterVisibilityChangeScene2 = new HunterVisibilityChangeScene("TAB_CLICK", 1, "tabClick");
        TAB_CLICK = hunterVisibilityChangeScene2;
        HunterVisibilityChangeScene hunterVisibilityChangeScene3 = new HunterVisibilityChangeScene("TAB_SLIDE", 2, "tabSlide");
        TAB_SLIDE = hunterVisibilityChangeScene3;
        HunterVisibilityChangeScene[] hunterVisibilityChangeSceneArr = {hunterVisibilityChangeScene, hunterVisibilityChangeScene2, hunterVisibilityChangeScene3};
        $VALUES = hunterVisibilityChangeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hunterVisibilityChangeSceneArr);
    }

    public static HunterVisibilityChangeScene valueOf(String str) {
        return (HunterVisibilityChangeScene) Enum.valueOf(HunterVisibilityChangeScene.class, str);
    }

    public HunterVisibilityChangeScene(String str, int i, String str2) {
        this.source = str2;
    }
}
