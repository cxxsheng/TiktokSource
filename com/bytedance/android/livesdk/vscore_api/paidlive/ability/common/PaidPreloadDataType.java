package com.bytedance.android.livesdk.vscore_api.paidlive.ability.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PaidPreloadDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaidPreloadDataType[] $VALUES;
    public static final PaidPreloadDataType BUY_PANEL;
    public final String dataName = "buy_panel";

    public static EnumEntries<PaidPreloadDataType> getEntries() {
        return $ENTRIES;
    }

    public final String getDataName() {
        return this.dataName;
    }

    public static PaidPreloadDataType[] values() {
        return (PaidPreloadDataType[]) $VALUES.clone();
    }

    static {
        PaidPreloadDataType paidPreloadDataType = new PaidPreloadDataType();
        BUY_PANEL = paidPreloadDataType;
        PaidPreloadDataType[] paidPreloadDataTypeArr = {paidPreloadDataType};
        $VALUES = paidPreloadDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paidPreloadDataTypeArr);
    }

    public static PaidPreloadDataType valueOf(String str) {
        return (PaidPreloadDataType) Enum.valueOf(PaidPreloadDataType.class, str);
    }
}
