package com.ss.android.ugc.aweme.feed.recommend.userlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RecommendUserHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecommendUserHolderType[] $VALUES;
    public static final RecommendUserHolderType SELF;
    public static final RecommendUserHolderType USER;

    public static EnumEntries<RecommendUserHolderType> getEntries() {
        return $ENTRIES;
    }

    public static RecommendUserHolderType[] values() {
        return (RecommendUserHolderType[]) $VALUES.clone();
    }

    static {
        RecommendUserHolderType recommendUserHolderType = new RecommendUserHolderType("USER", 0);
        USER = recommendUserHolderType;
        RecommendUserHolderType recommendUserHolderType2 = new RecommendUserHolderType("SELF", 1);
        SELF = recommendUserHolderType2;
        RecommendUserHolderType[] recommendUserHolderTypeArr = {recommendUserHolderType, recommendUserHolderType2};
        $VALUES = recommendUserHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendUserHolderTypeArr);
    }

    public static RecommendUserHolderType valueOf(String str) {
        return (RecommendUserHolderType) Enum.valueOf(RecommendUserHolderType.class, str);
    }

    public RecommendUserHolderType(String str, int i) {
    }
}
