package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NearbyUnderTakeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUnderTakeType[] $VALUES;
    public final int value;
    public static final NearbyUnderTakeType NULL = new NearbyUnderTakeType("NULL", 0, 0);
    public static final NearbyUnderTakeType BUBBLE = new NearbyUnderTakeType("BUBBLE", 1, 1);
    public static final NearbyUnderTakeType SCHEMA = new NearbyUnderTakeType("SCHEMA", 2, 2);

    public static final /* synthetic */ NearbyUnderTakeType[] $values() {
        return new NearbyUnderTakeType[]{NULL, BUBBLE, SCHEMA};
    }

    public static EnumEntries<NearbyUnderTakeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyUnderTakeType[] values() {
        return (NearbyUnderTakeType[]) $VALUES.clone();
    }

    static {
        NearbyUnderTakeType[] nearbyUnderTakeTypeArr$values = $values();
        $VALUES = nearbyUnderTakeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUnderTakeTypeArr$values);
    }

    public static NearbyUnderTakeType valueOf(String str) {
        return (NearbyUnderTakeType) Enum.valueOf(NearbyUnderTakeType.class, str);
    }

    public NearbyUnderTakeType(String str, int i, int i2) {
        this.value = i2;
    }
}
