package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SortKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SortKey[] $VALUES;
    public static final SortKey AssetCreateTime;
    public static final SortKey AssetScore;
    public static final SortKey AssetUpdateTime;
    public static final SortKey ID;
    public final int swigValue;

    public static EnumEntries<SortKey> getEntries() {
        return $ENTRIES;
    }

    public final int getSwigValue() {
        return this.swigValue;
    }

    public static SortKey[] values() {
        return (SortKey[]) $VALUES.clone();
    }

    static {
        SortKey sortKey = new SortKey("AssetCreateTime", 0, 0);
        AssetCreateTime = sortKey;
        SortKey sortKey2 = new SortKey("AssetUpdateTime", 1, 1);
        AssetUpdateTime = sortKey2;
        SortKey sortKey3 = new SortKey("AssetScore", 2, 2);
        AssetScore = sortKey3;
        SortKey sortKey4 = new SortKey("ID", 3, 3);
        ID = sortKey4;
        SortKey[] sortKeyArr = {sortKey, sortKey2, sortKey3, sortKey4};
        $VALUES = sortKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sortKeyArr);
    }

    public static SortKey valueOf(String str) {
        return (SortKey) Enum.valueOf(SortKey.class, str);
    }

    public SortKey(String str, int i, int i2) {
        this.swigValue = i2;
    }
}
