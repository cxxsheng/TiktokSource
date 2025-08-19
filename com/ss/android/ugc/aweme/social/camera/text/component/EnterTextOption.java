package com.ss.android.ugc.aweme.social.camera.text.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EnterTextOption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterTextOption[] $VALUES;
    public static final EnterTextOption Direct;
    public static final EnterTextOption Recover_Edit;
    public static final EnterTextOption Unknown;
    public final int value;

    public static EnumEntries<EnterTextOption> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EnterTextOption[] values() {
        return (EnterTextOption[]) $VALUES.clone();
    }

    static {
        EnterTextOption enterTextOption = new EnterTextOption("Unknown", 0, -1);
        Unknown = enterTextOption;
        EnterTextOption enterTextOption2 = new EnterTextOption("Direct", 1, 1);
        Direct = enterTextOption2;
        EnterTextOption enterTextOption3 = new EnterTextOption("Recover_Edit", 2, 2);
        Recover_Edit = enterTextOption3;
        EnterTextOption[] enterTextOptionArr = {enterTextOption, enterTextOption2, enterTextOption3};
        $VALUES = enterTextOptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterTextOptionArr);
    }

    public static EnterTextOption valueOf(String str) {
        return (EnterTextOption) Enum.valueOf(EnterTextOption.class, str);
    }

    public EnterTextOption(String str, int i, int i2) {
        this.value = i2;
    }
}
