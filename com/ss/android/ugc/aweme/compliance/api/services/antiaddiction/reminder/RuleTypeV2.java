package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class RuleTypeV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RuleTypeV2[] $VALUES;
    public static final RuleTypeV2 NONE;
    public static final RuleTypeV2 OnTimeRemind;
    public static final RuleTypeV2 SystemForce;
    public static final RuleTypeV2 SystemNormal;
    public static final RuleTypeV2 UserForce;
    public static final RuleTypeV2 UserNormal;

    public static EnumEntries<RuleTypeV2> getEntries() {
        return $ENTRIES;
    }

    public static RuleTypeV2[] values() {
        return (RuleTypeV2[]) $VALUES.clone();
    }

    static {
        RuleTypeV2 ruleTypeV2 = new RuleTypeV2("UserForce", 0);
        UserForce = ruleTypeV2;
        RuleTypeV2 ruleTypeV22 = new RuleTypeV2("SystemForce", 1);
        SystemForce = ruleTypeV22;
        RuleTypeV2 ruleTypeV23 = new RuleTypeV2("OnTimeRemind", 2);
        OnTimeRemind = ruleTypeV23;
        RuleTypeV2 ruleTypeV24 = new RuleTypeV2("UserNormal", 3);
        UserNormal = ruleTypeV24;
        RuleTypeV2 ruleTypeV25 = new RuleTypeV2("SystemNormal", 4);
        SystemNormal = ruleTypeV25;
        RuleTypeV2 ruleTypeV26 = new RuleTypeV2("NONE", 5);
        NONE = ruleTypeV26;
        RuleTypeV2[] ruleTypeV2Arr = {ruleTypeV2, ruleTypeV22, ruleTypeV23, ruleTypeV24, ruleTypeV25, ruleTypeV26};
        $VALUES = ruleTypeV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(ruleTypeV2Arr);
    }

    public static RuleTypeV2 valueOf(String str) {
        return (RuleTypeV2) Enum.valueOf(RuleTypeV2.class, str);
    }

    public RuleTypeV2(String str, int i) {
    }
}
