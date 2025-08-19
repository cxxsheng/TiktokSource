package com.ss.android.ugc.aweme.minilunaplayer.views.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class VisibilityControlScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisibilityControlScene[] $VALUES;
    public static final VisibilityControlScene RecComment;
    public static final VisibilityControlScene SeekBar;

    public static EnumEntries<VisibilityControlScene> getEntries() {
        return $ENTRIES;
    }

    public static VisibilityControlScene[] values() {
        return (VisibilityControlScene[]) $VALUES.clone();
    }

    static {
        VisibilityControlScene visibilityControlScene = new VisibilityControlScene("SeekBar", 0);
        SeekBar = visibilityControlScene;
        VisibilityControlScene visibilityControlScene2 = new VisibilityControlScene("RecComment", 1);
        RecComment = visibilityControlScene2;
        VisibilityControlScene[] visibilityControlSceneArr = {visibilityControlScene, visibilityControlScene2};
        $VALUES = visibilityControlSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visibilityControlSceneArr);
    }

    public static VisibilityControlScene valueOf(String str) {
        return (VisibilityControlScene) Enum.valueOf(VisibilityControlScene.class, str);
    }

    public VisibilityControlScene(String str, int i) {
    }
}
