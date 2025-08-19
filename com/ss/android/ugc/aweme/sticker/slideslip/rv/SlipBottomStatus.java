package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SlipBottomStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlipBottomStatus[] $VALUES;
    public static final SlipBottomStatus EXPOSURE;
    public static final SlipBottomStatus GONE;
    public static final SlipBottomStatus HORIZONTAL;
    public final String value;

    public static EnumEntries<SlipBottomStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SlipBottomStatus[] values() {
        return (SlipBottomStatus[]) $VALUES.clone();
    }

    static {
        SlipBottomStatus slipBottomStatus = new SlipBottomStatus("EXPOSURE", 0, "exposure");
        EXPOSURE = slipBottomStatus;
        SlipBottomStatus slipBottomStatus2 = new SlipBottomStatus("HORIZONTAL", 1, "horizontal");
        HORIZONTAL = slipBottomStatus2;
        SlipBottomStatus slipBottomStatus3 = new SlipBottomStatus("GONE", 2, "gone");
        GONE = slipBottomStatus3;
        SlipBottomStatus[] slipBottomStatusArr = {slipBottomStatus, slipBottomStatus2, slipBottomStatus3};
        $VALUES = slipBottomStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slipBottomStatusArr);
    }

    public static SlipBottomStatus valueOf(String str) {
        return (SlipBottomStatus) Enum.valueOf(SlipBottomStatus.class, str);
    }

    public SlipBottomStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
