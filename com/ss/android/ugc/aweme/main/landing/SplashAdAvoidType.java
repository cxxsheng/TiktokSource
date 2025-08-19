package com.ss.android.ugc.aweme.main.landing;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SplashAdAvoidType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SplashAdAvoidType[] $VALUES;
    public static final SplashAdAvoidType DoLanding;
    public static final SplashAdAvoidType ShowSplashAd;

    public static EnumEntries<SplashAdAvoidType> getEntries() {
        return $ENTRIES;
    }

    public static SplashAdAvoidType[] values() {
        return (SplashAdAvoidType[]) $VALUES.clone();
    }

    static {
        SplashAdAvoidType splashAdAvoidType = new SplashAdAvoidType("DoLanding", 0);
        DoLanding = splashAdAvoidType;
        SplashAdAvoidType splashAdAvoidType2 = new SplashAdAvoidType("ShowSplashAd", 1);
        ShowSplashAd = splashAdAvoidType2;
        SplashAdAvoidType[] splashAdAvoidTypeArr = {splashAdAvoidType, splashAdAvoidType2};
        $VALUES = splashAdAvoidTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(splashAdAvoidTypeArr);
    }

    public static SplashAdAvoidType valueOf(String str) {
        return (SplashAdAvoidType) Enum.valueOf(SplashAdAvoidType.class, str);
    }

    public SplashAdAvoidType(String str, int i) {
    }
}
