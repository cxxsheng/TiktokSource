package com.ss.android.ugc.aweme.c2page.common.exp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class C2CardCommonRule {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2CardCommonRule[] $VALUES;
    public static final C2CardCommonRule Default;
    public static final C2CardCommonRule Max43Adaption;
    public static final C2CardCommonRule Max43Limit;

    public static EnumEntries<C2CardCommonRule> getEntries() {
        return $ENTRIES;
    }

    public static C2CardCommonRule[] values() {
        return (C2CardCommonRule[]) $VALUES.clone();
    }

    static {
        C2CardCommonRule c2CardCommonRule = new C2CardCommonRule("Default", 0);
        Default = c2CardCommonRule;
        C2CardCommonRule c2CardCommonRule2 = new C2CardCommonRule("Max43Limit", 1);
        Max43Limit = c2CardCommonRule2;
        C2CardCommonRule c2CardCommonRule3 = new C2CardCommonRule("Max43Adaption", 2);
        Max43Adaption = c2CardCommonRule3;
        C2CardCommonRule[] c2CardCommonRuleArr = {c2CardCommonRule, c2CardCommonRule2, c2CardCommonRule3};
        $VALUES = c2CardCommonRuleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2CardCommonRuleArr);
    }

    public static C2CardCommonRule valueOf(String str) {
        return (C2CardCommonRule) Enum.valueOf(C2CardCommonRule.class, str);
    }

    public C2CardCommonRule(String str, int i) {
    }
}
