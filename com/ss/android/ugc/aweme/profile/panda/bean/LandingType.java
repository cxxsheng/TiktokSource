package com.ss.android.ugc.aweme.profile.panda.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class LandingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandingType[] $VALUES;
    public static final LandingType AUTO_SWITCH;
    public static final LandingType NONE;
    public static final LandingType SECOND_LANDING;
    public static final LandingType SLIDE_PAGE;
    public static final LandingType TARGET_TAB;

    public static EnumEntries<LandingType> getEntries() {
        return $ENTRIES;
    }

    public static LandingType[] values() {
        return (LandingType[]) $VALUES.clone();
    }

    static {
        LandingType landingType = new LandingType("NONE", 0);
        NONE = landingType;
        LandingType landingType2 = new LandingType("SLIDE_PAGE", 1);
        SLIDE_PAGE = landingType2;
        LandingType landingType3 = new LandingType("SECOND_LANDING", 2);
        SECOND_LANDING = landingType3;
        LandingType landingType4 = new LandingType("TARGET_TAB", 3);
        TARGET_TAB = landingType4;
        LandingType landingType5 = new LandingType("AUTO_SWITCH", 4);
        AUTO_SWITCH = landingType5;
        LandingType[] landingTypeArr = {landingType, landingType2, landingType3, landingType4, landingType5};
        $VALUES = landingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landingTypeArr);
    }

    public static LandingType valueOf(String str) {
        return (LandingType) Enum.valueOf(LandingType.class, str);
    }

    public LandingType(String str, int i) {
    }
}
