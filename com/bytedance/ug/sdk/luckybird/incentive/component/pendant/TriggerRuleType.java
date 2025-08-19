package com.bytedance.ug.sdk.luckybird.incentive.component.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TriggerRuleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerRuleType[] $VALUES;
    public static final TriggerRuleType COUNT_DOWN;
    public static final TriggerRuleType PLAY_FINISHED;
    public static final TriggerRuleType SLIDE_UP;
    public final String value;

    public static EnumEntries<TriggerRuleType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TriggerRuleType[] values() {
        return (TriggerRuleType[]) $VALUES.clone();
    }

    static {
        TriggerRuleType triggerRuleType = new TriggerRuleType("COUNT_DOWN", 0, "count_down");
        COUNT_DOWN = triggerRuleType;
        TriggerRuleType triggerRuleType2 = new TriggerRuleType("SLIDE_UP", 1, "slide_up");
        SLIDE_UP = triggerRuleType2;
        TriggerRuleType triggerRuleType3 = new TriggerRuleType("PLAY_FINISHED", 2, "play_finished");
        PLAY_FINISHED = triggerRuleType3;
        TriggerRuleType[] triggerRuleTypeArr = {triggerRuleType, triggerRuleType2, triggerRuleType3};
        $VALUES = triggerRuleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerRuleTypeArr);
    }

    public static TriggerRuleType valueOf(String str) {
        return (TriggerRuleType) Enum.valueOf(TriggerRuleType.class, str);
    }

    public TriggerRuleType(String str, int i, String str2) {
        this.value = str2;
    }
}
