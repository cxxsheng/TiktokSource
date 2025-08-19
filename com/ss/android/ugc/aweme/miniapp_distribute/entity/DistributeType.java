package com.ss.android.ugc.aweme.miniapp_distribute.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class DistributeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DistributeType[] $VALUES;
    public static final DistributeType JSB_HYBRID;
    public static final DistributeType JSB_LYNX;
    public static final DistributeType NATIVE;
    public static final DistributeType NATIVE_LIVE;
    public static final DistributeType UNKNOWN;
    public final String typeName;
    public final int typeValue;

    public static EnumEntries<DistributeType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static DistributeType[] values() {
        return (DistributeType[]) $VALUES.clone();
    }

    static {
        DistributeType distributeType = new DistributeType("UNKNOWN", 0, "unknown", -1);
        UNKNOWN = distributeType;
        DistributeType distributeType2 = new DistributeType("NATIVE", 1, "native", 1);
        NATIVE = distributeType2;
        DistributeType distributeType3 = new DistributeType("JSB_HYBRID", 2, "jsb_hybrid", 2);
        JSB_HYBRID = distributeType3;
        DistributeType distributeType4 = new DistributeType("JSB_LYNX", 3, "jsb_lynx", 3);
        JSB_LYNX = distributeType4;
        DistributeType distributeType5 = new DistributeType("NATIVE_LIVE", 4, "native_live", 1);
        NATIVE_LIVE = distributeType5;
        DistributeType[] distributeTypeArr = {distributeType, distributeType2, distributeType3, distributeType4, distributeType5};
        $VALUES = distributeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(distributeTypeArr);
    }

    public static DistributeType valueOf(String str) {
        return (DistributeType) Enum.valueOf(DistributeType.class, str);
    }

    public DistributeType(String str, int i, String str2, int i2) {
        this.typeName = str2;
        this.typeValue = i2;
    }
}
