package com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RefreshScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshScene[] $VALUES;
    public static final RefreshScene DIAMOND_VISIBLE;
    public static final RefreshScene NOW;

    public static EnumEntries<RefreshScene> getEntries() {
        return $ENTRIES;
    }

    public static RefreshScene[] values() {
        return (RefreshScene[]) $VALUES.clone();
    }

    static {
        RefreshScene refreshScene = new RefreshScene("NOW", 0);
        NOW = refreshScene;
        RefreshScene refreshScene2 = new RefreshScene("DIAMOND_VISIBLE", 1);
        DIAMOND_VISIBLE = refreshScene2;
        RefreshScene[] refreshSceneArr = {refreshScene, refreshScene2};
        $VALUES = refreshSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshSceneArr);
    }

    public static RefreshScene valueOf(String str) {
        return (RefreshScene) Enum.valueOf(RefreshScene.class, str);
    }

    public RefreshScene(String str, int i) {
    }
}
