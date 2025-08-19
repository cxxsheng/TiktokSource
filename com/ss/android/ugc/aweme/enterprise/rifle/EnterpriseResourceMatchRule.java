package com.ss.android.ugc.aweme.enterprise.rifle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EnterpriseResourceMatchRule {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterpriseResourceMatchRule[] $VALUES;
    public static final EnterpriseResourceMatchRule Customized;
    public static final EnterpriseResourceMatchRule Default;

    public static EnumEntries<EnterpriseResourceMatchRule> getEntries() {
        return $ENTRIES;
    }

    public static EnterpriseResourceMatchRule[] values() {
        return (EnterpriseResourceMatchRule[]) $VALUES.clone();
    }

    static {
        EnterpriseResourceMatchRule enterpriseResourceMatchRule = new EnterpriseResourceMatchRule("Default", 0);
        Default = enterpriseResourceMatchRule;
        EnterpriseResourceMatchRule enterpriseResourceMatchRule2 = new EnterpriseResourceMatchRule("Customized", 1);
        Customized = enterpriseResourceMatchRule2;
        EnterpriseResourceMatchRule[] enterpriseResourceMatchRuleArr = {enterpriseResourceMatchRule, enterpriseResourceMatchRule2};
        $VALUES = enterpriseResourceMatchRuleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterpriseResourceMatchRuleArr);
    }

    public static EnterpriseResourceMatchRule valueOf(String str) {
        return (EnterpriseResourceMatchRule) Enum.valueOf(EnterpriseResourceMatchRule.class, str);
    }

    public EnterpriseResourceMatchRule(String str, int i) {
    }
}
