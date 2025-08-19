package com.bytedance.caijing.sdk.infra.base.api.pitaya;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RetainDecisionModuleExecFunction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RetainDecisionModuleExecFunction[] $VALUES;
    public static final RetainDecisionModuleExecFunction DECIDE_AVAILABLE_WND_TYPE = new RetainDecisionModuleExecFunction("DECIDE_AVAILABLE_WND_TYPE", 0, "decideAvailableWndType");
    public static final RetainDecisionModuleExecFunction DECIDE_WND_TYPE = new RetainDecisionModuleExecFunction("DECIDE_WND_TYPE", 1, "decideWndType");

    public static final /* synthetic */ RetainDecisionModuleExecFunction[] $values() {
        return new RetainDecisionModuleExecFunction[]{DECIDE_AVAILABLE_WND_TYPE, DECIDE_WND_TYPE};
    }

    public static EnumEntries<RetainDecisionModuleExecFunction> getEntries() {
        return $ENTRIES;
    }

    public static RetainDecisionModuleExecFunction[] values() {
        return (RetainDecisionModuleExecFunction[]) $VALUES.clone();
    }

    static {
        RetainDecisionModuleExecFunction[] retainDecisionModuleExecFunctionArr$values = $values();
        $VALUES = retainDecisionModuleExecFunctionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(retainDecisionModuleExecFunctionArr$values);
    }

    public static RetainDecisionModuleExecFunction valueOf(String str) {
        return (RetainDecisionModuleExecFunction) Enum.valueOf(RetainDecisionModuleExecFunction.class, str);
    }

    public RetainDecisionModuleExecFunction(String str, int i, String str2) {
    }
}
