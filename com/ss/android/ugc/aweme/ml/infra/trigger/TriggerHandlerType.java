package com.ss.android.ugc.aweme.ml.infra.trigger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TriggerHandlerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerHandlerType[] $VALUES;
    public static final TriggerHandlerType REAL;
    public static final TriggerHandlerType RUN;

    public static EnumEntries<TriggerHandlerType> getEntries() {
        return $ENTRIES;
    }

    public static TriggerHandlerType[] values() {
        return (TriggerHandlerType[]) $VALUES.clone();
    }

    static {
        TriggerHandlerType triggerHandlerType = new TriggerHandlerType("RUN", 0);
        RUN = triggerHandlerType;
        TriggerHandlerType triggerHandlerType2 = new TriggerHandlerType("REAL", 1);
        REAL = triggerHandlerType2;
        TriggerHandlerType[] triggerHandlerTypeArr = {triggerHandlerType, triggerHandlerType2};
        $VALUES = triggerHandlerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerHandlerTypeArr);
    }

    public static TriggerHandlerType valueOf(String str) {
        return (TriggerHandlerType) Enum.valueOf(TriggerHandlerType.class, str);
    }

    public TriggerHandlerType(String str, int i) {
    }
}
