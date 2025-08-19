package com.ss.android.ugc.aweme.main.landing;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LandingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandingType[] $VALUES;
    public static final LandingType BOOT;
    public static final LandingType PUSH;

    public static EnumEntries<LandingType> getEntries() {
        return $ENTRIES;
    }

    public static LandingType[] values() {
        return (LandingType[]) $VALUES.clone();
    }

    static {
        LandingType landingType = new LandingType("BOOT", 0);
        BOOT = landingType;
        LandingType landingType2 = new LandingType("PUSH", 1);
        PUSH = landingType2;
        LandingType[] landingTypeArr = {landingType, landingType2};
        $VALUES = landingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landingTypeArr);
    }

    public static LandingType valueOf(String str) {
        return (LandingType) Enum.valueOf(LandingType.class, str);
    }

    public LandingType(String str, int i) {
    }
}
