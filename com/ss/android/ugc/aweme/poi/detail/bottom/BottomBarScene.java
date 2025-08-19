package com.ss.android.ugc.aweme.poi.detail.bottom;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BottomBarScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomBarScene[] $VALUES;
    public static final BottomBarScene NEARBY_RANK;
    public static final BottomBarScene NORMAL;

    public static EnumEntries<BottomBarScene> getEntries() {
        return $ENTRIES;
    }

    public static BottomBarScene[] values() {
        return (BottomBarScene[]) $VALUES.clone();
    }

    static {
        BottomBarScene bottomBarScene = new BottomBarScene("NORMAL", 0);
        NORMAL = bottomBarScene;
        BottomBarScene bottomBarScene2 = new BottomBarScene("NEARBY_RANK", 1);
        NEARBY_RANK = bottomBarScene2;
        BottomBarScene[] bottomBarSceneArr = {bottomBarScene, bottomBarScene2};
        $VALUES = bottomBarSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomBarSceneArr);
    }

    public static BottomBarScene valueOf(String str) {
        return (BottomBarScene) Enum.valueOf(BottomBarScene.class, str);
    }

    public BottomBarScene(String str, int i) {
    }
}
