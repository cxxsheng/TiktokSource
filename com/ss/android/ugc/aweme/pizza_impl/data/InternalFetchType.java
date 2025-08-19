package com.ss.android.ugc.aweme.pizza_impl.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InternalFetchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InternalFetchType[] $VALUES;
    public static final InternalFetchType GET_COMPONENT;
    public static final InternalFetchType GET_COMPONENTS;
    public static final InternalFetchType GET_STRATEGIES;

    public static EnumEntries<InternalFetchType> getEntries() {
        return $ENTRIES;
    }

    public static InternalFetchType[] values() {
        return (InternalFetchType[]) $VALUES.clone();
    }

    static {
        InternalFetchType internalFetchType = new InternalFetchType("GET_COMPONENTS", 0);
        GET_COMPONENTS = internalFetchType;
        InternalFetchType internalFetchType2 = new InternalFetchType("GET_COMPONENT", 1);
        GET_COMPONENT = internalFetchType2;
        InternalFetchType internalFetchType3 = new InternalFetchType("GET_STRATEGIES", 2);
        GET_STRATEGIES = internalFetchType3;
        InternalFetchType[] internalFetchTypeArr = {internalFetchType, internalFetchType2, internalFetchType3};
        $VALUES = internalFetchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(internalFetchTypeArr);
    }

    public static InternalFetchType valueOf(String str) {
        return (InternalFetchType) Enum.valueOf(InternalFetchType.class, str);
    }

    public InternalFetchType(String str, int i) {
    }
}
