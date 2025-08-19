package com.ss.android.ugc.aweme.account.business.modifymobile;

import X.C796090V4q;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ModifyMobileStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModifyMobileStep[] $VALUES;
    public static final C796090V4q Companion;
    public static final ModifyMobileStep INPUT_NEW_NUMBER;
    public static final ModifyMobileStep INPUT_ORIGINAL_NUMBER;
    public static final ModifyMobileStep ORIGINAL_NUMBER_DETAIL;
    public static final ModifyMobileStep VERIFY_NEW_NUMBER;
    public static final ModifyMobileStep VERIFY_ORIGINAL_NUMBER;
    public static final Map<Integer, ModifyMobileStep> map;
    public final int value;

    public static EnumEntries<ModifyMobileStep> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ModifyMobileStep[] values() {
        return (ModifyMobileStep[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0V4q] */
    static {
        ModifyMobileStep modifyMobileStep = new ModifyMobileStep("ORIGINAL_NUMBER_DETAIL", 0, 19);
        ORIGINAL_NUMBER_DETAIL = modifyMobileStep;
        ModifyMobileStep modifyMobileStep2 = new ModifyMobileStep("INPUT_ORIGINAL_NUMBER", 1, 20);
        INPUT_ORIGINAL_NUMBER = modifyMobileStep2;
        ModifyMobileStep modifyMobileStep3 = new ModifyMobileStep("VERIFY_ORIGINAL_NUMBER", 2, 21);
        VERIFY_ORIGINAL_NUMBER = modifyMobileStep3;
        ModifyMobileStep modifyMobileStep4 = new ModifyMobileStep("INPUT_NEW_NUMBER", 3, 22);
        INPUT_NEW_NUMBER = modifyMobileStep4;
        ModifyMobileStep modifyMobileStep5 = new ModifyMobileStep("VERIFY_NEW_NUMBER", 4, 23);
        VERIFY_NEW_NUMBER = modifyMobileStep5;
        ModifyMobileStep[] modifyMobileStepArr = {modifyMobileStep, modifyMobileStep2, modifyMobileStep3, modifyMobileStep4, modifyMobileStep5};
        $VALUES = modifyMobileStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modifyMobileStepArr);
        Companion = new Object() { // from class: X.0V4q
        };
        ModifyMobileStep[] modifyMobileStepArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(modifyMobileStepArrValues.length), 16));
        for (ModifyMobileStep modifyMobileStep6 : modifyMobileStepArrValues) {
            linkedHashMap.put(Integer.valueOf(modifyMobileStep6.value), modifyMobileStep6);
        }
        map = linkedHashMap;
    }

    public static ModifyMobileStep valueOf(String str) {
        return (ModifyMobileStep) Enum.valueOf(ModifyMobileStep.class, str);
    }

    public ModifyMobileStep(String str, int i, int i2) {
        this.value = i2;
    }
}
