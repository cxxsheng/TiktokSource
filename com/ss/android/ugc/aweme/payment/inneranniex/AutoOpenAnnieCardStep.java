package com.ss.android.ugc.aweme.payment.inneranniex;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class AutoOpenAnnieCardStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoOpenAnnieCardStep[] $VALUES;
    public static final AutoOpenAnnieCardStep BEFORE_CHECK_AUTO_OPEN;
    public static final AutoOpenAnnieCardStep END_HANDLE_SHORT_LINK;
    public static final AutoOpenAnnieCardStep FIRST_SCREEN;
    public static final AutoOpenAnnieCardStep RECEIVE_ENT_BILL_RECALL;
    public static final AutoOpenAnnieCardStep RECEIVE_OPEN_FLOW;
    public static final AutoOpenAnnieCardStep START_CHECK_AUTO_OPEN;
    public static final AutoOpenAnnieCardStep START_HANDLE_SHORT_LINK;
    public static final AutoOpenAnnieCardStep START_INNIT_ANNIE_VIEW;
    public static final AutoOpenAnnieCardStep START_LOAD_URI;
    public static final AutoOpenAnnieCardStep START_OPEN_PAGE;

    public static EnumEntries<AutoOpenAnnieCardStep> getEntries() {
        return $ENTRIES;
    }

    public static AutoOpenAnnieCardStep[] values() {
        return (AutoOpenAnnieCardStep[]) $VALUES.clone();
    }

    static {
        AutoOpenAnnieCardStep autoOpenAnnieCardStep = new AutoOpenAnnieCardStep("BEFORE_CHECK_AUTO_OPEN", 0);
        BEFORE_CHECK_AUTO_OPEN = autoOpenAnnieCardStep;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep2 = new AutoOpenAnnieCardStep("START_CHECK_AUTO_OPEN", 1);
        START_CHECK_AUTO_OPEN = autoOpenAnnieCardStep2;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep3 = new AutoOpenAnnieCardStep("START_OPEN_PAGE", 2);
        START_OPEN_PAGE = autoOpenAnnieCardStep3;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep4 = new AutoOpenAnnieCardStep("RECEIVE_OPEN_FLOW", 3);
        RECEIVE_OPEN_FLOW = autoOpenAnnieCardStep4;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep5 = new AutoOpenAnnieCardStep("START_HANDLE_SHORT_LINK", 4);
        START_HANDLE_SHORT_LINK = autoOpenAnnieCardStep5;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep6 = new AutoOpenAnnieCardStep("END_HANDLE_SHORT_LINK", 5);
        END_HANDLE_SHORT_LINK = autoOpenAnnieCardStep6;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep7 = new AutoOpenAnnieCardStep("START_INNIT_ANNIE_VIEW", 6);
        START_INNIT_ANNIE_VIEW = autoOpenAnnieCardStep7;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep8 = new AutoOpenAnnieCardStep("START_LOAD_URI", 7);
        START_LOAD_URI = autoOpenAnnieCardStep8;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep9 = new AutoOpenAnnieCardStep("FIRST_SCREEN", 8);
        FIRST_SCREEN = autoOpenAnnieCardStep9;
        AutoOpenAnnieCardStep autoOpenAnnieCardStep10 = new AutoOpenAnnieCardStep("RECEIVE_ENT_BILL_RECALL", 9);
        RECEIVE_ENT_BILL_RECALL = autoOpenAnnieCardStep10;
        AutoOpenAnnieCardStep[] autoOpenAnnieCardStepArr = {autoOpenAnnieCardStep, autoOpenAnnieCardStep2, autoOpenAnnieCardStep3, autoOpenAnnieCardStep4, autoOpenAnnieCardStep5, autoOpenAnnieCardStep6, autoOpenAnnieCardStep7, autoOpenAnnieCardStep8, autoOpenAnnieCardStep9, autoOpenAnnieCardStep10};
        $VALUES = autoOpenAnnieCardStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoOpenAnnieCardStepArr);
    }

    public static AutoOpenAnnieCardStep valueOf(String str) {
        return (AutoOpenAnnieCardStep) Enum.valueOf(AutoOpenAnnieCardStep.class, str);
    }

    public AutoOpenAnnieCardStep(String str, int i) {
    }
}
