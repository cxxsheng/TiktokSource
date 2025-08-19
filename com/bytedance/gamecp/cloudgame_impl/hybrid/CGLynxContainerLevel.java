package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.C197354123h;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGLynxContainerLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxContainerLevel[] $VALUES;
    public static final CGLynxContainerLevel CLOUD_CONTAINER_TOP_LAYER;
    public static final C197354123h Companion;
    public static final CGLynxContainerLevel GAME_PLAY_LAYER;
    public static final CGLynxContainerLevel INIT_CONTAINER_TOP_LAYER;
    public static final CGLynxContainerLevel OVERLAY_VIEW_LAYER;
    public static final CGLynxContainerLevel UNKNOWN;
    public final int value;

    public static EnumEntries<CGLynxContainerLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxContainerLevel[] values() {
        return (CGLynxContainerLevel[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.123h] */
    static {
        CGLynxContainerLevel cGLynxContainerLevel = new CGLynxContainerLevel("UNKNOWN", 0, -1);
        UNKNOWN = cGLynxContainerLevel;
        CGLynxContainerLevel cGLynxContainerLevel2 = new CGLynxContainerLevel("INIT_CONTAINER_TOP_LAYER", 1, 0);
        INIT_CONTAINER_TOP_LAYER = cGLynxContainerLevel2;
        CGLynxContainerLevel cGLynxContainerLevel3 = new CGLynxContainerLevel("GAME_PLAY_LAYER", 2, 1);
        GAME_PLAY_LAYER = cGLynxContainerLevel3;
        CGLynxContainerLevel cGLynxContainerLevel4 = new CGLynxContainerLevel("OVERLAY_VIEW_LAYER", 3, 2);
        OVERLAY_VIEW_LAYER = cGLynxContainerLevel4;
        CGLynxContainerLevel cGLynxContainerLevel5 = new CGLynxContainerLevel("CLOUD_CONTAINER_TOP_LAYER", 4, 3);
        CLOUD_CONTAINER_TOP_LAYER = cGLynxContainerLevel5;
        CGLynxContainerLevel[] cGLynxContainerLevelArr = {cGLynxContainerLevel, cGLynxContainerLevel2, cGLynxContainerLevel3, cGLynxContainerLevel4, cGLynxContainerLevel5};
        $VALUES = cGLynxContainerLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxContainerLevelArr);
        Companion = new Object() { // from class: X.123h
        };
    }

    public static CGLynxContainerLevel valueOf(String str) {
        return (CGLynxContainerLevel) Enum.valueOf(CGLynxContainerLevel.class, str);
    }

    public CGLynxContainerLevel(String str, int i, int i2) {
        this.value = i2;
    }
}
