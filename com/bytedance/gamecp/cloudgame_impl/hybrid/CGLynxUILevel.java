package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGLynxUILevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxUILevel[] $VALUES;
    public static final CGLynxUILevel DIALOG;
    public static final CGLynxUILevel FULLSCREEN;
    public static final CGLynxUILevel VIEW;
    public final int value;

    public static EnumEntries<CGLynxUILevel> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxUILevel[] values() {
        return (CGLynxUILevel[]) $VALUES.clone();
    }

    static {
        CGLynxUILevel cGLynxUILevel = new CGLynxUILevel("VIEW", 0, 0);
        VIEW = cGLynxUILevel;
        CGLynxUILevel cGLynxUILevel2 = new CGLynxUILevel("DIALOG", 1, 1);
        DIALOG = cGLynxUILevel2;
        CGLynxUILevel cGLynxUILevel3 = new CGLynxUILevel("FULLSCREEN", 2, 2);
        FULLSCREEN = cGLynxUILevel3;
        CGLynxUILevel[] cGLynxUILevelArr = {cGLynxUILevel, cGLynxUILevel2, cGLynxUILevel3};
        $VALUES = cGLynxUILevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxUILevelArr);
    }

    public static CGLynxUILevel valueOf(String str) {
        return (CGLynxUILevel) Enum.valueOf(CGLynxUILevel.class, str);
    }

    public CGLynxUILevel(String str, int i, int i2) {
        this.value = i2;
    }
}
