package com.ss.android.ugc.aweme.search.swipeback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class DragScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragScene[] $VALUES;
    public static final DragScene GENERAL;
    public static final DragScene IDLE;
    public static final DragScene INTERMEDIATE;
    public static final DragScene PHOTO_OVER_SCROLL_LEFT;
    public static final DragScene VERTICAL;

    public static EnumEntries<DragScene> getEntries() {
        return $ENTRIES;
    }

    public static DragScene[] values() {
        return (DragScene[]) $VALUES.clone();
    }

    static {
        DragScene dragScene = new DragScene("IDLE", 0);
        IDLE = dragScene;
        DragScene dragScene2 = new DragScene("GENERAL", 1);
        GENERAL = dragScene2;
        DragScene dragScene3 = new DragScene("VERTICAL", 2);
        VERTICAL = dragScene3;
        DragScene dragScene4 = new DragScene("INTERMEDIATE", 3);
        INTERMEDIATE = dragScene4;
        DragScene dragScene5 = new DragScene("PHOTO_OVER_SCROLL_LEFT", 4);
        PHOTO_OVER_SCROLL_LEFT = dragScene5;
        DragScene[] dragSceneArr = {dragScene, dragScene2, dragScene3, dragScene4, dragScene5};
        $VALUES = dragSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragSceneArr);
    }

    public static DragScene valueOf(String str) {
        return (DragScene) Enum.valueOf(DragScene.class, str);
    }

    public DragScene(String str, int i) {
    }
}
