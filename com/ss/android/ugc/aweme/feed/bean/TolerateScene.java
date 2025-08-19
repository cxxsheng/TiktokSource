package com.ss.android.ugc.aweme.feed.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TolerateScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TolerateScene[] $VALUES;
    public static final TolerateScene DEFAULT;
    public static final TolerateScene USE_CACHE;
    public final int value;

    public static EnumEntries<TolerateScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TolerateScene[] values() {
        return (TolerateScene[]) $VALUES.clone();
    }

    static {
        TolerateScene tolerateScene = new TolerateScene("DEFAULT", 0, 0);
        DEFAULT = tolerateScene;
        TolerateScene tolerateScene2 = new TolerateScene("USE_CACHE", 1, 1);
        USE_CACHE = tolerateScene2;
        TolerateScene[] tolerateSceneArr = {tolerateScene, tolerateScene2};
        $VALUES = tolerateSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tolerateSceneArr);
    }

    public static TolerateScene valueOf(String str) {
        return (TolerateScene) Enum.valueOf(TolerateScene.class, str);
    }

    public TolerateScene(String str, int i, int i2) {
        this.value = i2;
    }
}
