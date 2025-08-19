package com.bytedance.android.xr.floating;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AdsorptionMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdsorptionMode[] $VALUES;
    public static final AdsorptionMode BOTH_SIDES;
    public static final AdsorptionMode FOUR_CORNERS;

    public static EnumEntries<AdsorptionMode> getEntries() {
        return $ENTRIES;
    }

    public static AdsorptionMode[] values() {
        return (AdsorptionMode[]) $VALUES.clone();
    }

    static {
        AdsorptionMode adsorptionMode = new AdsorptionMode("FOUR_CORNERS", 0);
        FOUR_CORNERS = adsorptionMode;
        AdsorptionMode adsorptionMode2 = new AdsorptionMode("BOTH_SIDES", 1);
        BOTH_SIDES = adsorptionMode2;
        AdsorptionMode[] adsorptionModeArr = {adsorptionMode, adsorptionMode2};
        $VALUES = adsorptionModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adsorptionModeArr);
    }

    public static AdsorptionMode valueOf(String str) {
        return (AdsorptionMode) Enum.valueOf(AdsorptionMode.class, str);
    }

    public AdsorptionMode(String str, int i) {
    }
}
