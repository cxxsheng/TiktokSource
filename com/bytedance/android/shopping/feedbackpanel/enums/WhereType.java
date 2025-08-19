package com.bytedance.android.shopping.feedbackpanel.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class WhereType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WhereType[] $VALUES;
    public static final WhereType GROUP_BOTTOM;
    public static final WhereType GROUP_MID;
    public static final WhereType GROUP_ONLY_ONE;
    public static final WhereType GROUP_TOP;

    public static EnumEntries<WhereType> getEntries() {
        return $ENTRIES;
    }

    public static WhereType[] values() {
        return (WhereType[]) $VALUES.clone();
    }

    static {
        WhereType whereType = new WhereType("GROUP_TOP", 0);
        GROUP_TOP = whereType;
        WhereType whereType2 = new WhereType("GROUP_MID", 1);
        GROUP_MID = whereType2;
        WhereType whereType3 = new WhereType("GROUP_BOTTOM", 2);
        GROUP_BOTTOM = whereType3;
        WhereType whereType4 = new WhereType("GROUP_ONLY_ONE", 3);
        GROUP_ONLY_ONE = whereType4;
        WhereType[] whereTypeArr = {whereType, whereType2, whereType3, whereType4};
        $VALUES = whereTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(whereTypeArr);
    }

    public static WhereType valueOf(String str) {
        return (WhereType) Enum.valueOf(WhereType.class, str);
    }

    public WhereType(String str, int i) {
    }
}
