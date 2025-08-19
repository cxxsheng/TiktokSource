package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.C197356123j;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGLynxContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxContainerType[] $VALUES;
    public static final CGLynxContainerType CLOUD_CONTAINER;
    public static final C197356123j Companion;
    public static final CGLynxContainerType FULL_SCREEN_CONTAINER;
    public final int value;

    public static EnumEntries<CGLynxContainerType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxContainerType[] values() {
        return (CGLynxContainerType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.123j] */
    static {
        CGLynxContainerType cGLynxContainerType = new CGLynxContainerType("CLOUD_CONTAINER", 0, 0);
        CLOUD_CONTAINER = cGLynxContainerType;
        CGLynxContainerType cGLynxContainerType2 = new CGLynxContainerType("FULL_SCREEN_CONTAINER", 1, 1);
        FULL_SCREEN_CONTAINER = cGLynxContainerType2;
        CGLynxContainerType[] cGLynxContainerTypeArr = {cGLynxContainerType, cGLynxContainerType2};
        $VALUES = cGLynxContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxContainerTypeArr);
        Companion = new Object() { // from class: X.123j
        };
    }

    public static CGLynxContainerType valueOf(String str) {
        return (CGLynxContainerType) Enum.valueOf(CGLynxContainerType.class, str);
    }

    public CGLynxContainerType(String str, int i, int i2) {
        this.value = i2;
    }
}
