package com.bytedance.im.core.client.mi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StrangerQueryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrangerQueryType[] $VALUES;
    public static final StrangerQueryType ALL = new StrangerQueryType("ALL", 0);
    public static final StrangerQueryType STRANGER = new StrangerQueryType("STRANGER", 1);
    public static final StrangerQueryType GARBAGE = new StrangerQueryType("GARBAGE", 2);

    public static final /* synthetic */ StrangerQueryType[] $values() {
        return new StrangerQueryType[]{ALL, STRANGER, GARBAGE};
    }

    public static EnumEntries<StrangerQueryType> getEntries() {
        return $ENTRIES;
    }

    public static StrangerQueryType[] values() {
        return (StrangerQueryType[]) $VALUES.clone();
    }

    static {
        StrangerQueryType[] strangerQueryTypeArr$values = $values();
        $VALUES = strangerQueryTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(strangerQueryTypeArr$values);
    }

    public static StrangerQueryType valueOf(String str) {
        return (StrangerQueryType) Enum.valueOf(StrangerQueryType.class, str);
    }

    public StrangerQueryType(String str, int i) {
    }
}
