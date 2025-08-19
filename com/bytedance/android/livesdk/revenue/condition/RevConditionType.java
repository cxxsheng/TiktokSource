package com.bytedance.android.livesdk.revenue.condition;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RevConditionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevConditionType[] $VALUES;
    public static final RevConditionType SHOW_GIFT_EFFECT;

    public static EnumEntries<RevConditionType> getEntries() {
        return $ENTRIES;
    }

    public static RevConditionType[] values() {
        return (RevConditionType[]) $VALUES.clone();
    }

    static {
        RevConditionType revConditionType = new RevConditionType();
        SHOW_GIFT_EFFECT = revConditionType;
        RevConditionType[] revConditionTypeArr = {revConditionType};
        $VALUES = revConditionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revConditionTypeArr);
    }

    public static RevConditionType valueOf(String str) {
        return (RevConditionType) Enum.valueOf(RevConditionType.class, str);
    }
}
