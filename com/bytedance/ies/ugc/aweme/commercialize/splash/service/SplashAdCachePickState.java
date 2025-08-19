package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SplashAdCachePickState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SplashAdCachePickState[] $VALUES;
    public static final SplashAdCachePickState IDLE;
    public static final SplashAdCachePickState PICKING;
    public static final SplashAdCachePickState PICK_END;
    public static final SplashAdCachePickState PRE_PICKING;
    public static final SplashAdCachePickState PRE_PICK_END;

    public static EnumEntries<SplashAdCachePickState> getEntries() {
        return $ENTRIES;
    }

    public static SplashAdCachePickState[] values() {
        return (SplashAdCachePickState[]) $VALUES.clone();
    }

    static {
        SplashAdCachePickState splashAdCachePickState = new SplashAdCachePickState("IDLE", 0);
        IDLE = splashAdCachePickState;
        SplashAdCachePickState splashAdCachePickState2 = new SplashAdCachePickState("PRE_PICKING", 1);
        PRE_PICKING = splashAdCachePickState2;
        SplashAdCachePickState splashAdCachePickState3 = new SplashAdCachePickState("PRE_PICK_END", 2);
        PRE_PICK_END = splashAdCachePickState3;
        SplashAdCachePickState splashAdCachePickState4 = new SplashAdCachePickState("PICKING", 3);
        PICKING = splashAdCachePickState4;
        SplashAdCachePickState splashAdCachePickState5 = new SplashAdCachePickState("PICK_END", 4);
        PICK_END = splashAdCachePickState5;
        SplashAdCachePickState[] splashAdCachePickStateArr = {splashAdCachePickState, splashAdCachePickState2, splashAdCachePickState3, splashAdCachePickState4, splashAdCachePickState5};
        $VALUES = splashAdCachePickStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(splashAdCachePickStateArr);
    }

    public static SplashAdCachePickState valueOf(String str) {
        return (SplashAdCachePickState) Enum.valueOf(SplashAdCachePickState.class, str);
    }

    public SplashAdCachePickState(String str, int i) {
    }
}
