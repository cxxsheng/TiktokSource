package com.bytedance.android.livesdk.recharge.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class RechargeVerifyTraceStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RechargeVerifyTraceStep[] $VALUES;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_COMMON_VERIFY_START;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_MINOR_VERIFY_2;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_MINOR_VERIFY_3;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_VERIFY_CANCEL_CLICK;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_VERIFY_CONFIRM_CLICK;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_VERIFY_CONFLICT_OPT;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_VERIFY_RESULT;
    public static final RechargeVerifyTraceStep STEP_RECHARGE_VERIFY_SDK;
    public final String value;

    public static EnumEntries<RechargeVerifyTraceStep> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RechargeVerifyTraceStep[] values() {
        return (RechargeVerifyTraceStep[]) $VALUES.clone();
    }

    static {
        RechargeVerifyTraceStep rechargeVerifyTraceStep = new RechargeVerifyTraceStep("STEP_RECHARGE_MINOR_VERIFY_2", 0, "step_recharge_verify_minor_old");
        STEP_RECHARGE_MINOR_VERIFY_2 = rechargeVerifyTraceStep;
        RechargeVerifyTraceStep rechargeVerifyTraceStep2 = new RechargeVerifyTraceStep("STEP_RECHARGE_MINOR_VERIFY_3", 1, "step_recharge_verify_minor_new");
        STEP_RECHARGE_MINOR_VERIFY_3 = rechargeVerifyTraceStep2;
        RechargeVerifyTraceStep rechargeVerifyTraceStep3 = new RechargeVerifyTraceStep("STEP_RECHARGE_VERIFY_CONFIRM_CLICK", 2, "step_recharge_verify_confirm_click");
        STEP_RECHARGE_VERIFY_CONFIRM_CLICK = rechargeVerifyTraceStep3;
        RechargeVerifyTraceStep rechargeVerifyTraceStep4 = new RechargeVerifyTraceStep("STEP_RECHARGE_VERIFY_CANCEL_CLICK", 3, "step_recharge_verify_cancel_click");
        STEP_RECHARGE_VERIFY_CANCEL_CLICK = rechargeVerifyTraceStep4;
        RechargeVerifyTraceStep rechargeVerifyTraceStep5 = new RechargeVerifyTraceStep("STEP_RECHARGE_VERIFY_CONFLICT_OPT", 4, "step_recharge_verify_conflict_opt");
        STEP_RECHARGE_VERIFY_CONFLICT_OPT = rechargeVerifyTraceStep5;
        RechargeVerifyTraceStep rechargeVerifyTraceStep6 = new RechargeVerifyTraceStep("STEP_RECHARGE_COMMON_VERIFY_START", 5, "step_recharge_common_verify_start");
        STEP_RECHARGE_COMMON_VERIFY_START = rechargeVerifyTraceStep6;
        RechargeVerifyTraceStep rechargeVerifyTraceStep7 = new RechargeVerifyTraceStep("STEP_RECHARGE_VERIFY_SDK", 6, "step_recharge_verify_sdk");
        STEP_RECHARGE_VERIFY_SDK = rechargeVerifyTraceStep7;
        RechargeVerifyTraceStep rechargeVerifyTraceStep8 = new RechargeVerifyTraceStep("STEP_RECHARGE_VERIFY_RESULT", 7, "step_recharge_verify_result");
        STEP_RECHARGE_VERIFY_RESULT = rechargeVerifyTraceStep8;
        RechargeVerifyTraceStep[] rechargeVerifyTraceStepArr = {rechargeVerifyTraceStep, rechargeVerifyTraceStep2, rechargeVerifyTraceStep3, rechargeVerifyTraceStep4, rechargeVerifyTraceStep5, rechargeVerifyTraceStep6, rechargeVerifyTraceStep7, rechargeVerifyTraceStep8};
        $VALUES = rechargeVerifyTraceStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rechargeVerifyTraceStepArr);
    }

    public static RechargeVerifyTraceStep valueOf(String str) {
        return (RechargeVerifyTraceStep) Enum.valueOf(RechargeVerifyTraceStep.class, str);
    }

    public RechargeVerifyTraceStep(String str, int i, String str2) {
        this.value = str2;
    }
}
