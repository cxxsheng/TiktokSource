package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ListEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ListEntrance[] $VALUES;
    public static final ListEntrance MORE;
    public static final ListEntrance WEI_XIN;

    public static EnumEntries<ListEntrance> getEntries() {
        return $ENTRIES;
    }

    public static ListEntrance[] values() {
        return (ListEntrance[]) $VALUES.clone();
    }

    static {
        ListEntrance listEntrance = new ListEntrance("WEI_XIN", 0);
        WEI_XIN = listEntrance;
        ListEntrance listEntrance2 = new ListEntrance("MORE", 1);
        MORE = listEntrance2;
        ListEntrance[] listEntranceArr = {listEntrance, listEntrance2};
        $VALUES = listEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(listEntranceArr);
    }

    public static ListEntrance valueOf(String str) {
        return (ListEntrance) Enum.valueOf(ListEntrance.class, str);
    }

    public ListEntrance(String str, int i) {
    }
}
