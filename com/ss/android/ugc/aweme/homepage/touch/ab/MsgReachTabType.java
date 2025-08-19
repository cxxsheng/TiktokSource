package com.ss.android.ugc.aweme.homepage.touch.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MsgReachTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MsgReachTabType[] $VALUES;
    public static final MsgReachTabType BOTTOM_TAB;
    public static final MsgReachTabType TOP_TAB;
    public static final MsgReachTabType UNKNOWN;

    public static EnumEntries<MsgReachTabType> getEntries() {
        return $ENTRIES;
    }

    public static MsgReachTabType[] values() {
        return (MsgReachTabType[]) $VALUES.clone();
    }

    static {
        MsgReachTabType msgReachTabType = new MsgReachTabType("TOP_TAB", 0);
        TOP_TAB = msgReachTabType;
        MsgReachTabType msgReachTabType2 = new MsgReachTabType("BOTTOM_TAB", 1);
        BOTTOM_TAB = msgReachTabType2;
        MsgReachTabType msgReachTabType3 = new MsgReachTabType("UNKNOWN", 2);
        UNKNOWN = msgReachTabType3;
        MsgReachTabType[] msgReachTabTypeArr = {msgReachTabType, msgReachTabType2, msgReachTabType3};
        $VALUES = msgReachTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(msgReachTabTypeArr);
    }

    public static MsgReachTabType valueOf(String str) {
        return (MsgReachTabType) Enum.valueOf(MsgReachTabType.class, str);
    }

    public MsgReachTabType(String str, int i) {
    }
}
