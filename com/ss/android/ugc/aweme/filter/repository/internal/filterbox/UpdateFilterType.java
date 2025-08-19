package com.ss.android.ugc.aweme.filter.repository.internal.filterbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateFilterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateFilterType[] $VALUES;
    public static final UpdateFilterType INSERT;
    public static final UpdateFilterType REMOVE;
    public final int value;

    public static EnumEntries<UpdateFilterType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateFilterType[] values() {
        return (UpdateFilterType[]) $VALUES.clone();
    }

    static {
        UpdateFilterType updateFilterType = new UpdateFilterType("INSERT", 0, 1);
        INSERT = updateFilterType;
        UpdateFilterType updateFilterType2 = new UpdateFilterType("REMOVE", 1, 0);
        REMOVE = updateFilterType2;
        UpdateFilterType[] updateFilterTypeArr = {updateFilterType, updateFilterType2};
        $VALUES = updateFilterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateFilterTypeArr);
    }

    public static UpdateFilterType valueOf(String str) {
        return (UpdateFilterType) Enum.valueOf(UpdateFilterType.class, str);
    }

    public UpdateFilterType(String str, int i, int i2) {
        this.value = i2;
    }
}
