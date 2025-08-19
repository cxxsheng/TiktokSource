package com.ss.android.ugc.aweme.socialrelation.relation.friend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SRFriendListSortBy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SRFriendListSortBy[] $VALUES;
    public static final SRFriendListSortBy AFFINITY;
    public static final SRFriendListSortBy DEFAULT;

    public static EnumEntries<SRFriendListSortBy> getEntries() {
        return $ENTRIES;
    }

    public static SRFriendListSortBy[] values() {
        return (SRFriendListSortBy[]) $VALUES.clone();
    }

    static {
        SRFriendListSortBy sRFriendListSortBy = new SRFriendListSortBy("DEFAULT", 0);
        DEFAULT = sRFriendListSortBy;
        SRFriendListSortBy sRFriendListSortBy2 = new SRFriendListSortBy("AFFINITY", 1);
        AFFINITY = sRFriendListSortBy2;
        SRFriendListSortBy[] sRFriendListSortByArr = {sRFriendListSortBy, sRFriendListSortBy2};
        $VALUES = sRFriendListSortByArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sRFriendListSortByArr);
    }

    public static SRFriendListSortBy valueOf(String str) {
        return (SRFriendListSortBy) Enum.valueOf(SRFriendListSortBy.class, str);
    }

    public SRFriendListSortBy(String str, int i) {
    }
}
