package com.bytedance.caijing.sdk.infra.base.api.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SilentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SilentType[] $VALUES;
    public static final SilentType TYPE0 = new SilentType("TYPE0", 0, 0);
    public static final SilentType TYPE1 = new SilentType("TYPE1", 1, 1);
    public static final SilentType TYPE2 = new SilentType("TYPE2", 2, 2);
    public final int type;

    public static final /* synthetic */ SilentType[] $values() {
        return new SilentType[]{TYPE0, TYPE1, TYPE2};
    }

    public static EnumEntries<SilentType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SilentType[] values() {
        return (SilentType[]) $VALUES.clone();
    }

    static {
        SilentType[] silentTypeArr$values = $values();
        $VALUES = silentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(silentTypeArr$values);
    }

    public static SilentType valueOf(String str) {
        return (SilentType) Enum.valueOf(SilentType.class, str);
    }

    public SilentType(String str, int i, int i2) {
        this.type = i2;
    }
}
