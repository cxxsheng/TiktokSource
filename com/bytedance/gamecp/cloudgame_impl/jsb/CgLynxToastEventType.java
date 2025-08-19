package com.bytedance.gamecp.cloudgame_impl.jsb;

import X.C12A8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CgLynxToastEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CgLynxToastEventType[] $VALUES;
    public static final C12A8 Companion;
    public static final CgLynxToastEventType HIDE;
    public static final CgLynxToastEventType SHOW;
    public final int value;

    public static EnumEntries<CgLynxToastEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CgLynxToastEventType[] values() {
        return (CgLynxToastEventType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.12A8] */
    static {
        CgLynxToastEventType cgLynxToastEventType = new CgLynxToastEventType("SHOW", 0, 0);
        SHOW = cgLynxToastEventType;
        CgLynxToastEventType cgLynxToastEventType2 = new CgLynxToastEventType("HIDE", 1, 1);
        HIDE = cgLynxToastEventType2;
        CgLynxToastEventType[] cgLynxToastEventTypeArr = {cgLynxToastEventType, cgLynxToastEventType2};
        $VALUES = cgLynxToastEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cgLynxToastEventTypeArr);
        Companion = new Object() { // from class: X.12A8
        };
    }

    public static CgLynxToastEventType valueOf(String str) {
        return (CgLynxToastEventType) Enum.valueOf(CgLynxToastEventType.class, str);
    }

    public CgLynxToastEventType(String str, int i, int i2) {
        this.value = i2;
    }
}
