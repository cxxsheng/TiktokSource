package com.ss.android.ugc.aweme.main.landing;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LandingStrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandingStrategyType[] $VALUES;
    public static final LandingStrategyType C2Landing;
    public static final LandingStrategyType C2MemoryLandingOptimize;
    public static final LandingStrategyType CommonLaunchLandingStrategyInterceptor;
    public static final LandingStrategyType FamiliarBootLandingInterceptor;
    public static final LandingStrategyType HTSColdBootLandingInterceptor;
    public static final LandingStrategyType HomePageBootLandingInterceptor;
    public static final LandingStrategyType ImBootLandingInterceptor;
    public static final LandingStrategyType MLVideoChannelLandingInterceptor;
    public static final LandingStrategyType NearbyBootLandingInterceptor;
    public static final LandingStrategyType OnlyFirstLaunchLandingStrategyInterceptor;
    public static final LandingStrategyType UgColdBootLandingInterceptor;
    public final String type;

    public static EnumEntries<LandingStrategyType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static LandingStrategyType[] values() {
        return (LandingStrategyType[]) $VALUES.clone();
    }

    static {
        LandingStrategyType landingStrategyType = new LandingStrategyType("C2Landing", 0, "feed_c2_boot_landing_strategy");
        C2Landing = landingStrategyType;
        LandingStrategyType landingStrategyType2 = new LandingStrategyType("C2MemoryLandingOptimize", 1, "feed_c2_memory_landing_strategy");
        C2MemoryLandingOptimize = landingStrategyType2;
        LandingStrategyType landingStrategyType3 = new LandingStrategyType("HomePageBootLandingInterceptor", 2, "general_boot_landing_strategy");
        HomePageBootLandingInterceptor = landingStrategyType3;
        LandingStrategyType landingStrategyType4 = new LandingStrategyType("FamiliarBootLandingInterceptor", 3, "friends_boot_landing_strategy");
        FamiliarBootLandingInterceptor = landingStrategyType4;
        LandingStrategyType landingStrategyType5 = new LandingStrategyType("ImBootLandingInterceptor", 4, "im_boot_landing_strategy");
        ImBootLandingInterceptor = landingStrategyType5;
        LandingStrategyType landingStrategyType6 = new LandingStrategyType("NearbyBootLandingInterceptor", 5, "nearby_boot_landing_strategy");
        NearbyBootLandingInterceptor = landingStrategyType6;
        LandingStrategyType landingStrategyType7 = new LandingStrategyType("UgColdBootLandingInterceptor", 6, "aweme_ug_landing_test_strategy");
        UgColdBootLandingInterceptor = landingStrategyType7;
        LandingStrategyType landingStrategyType8 = new LandingStrategyType("HTSColdBootLandingInterceptor", 7, "aweme_hotsoon_landing_strategy");
        HTSColdBootLandingInterceptor = landingStrategyType8;
        LandingStrategyType landingStrategyType9 = new LandingStrategyType("MLVideoChannelLandingInterceptor", 8, "homepage_medium_video_landing_strategy");
        MLVideoChannelLandingInterceptor = landingStrategyType9;
        LandingStrategyType landingStrategyType10 = new LandingStrategyType("CommonLaunchLandingStrategyInterceptor", 9, "common_launch_strategy");
        CommonLaunchLandingStrategyInterceptor = landingStrategyType10;
        LandingStrategyType landingStrategyType11 = new LandingStrategyType("OnlyFirstLaunchLandingStrategyInterceptor", 10, "only_first_launch_strategy");
        OnlyFirstLaunchLandingStrategyInterceptor = landingStrategyType11;
        LandingStrategyType[] landingStrategyTypeArr = {landingStrategyType, landingStrategyType2, landingStrategyType3, landingStrategyType4, landingStrategyType5, landingStrategyType6, landingStrategyType7, landingStrategyType8, landingStrategyType9, landingStrategyType10, landingStrategyType11};
        $VALUES = landingStrategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landingStrategyTypeArr);
    }

    public static LandingStrategyType valueOf(String str) {
        return (LandingStrategyType) Enum.valueOf(LandingStrategyType.class, str);
    }

    public LandingStrategyType(String str, int i, String str2) {
        this.type = str2;
    }
}
