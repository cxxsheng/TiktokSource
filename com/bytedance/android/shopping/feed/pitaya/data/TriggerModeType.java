package com.bytedance.android.shopping.feed.pitaya.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class TriggerModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerModeType[] $VALUES;
    public static final TriggerModeType NEW_USER;
    public static final TriggerModeType OTHER_USER;
    public final int type;

    public static EnumEntries<TriggerModeType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TriggerModeType[] values() {
        return (TriggerModeType[]) $VALUES.clone();
    }

    static {
        TriggerModeType triggerModeType = new TriggerModeType("OTHER_USER", 0, 0);
        OTHER_USER = triggerModeType;
        TriggerModeType triggerModeType2 = new TriggerModeType("NEW_USER", 1, 1);
        NEW_USER = triggerModeType2;
        TriggerModeType[] triggerModeTypeArr = {triggerModeType, triggerModeType2};
        $VALUES = triggerModeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerModeTypeArr);
    }

    public static TriggerModeType valueOf(String str) {
        return (TriggerModeType) Enum.valueOf(TriggerModeType.class, str);
    }

    public TriggerModeType(String str, int i, int i2) {
        this.type = i2;
    }
}
