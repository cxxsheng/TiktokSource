package com.bytedance.android.shopping.commentv3.data;

import X.C15RO;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class SortType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SortType[] $VALUES;
    public static final C15RO Companion;
    public static final SortType DEFAULT;
    public static final SortType LATEST;
    public final int type;

    public static EnumEntries<SortType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SortType[] values() {
        return (SortType[]) $VALUES.clone();
    }

    public final boolean isDefault() {
        if (this.type == DEFAULT.type) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.15RO] */
    static {
        SortType sortType = new SortType("DEFAULT", 0, 0);
        DEFAULT = sortType;
        SortType sortType2 = new SortType("LATEST", 1, 1);
        LATEST = sortType2;
        SortType[] sortTypeArr = {sortType, sortType2};
        $VALUES = sortTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sortTypeArr);
        Companion = new Object() { // from class: X.15RO
        };
    }

    public static SortType valueOf(String str) {
        return (SortType) Enum.valueOf(SortType.class, str);
    }

    public SortType(String str, int i, int i2) {
        this.type = i2;
    }
}
