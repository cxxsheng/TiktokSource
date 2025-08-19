package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.configdata;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GetDataOpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GetDataOpType[] $VALUES;
    public static final GetDataOpType HOME;
    public final int value = 1;

    public static EnumEntries<GetDataOpType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GetDataOpType[] values() {
        return (GetDataOpType[]) $VALUES.clone();
    }

    static {
        GetDataOpType getDataOpType = new GetDataOpType();
        HOME = getDataOpType;
        GetDataOpType[] getDataOpTypeArr = {getDataOpType};
        $VALUES = getDataOpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(getDataOpTypeArr);
    }

    public static GetDataOpType valueOf(String str) {
        return (GetDataOpType) Enum.valueOf(GetDataOpType.class, str);
    }
}
