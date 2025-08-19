package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCEffectContext {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCEffectContext[] $VALUES;
    public static final AIGCEffectContext EDIT;
    public static final AIGCEffectContext EDIT_FROM_RECORD;
    public static final AIGCEffectContext RECORD;
    public final String value;

    public static EnumEntries<AIGCEffectContext> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIGCEffectContext[] values() {
        return (AIGCEffectContext[]) $VALUES.clone();
    }

    static {
        AIGCEffectContext aIGCEffectContext = new AIGCEffectContext("RECORD", 0, "record");
        RECORD = aIGCEffectContext;
        AIGCEffectContext aIGCEffectContext2 = new AIGCEffectContext("EDIT_FROM_RECORD", 1, "edit_from_record");
        EDIT_FROM_RECORD = aIGCEffectContext2;
        AIGCEffectContext aIGCEffectContext3 = new AIGCEffectContext("EDIT", 2, "direct_edit");
        EDIT = aIGCEffectContext3;
        AIGCEffectContext[] aIGCEffectContextArr = {aIGCEffectContext, aIGCEffectContext2, aIGCEffectContext3};
        $VALUES = aIGCEffectContextArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCEffectContextArr);
    }

    public static AIGCEffectContext valueOf(String str) {
        return (AIGCEffectContext) Enum.valueOf(AIGCEffectContext.class, str);
    }

    public AIGCEffectContext(String str, int i, String str2) {
        this.value = str2;
    }
}
