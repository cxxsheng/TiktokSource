package com.ss.android.ugc.aweme.poi.ugc.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class UpdateRateAnonymousOption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateRateAnonymousOption[] $VALUES;
    public static final UpdateRateAnonymousOption SET;
    public static final UpdateRateAnonymousOption UNSET;
    public final int value;

    public static EnumEntries<UpdateRateAnonymousOption> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateRateAnonymousOption[] values() {
        return (UpdateRateAnonymousOption[]) $VALUES.clone();
    }

    static {
        UpdateRateAnonymousOption updateRateAnonymousOption = new UpdateRateAnonymousOption("SET", 0, 0);
        SET = updateRateAnonymousOption;
        UpdateRateAnonymousOption updateRateAnonymousOption2 = new UpdateRateAnonymousOption("UNSET", 1, 1);
        UNSET = updateRateAnonymousOption2;
        UpdateRateAnonymousOption[] updateRateAnonymousOptionArr = {updateRateAnonymousOption, updateRateAnonymousOption2};
        $VALUES = updateRateAnonymousOptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateRateAnonymousOptionArr);
    }

    public static UpdateRateAnonymousOption valueOf(String str) {
        return (UpdateRateAnonymousOption) Enum.valueOf(UpdateRateAnonymousOption.class, str);
    }

    public UpdateRateAnonymousOption(String str, int i, int i2) {
        this.value = i2;
    }
}
