package com.ss.android.ugc.aweme.feed.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RefreshFragmentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshFragmentType[] $VALUES;
    public static final RefreshFragmentType FOLLOW;
    public static final RefreshFragmentType OTHER;
    public static final RefreshFragmentType RECOMMEND;

    public static EnumEntries<RefreshFragmentType> getEntries() {
        return $ENTRIES;
    }

    public static RefreshFragmentType[] values() {
        return (RefreshFragmentType[]) $VALUES.clone();
    }

    static {
        RefreshFragmentType refreshFragmentType = new RefreshFragmentType("OTHER", 0);
        OTHER = refreshFragmentType;
        RefreshFragmentType refreshFragmentType2 = new RefreshFragmentType("FOLLOW", 1);
        FOLLOW = refreshFragmentType2;
        RefreshFragmentType refreshFragmentType3 = new RefreshFragmentType("RECOMMEND", 2);
        RECOMMEND = refreshFragmentType3;
        RefreshFragmentType[] refreshFragmentTypeArr = {refreshFragmentType, refreshFragmentType2, refreshFragmentType3};
        $VALUES = refreshFragmentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshFragmentTypeArr);
    }

    public static RefreshFragmentType valueOf(String str) {
        return (RefreshFragmentType) Enum.valueOf(RefreshFragmentType.class, str);
    }

    public RefreshFragmentType(String str, int i) {
    }
}
