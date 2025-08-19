package com.ss.android.ugc.aweme.lego.condition;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ConditionGroup {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConditionGroup[] $VALUES;
    public static final ConditionGroup LANDING_PAGE_CONDITIONS = new ConditionGroup("LANDING_PAGE_CONDITIONS", 0);
    public static final ConditionGroup ANR_CONDITIONS = new ConditionGroup("ANR_CONDITIONS", 1);
    public static final ConditionGroup TEEN_MODE_CONDITIONS = new ConditionGroup("TEEN_MODE_CONDITIONS", 2);
    public static final ConditionGroup BLOCK_CONDITIONS = new ConditionGroup("BLOCK_CONDITIONS", 3);

    public static final /* synthetic */ ConditionGroup[] $values() {
        return new ConditionGroup[]{LANDING_PAGE_CONDITIONS, ANR_CONDITIONS, TEEN_MODE_CONDITIONS, BLOCK_CONDITIONS};
    }

    public static EnumEntries<ConditionGroup> getEntries() {
        return $ENTRIES;
    }

    public static ConditionGroup[] values() {
        return (ConditionGroup[]) $VALUES.clone();
    }

    static {
        ConditionGroup[] conditionGroupArr$values = $values();
        $VALUES = conditionGroupArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(conditionGroupArr$values);
    }

    public static ConditionGroup valueOf(String str) {
        return (ConditionGroup) Enum.valueOf(ConditionGroup.class, str);
    }

    public ConditionGroup(String str, int i) {
    }
}
