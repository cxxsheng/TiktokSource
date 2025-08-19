package com.ss.android.ugc.aweme.feed.preload.refactor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FamiliarFeedStashType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FamiliarFeedStashType[] $VALUES;
    public static final FamiliarFeedStashType CACHE;
    public static final FamiliarFeedStashType CACHE_UNREAD;
    public static final FamiliarFeedStashType NONE;
    public static final FamiliarFeedStashType PRELOAD;
    public final int value;

    public static EnumEntries<FamiliarFeedStashType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FamiliarFeedStashType[] values() {
        return (FamiliarFeedStashType[]) $VALUES.clone();
    }

    static {
        FamiliarFeedStashType familiarFeedStashType = new FamiliarFeedStashType("PRELOAD", 0, 2);
        PRELOAD = familiarFeedStashType;
        FamiliarFeedStashType familiarFeedStashType2 = new FamiliarFeedStashType("CACHE_UNREAD", 1, 3);
        CACHE_UNREAD = familiarFeedStashType2;
        FamiliarFeedStashType familiarFeedStashType3 = new FamiliarFeedStashType("CACHE", 2, 1);
        CACHE = familiarFeedStashType3;
        FamiliarFeedStashType familiarFeedStashType4 = new FamiliarFeedStashType("NONE", 3, 0);
        NONE = familiarFeedStashType4;
        FamiliarFeedStashType[] familiarFeedStashTypeArr = {familiarFeedStashType, familiarFeedStashType2, familiarFeedStashType3, familiarFeedStashType4};
        $VALUES = familiarFeedStashTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(familiarFeedStashTypeArr);
    }

    public static FamiliarFeedStashType valueOf(String str) {
        return (FamiliarFeedStashType) Enum.valueOf(FamiliarFeedStashType.class, str);
    }

    public FamiliarFeedStashType(String str, int i, int i2) {
        this.value = i2;
    }
}
