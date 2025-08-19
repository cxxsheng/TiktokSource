package com.ss.android.ugc.aweme.interaction.api.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class LargeFontRule {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LargeFontRule[] $VALUES;
    public static final LargeFontRule MAX_105;
    public static final LargeFontRule MAX_115;
    public static final LargeFontRule MAX_130;
    public static final LargeFontRule MAX_160;
    public static final LargeFontRule NONE;

    public static EnumEntries<LargeFontRule> getEntries() {
        return $ENTRIES;
    }

    public static LargeFontRule[] values() {
        return (LargeFontRule[]) $VALUES.clone();
    }

    static {
        LargeFontRule largeFontRule = new LargeFontRule("NONE", 0);
        NONE = largeFontRule;
        LargeFontRule largeFontRule2 = new LargeFontRule("MAX_105", 1);
        MAX_105 = largeFontRule2;
        LargeFontRule largeFontRule3 = new LargeFontRule("MAX_115", 2);
        MAX_115 = largeFontRule3;
        LargeFontRule largeFontRule4 = new LargeFontRule("MAX_130", 3);
        MAX_130 = largeFontRule4;
        LargeFontRule largeFontRule5 = new LargeFontRule("MAX_160", 4);
        MAX_160 = largeFontRule5;
        LargeFontRule[] largeFontRuleArr = {largeFontRule, largeFontRule2, largeFontRule3, largeFontRule4, largeFontRule5};
        $VALUES = largeFontRuleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(largeFontRuleArr);
    }

    public static LargeFontRule valueOf(String str) {
        return (LargeFontRule) Enum.valueOf(LargeFontRule.class, str);
    }

    public LargeFontRule(String str, int i) {
    }
}
