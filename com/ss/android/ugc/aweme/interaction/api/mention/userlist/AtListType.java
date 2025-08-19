package com.ss.android.ugc.aweme.interaction.api.mention.userlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AtListType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtListType[] $VALUES;
    public static final AtListType DEFAULT;
    public static final AtListType NONE;
    public static final AtListType SEARCH;

    public static EnumEntries<AtListType> getEntries() {
        return $ENTRIES;
    }

    public static AtListType[] values() {
        return (AtListType[]) $VALUES.clone();
    }

    static {
        AtListType atListType = new AtListType("NONE", 0);
        NONE = atListType;
        AtListType atListType2 = new AtListType("DEFAULT", 1);
        DEFAULT = atListType2;
        AtListType atListType3 = new AtListType("SEARCH", 2);
        SEARCH = atListType3;
        AtListType[] atListTypeArr = {atListType, atListType2, atListType3};
        $VALUES = atListTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atListTypeArr);
    }

    public static AtListType valueOf(String str) {
        return (AtListType) Enum.valueOf(AtListType.class, str);
    }

    public AtListType(String str, int i) {
    }
}
