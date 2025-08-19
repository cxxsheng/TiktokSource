package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EffectiveConditionAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectiveConditionAction[] $VALUES;
    public static final EffectiveConditionAction CLICK_CARD;
    public static final EffectiveConditionAction EXIT_C2_IN_SPECIFIC_MODE;

    public static EnumEntries<EffectiveConditionAction> getEntries() {
        return $ENTRIES;
    }

    public static EffectiveConditionAction[] values() {
        return (EffectiveConditionAction[]) $VALUES.clone();
    }

    static {
        EffectiveConditionAction effectiveConditionAction = new EffectiveConditionAction("CLICK_CARD", 0);
        CLICK_CARD = effectiveConditionAction;
        EffectiveConditionAction effectiveConditionAction2 = new EffectiveConditionAction("EXIT_C2_IN_SPECIFIC_MODE", 1);
        EXIT_C2_IN_SPECIFIC_MODE = effectiveConditionAction2;
        EffectiveConditionAction[] effectiveConditionActionArr = {effectiveConditionAction, effectiveConditionAction2};
        $VALUES = effectiveConditionActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectiveConditionActionArr);
    }

    public static EffectiveConditionAction valueOf(String str) {
        return (EffectiveConditionAction) Enum.valueOf(EffectiveConditionAction.class, str);
    }

    public EffectiveConditionAction(String str, int i) {
    }
}
