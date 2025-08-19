package com.bytedance.android.shopping.anchorv4.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class FindSameSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FindSameSource[] $VALUES;
    public static final FindSameSource DEFAULT;
    public static final FindSameSource DIALOG;
    public static final FindSameSource HEAD_INDICATOR;
    public static final FindSameSource HEAD_VH;

    public static EnumEntries<FindSameSource> getEntries() {
        return $ENTRIES;
    }

    public static FindSameSource[] values() {
        return (FindSameSource[]) $VALUES.clone();
    }

    static {
        FindSameSource findSameSource = new FindSameSource("DEFAULT", 0);
        DEFAULT = findSameSource;
        FindSameSource findSameSource2 = new FindSameSource("HEAD_INDICATOR", 1);
        HEAD_INDICATOR = findSameSource2;
        FindSameSource findSameSource3 = new FindSameSource("HEAD_VH", 2);
        HEAD_VH = findSameSource3;
        FindSameSource findSameSource4 = new FindSameSource("DIALOG", 3);
        DIALOG = findSameSource4;
        FindSameSource[] findSameSourceArr = {findSameSource, findSameSource2, findSameSource3, findSameSource4};
        $VALUES = findSameSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(findSameSourceArr);
    }

    public static FindSameSource valueOf(String str) {
        return (FindSameSource) Enum.valueOf(FindSameSource.class, str);
    }

    public FindSameSource(String str, int i) {
    }
}
