package com.ss.android.ugc.aweme.school.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PullType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PullType[] $VALUES;
    public static final PullType LOAD_MORE;
    public static final PullType REFRESH;
    public final int type;

    public static EnumEntries<PullType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PullType[] values() {
        return (PullType[]) $VALUES.clone();
    }

    static {
        PullType pullType = new PullType("REFRESH", 0, 1);
        REFRESH = pullType;
        PullType pullType2 = new PullType("LOAD_MORE", 1, 2);
        LOAD_MORE = pullType2;
        PullType[] pullTypeArr = {pullType, pullType2};
        $VALUES = pullTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pullTypeArr);
    }

    public static PullType valueOf(String str) {
        return (PullType) Enum.valueOf(PullType.class, str);
    }

    public PullType(String str, int i, int i2) {
        this.type = i2;
    }
}
