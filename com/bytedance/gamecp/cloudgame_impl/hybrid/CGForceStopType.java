package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.C127U;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGForceStopType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGForceStopType[] $VALUES;
    public static final CGForceStopType ACCOUNT_OFFLINE;
    public static final C127U Companion;
    public static final CGForceStopType DISCONNECT;
    public static final CGForceStopType GAME_CRASH;
    public static final CGForceStopType SERVER_EXCEPTION;
    public static final CGForceStopType UNKNOWN;
    public final int value;

    public static EnumEntries<CGForceStopType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGForceStopType[] values() {
        return (CGForceStopType[]) $VALUES.clone();
    }

    static {
        CGForceStopType cGForceStopType = new CGForceStopType("UNKNOWN", 0, -1);
        UNKNOWN = cGForceStopType;
        CGForceStopType cGForceStopType2 = new CGForceStopType("DISCONNECT", 1, 0);
        DISCONNECT = cGForceStopType2;
        CGForceStopType cGForceStopType3 = new CGForceStopType("ACCOUNT_OFFLINE", 2, 1);
        ACCOUNT_OFFLINE = cGForceStopType3;
        CGForceStopType cGForceStopType4 = new CGForceStopType("GAME_CRASH", 3, 2);
        GAME_CRASH = cGForceStopType4;
        CGForceStopType cGForceStopType5 = new CGForceStopType("SERVER_EXCEPTION", 4, 3);
        SERVER_EXCEPTION = cGForceStopType5;
        CGForceStopType[] cGForceStopTypeArr = {cGForceStopType, cGForceStopType2, cGForceStopType3, cGForceStopType4, cGForceStopType5};
        $VALUES = cGForceStopTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGForceStopTypeArr);
        Companion = new C127U();
    }

    public static CGForceStopType valueOf(String str) {
        return (CGForceStopType) Enum.valueOf(CGForceStopType.class, str);
    }

    public CGForceStopType(String str, int i, int i2) {
        this.value = i2;
    }
}
