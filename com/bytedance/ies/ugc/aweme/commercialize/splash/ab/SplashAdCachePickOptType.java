package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SplashAdCachePickOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SplashAdCachePickOptType[] $VALUES;
    public static final SplashAdCachePickOptType ASYNC_PICk;
    public static final SplashAdCachePickOptType NONE;
    public static final SplashAdCachePickOptType PRE_PICK;

    public static EnumEntries<SplashAdCachePickOptType> getEntries() {
        return $ENTRIES;
    }

    public static SplashAdCachePickOptType[] values() {
        return (SplashAdCachePickOptType[]) $VALUES.clone();
    }

    static {
        SplashAdCachePickOptType splashAdCachePickOptType = new SplashAdCachePickOptType("NONE", 0);
        NONE = splashAdCachePickOptType;
        SplashAdCachePickOptType splashAdCachePickOptType2 = new SplashAdCachePickOptType("PRE_PICK", 1);
        PRE_PICK = splashAdCachePickOptType2;
        SplashAdCachePickOptType splashAdCachePickOptType3 = new SplashAdCachePickOptType("ASYNC_PICk", 2);
        ASYNC_PICk = splashAdCachePickOptType3;
        SplashAdCachePickOptType[] splashAdCachePickOptTypeArr = {splashAdCachePickOptType, splashAdCachePickOptType2, splashAdCachePickOptType3};
        $VALUES = splashAdCachePickOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(splashAdCachePickOptTypeArr);
    }

    public static SplashAdCachePickOptType valueOf(String str) {
        return (SplashAdCachePickOptType) Enum.valueOf(SplashAdCachePickOptType.class, str);
    }

    public SplashAdCachePickOptType(String str, int i) {
    }
}
