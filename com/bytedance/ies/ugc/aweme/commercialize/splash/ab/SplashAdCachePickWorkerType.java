package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SplashAdCachePickWorkerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SplashAdCachePickWorkerType[] $VALUES;
    public static final SplashAdCachePickWorkerType BACKGROUND;
    public static final SplashAdCachePickWorkerType MAIN;
    public static final SplashAdCachePickWorkerType SPARSE;

    public static EnumEntries<SplashAdCachePickWorkerType> getEntries() {
        return $ENTRIES;
    }

    public static SplashAdCachePickWorkerType[] values() {
        return (SplashAdCachePickWorkerType[]) $VALUES.clone();
    }

    static {
        SplashAdCachePickWorkerType splashAdCachePickWorkerType = new SplashAdCachePickWorkerType("BACKGROUND", 0);
        BACKGROUND = splashAdCachePickWorkerType;
        SplashAdCachePickWorkerType splashAdCachePickWorkerType2 = new SplashAdCachePickWorkerType("SPARSE", 1);
        SPARSE = splashAdCachePickWorkerType2;
        SplashAdCachePickWorkerType splashAdCachePickWorkerType3 = new SplashAdCachePickWorkerType("MAIN", 2);
        MAIN = splashAdCachePickWorkerType3;
        SplashAdCachePickWorkerType[] splashAdCachePickWorkerTypeArr = {splashAdCachePickWorkerType, splashAdCachePickWorkerType2, splashAdCachePickWorkerType3};
        $VALUES = splashAdCachePickWorkerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(splashAdCachePickWorkerTypeArr);
    }

    public static SplashAdCachePickWorkerType valueOf(String str) {
        return (SplashAdCachePickWorkerType) Enum.valueOf(SplashAdCachePickWorkerType.class, str);
    }

    public SplashAdCachePickWorkerType(String str, int i) {
    }
}
