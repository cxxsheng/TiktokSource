package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.C197357123k;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGLynxFallBackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxFallBackType[] $VALUES;
    public static final CGLynxFallBackType CLOSE_PAGE;
    public static final C197357123k Companion;
    public static final CGLynxFallBackType NONE;
    public static final CGLynxFallBackType SHOW_RETRY_PAGE;
    public final int value;

    public static EnumEntries<CGLynxFallBackType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxFallBackType[] values() {
        return (CGLynxFallBackType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.123k] */
    static {
        CGLynxFallBackType cGLynxFallBackType = new CGLynxFallBackType("NONE", 0, -1);
        NONE = cGLynxFallBackType;
        CGLynxFallBackType cGLynxFallBackType2 = new CGLynxFallBackType("SHOW_RETRY_PAGE", 1, 0);
        SHOW_RETRY_PAGE = cGLynxFallBackType2;
        CGLynxFallBackType cGLynxFallBackType3 = new CGLynxFallBackType("CLOSE_PAGE", 2, 1);
        CLOSE_PAGE = cGLynxFallBackType3;
        CGLynxFallBackType[] cGLynxFallBackTypeArr = {cGLynxFallBackType, cGLynxFallBackType2, cGLynxFallBackType3};
        $VALUES = cGLynxFallBackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxFallBackTypeArr);
        Companion = new Object() { // from class: X.123k
        };
    }

    public static CGLynxFallBackType valueOf(String str) {
        return (CGLynxFallBackType) Enum.valueOf(CGLynxFallBackType.class, str);
    }

    public CGLynxFallBackType(String str, int i, int i2) {
        this.value = i2;
    }
}
