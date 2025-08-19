package com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class UnderTakeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnderTakeType[] $VALUES;
    public static final UnderTakeType HALF_SCREE;
    public final String type = "half_screen";

    public static EnumEntries<UnderTakeType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static UnderTakeType[] values() {
        return (UnderTakeType[]) $VALUES.clone();
    }

    static {
        UnderTakeType underTakeType = new UnderTakeType();
        HALF_SCREE = underTakeType;
        UnderTakeType[] underTakeTypeArr = {underTakeType};
        $VALUES = underTakeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(underTakeTypeArr);
    }

    public static UnderTakeType valueOf(String str) {
        return (UnderTakeType) Enum.valueOf(UnderTakeType.class, str);
    }
}
